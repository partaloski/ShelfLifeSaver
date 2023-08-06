package com.partaloski.common.domain;

import static com.partaloski.common.utils.common.CommonExceptionConstants.NOT_IMPLEMENTED_EXPIRY_STATUS;
import static java.util.Objects.isNull;

import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.model.common.FilterStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;
import io.quarkus.panache.common.Sort;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name = "user_product_expiries")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@NamedQueries({
        @NamedQuery(name="ProductExpiry.getAllExpiriesForUser", query="select pe from ProductExpiry pe where pe.user.id = :user"),
        @NamedQuery(name="ProductExpiry.getAllActiveExpiriesForUser", query="select pe from ProductExpiry pe where pe.user.id = :user and pe.expiryDate >= current_date"),
        @NamedQuery(name="ProductExpiry.getAllExpiredExpiriesForUser", query="select pe from ProductExpiry pe where pe.user.id = :user and pe.expiryDate < current_date"),
        @NamedQuery(name="ProductExpiry.getAllExpiriesForUserWithFamily", query="select pe from ProductExpiry pe left join Family f on f.id = pe.user.family.id left join User u on u.family.id = f.id where u.id = :user and (pe.user.id = pe.user.id or pe.user.id = u.id)"),
        @NamedQuery(name="ProductExpiry.getAllActiveExpiriesForUserWithFamily", query="select pe from ProductExpiry pe left join Family f on f.id = pe.user.family.id left join User u on u.family.id = f.id where u.id = :user and pe.expiryDate >= current_date and (pe.user.id = pe.user.id or pe.user.id = u.id)"),
        @NamedQuery(name="ProductExpiry.getAllExpiredExpiriesForUserWithFamily", query="select pe from ProductExpiry pe left join Family f on f.id = pe.user.family.id left join User u on u.family.id = f.id where u.id = :user and pe.expiryDate < current_date and (pe.user.id = pe.user.id or pe.user.id = u.id)")
})
public class ProductExpiry extends PanacheEntityBase {
    @Id UUID id;

    @Column(name = "expiry_date")
    LocalDate expiryDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    Product product;

    public static Optional<ProductExpiry> findExpiryById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    private static List<ProductExpiry> findAllForUser(User user, FilterStatus status) throws NotImplementedException {
        switch (status.name()){
            case "ALL" -> {
                return list("#ProductExpiry.getAllExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            case "ACTIVE" -> {
                return list("#ProductExpiry.getAllActiveExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            case "EXPIRED" -> {
                return list("#ProductExpiry.getAllExpiredExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            default ->
                throw new NotImplementedException(String.format(NOT_IMPLEMENTED_EXPIRY_STATUS, status.name()));
        }
    }

    public static List<ProductExpiry> findAllForUserAndFamily(User user, FilterStatus status) throws NotImplementedException {
        if (isNull(user.getFamilyId())) {
            return findAllForUser(user, status);
        }

        switch (status.name()){
            case "ALL" -> {
                return list("#ProductExpiry.getAllExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            case "ACTIVE" -> {
                return list("#ProductExpiry.getAllActiveExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            case "EXPIRED" -> {
                return list("#ProductExpiry.getAllExpiredExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            default ->
                throw new NotImplementedException(String.format(NOT_IMPLEMENTED_EXPIRY_STATUS, status.name()));
        }
    }

    @Transactional
    public static UUID save(Product product, LocalDate expiryDate, User user) {
        var expiry =
                ProductExpiry.builder()
                        .id(UUID.randomUUID())
                        .product(product)
                        .expiryDate(expiryDate)
                        .user(user)
                        .build();

        expiry.persist();

        return expiry.id;
    }
}
