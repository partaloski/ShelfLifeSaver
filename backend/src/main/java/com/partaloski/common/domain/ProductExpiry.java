package com.partaloski.common.domain;

import static com.partaloski.common.utils.common.CommonExceptionConstants.NOT_IMPLEMENTED_EXPIRY_STATUS;
import static java.util.Objects.isNull;

import com.partaloski.common.exception.NotImplementedException;
import com.partaloski.common.model.common.FilterStatus;

import com.partaloski.product.model.ProductExpirySortType;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.Instant;
import java.time.LocalDate;
import java.sql.Date;
import java.util.Comparator;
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
        @NamedQuery(name="ProductExpiry.getAllExpiriesForUserWithFamily", query="select pe from ProductExpiry pe join User cu on cu.id = :user join User u on u.id = pe.user.id where pe.user.id = cu.id or (pe.user.family is not NULL and pe.user.family.id = cu.family.id)"),
        @NamedQuery(name="ProductExpiry.getAllActiveExpiriesForUserWithFamily", query="select pe from ProductExpiry pe join User cu on cu.id = :user join User u on u.family.id = pe.user.family.id where pe.expiryDate >= current_date and (pe.user.id = :user or (pe.user.family is not NULL and pe.user.family.id = cu.family.id))"),
        @NamedQuery(name="ProductExpiry.getAllExpiredExpiriesForUserWithFamily", query="select pe from ProductExpiry pe join User cu on cu.id = :user join User u on u.family.id = pe.user.family.id where pe.expiryDate < current_date and (pe.user.id = :user or (pe.user.family is not NULL and pe.user.family.id = cu.family.id))")
})
public class ProductExpiry extends PanacheEntityBase {
    @Id UUID id;

    @Column(name = "expiry_date")
    Date expiryDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    Product product;

    @Column(name = "created_at")
    Timestamp createdAt;

    public static Comparator<ProductExpiry> productExpiryByCreatedAtComparator = Comparator.comparing(ProductExpiry::getCreatedAt).reversed();
    public static Comparator<ProductExpiry> productExpiryByExpiresAtComparator = Comparator.comparing(ProductExpiry::getExpiryDate);

    public static Optional<ProductExpiry> findExpiryById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    private static List<ProductExpiry> findAllForUser(User user, FilterStatus status, ProductExpirySortType sortType) throws NotImplementedException {
        List<ProductExpiry> productExpiries;
        switch (status.name()){
            case "ALL" -> {
                productExpiries = list("#ProductExpiry.getAllExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            case "ACTIVE" -> {
                productExpiries = list("#ProductExpiry.getAllActiveExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            case "EXPIRED" -> {
                productExpiries = list("#ProductExpiry.getAllExpiredExpiriesForUser", Parameters.with("user", user.getId()).map());
            }
            default ->
                throw new NotImplementedException(String.format(NOT_IMPLEMENTED_EXPIRY_STATUS, status.name()));
        }

        productExpiries.sort(ProductExpirySortType.CREATED_AT.equals(sortType) ? productExpiryByCreatedAtComparator : productExpiryByExpiresAtComparator);

        return productExpiries;
    }

    public static List<ProductExpiry> findAllForUserAndFamily(User user, FilterStatus status, ProductExpirySortType sortType) throws NotImplementedException {
        if (isNull(user.getFamily())) {
            return findAllForUser(user, status, sortType);
        }

        List<ProductExpiry> productExpiries;

        switch (status.name()){
            case "ALL" -> {
                productExpiries = list("#ProductExpiry.getAllExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            case "ACTIVE" -> {
                productExpiries = list("#ProductExpiry.getAllActiveExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            case "EXPIRED" -> {
                productExpiries = list("#ProductExpiry.getAllExpiredExpiriesForUserWithFamily", Parameters.with("user", user.getId()).map());
            }
            default ->
                throw new NotImplementedException(String.format(NOT_IMPLEMENTED_EXPIRY_STATUS, status.name()));
        }

        productExpiries.sort(ProductExpirySortType.CREATED_AT.equals(sortType) ? productExpiryByCreatedAtComparator : productExpiryByExpiresAtComparator);

        return productExpiries;
    }

    @Transactional
    public static ProductExpiry save(Product product, LocalDate expiryDate, User user) {
        var expiry =
                ProductExpiry.builder()
                        .id(UUID.randomUUID())
                        .product(product)
                        .expiryDate(Date.valueOf(expiryDate))
                        .user(user)
                        .createdAt(Timestamp.from(Instant.now()))
                        .build();

        expiry.persist();

        return expiry;
    }
}
