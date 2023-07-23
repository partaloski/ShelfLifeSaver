package com.partaloski.common.domain;

import static java.util.Objects.isNull;

import com.partaloski.common.model.common.FilterStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;
import io.quarkus.runtime.annotations.RegisterForReflection;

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
@RegisterForReflection(targets = {LocalDate[].class, LocalDate.class})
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

    private static List<ProductExpiry> findAllForUser(User user, FilterStatus status) {
        String filter =
                "pe.expiry_date "
                        + (FilterStatus.ACTIVE.equals(status) ? ">=" : "<")
                        + " current_date()";

        return find(
                        "select pe"
                                + "from ProductExpiry pe"
                                + "left join User u on u.id = pe.user_id"
                                + "where u.id = :id"
                                + (FilterStatus.ALL.equals(status) ? "" : filter),
                        Parameters.with(":id", user.getId()))
                .list();
    }

    public static List<ProductExpiry> findAllForUserAndFamily(User user, FilterStatus status) {
        if (isNull(user.getFamily())) {
            return findAllForUser(user, status);
        }

        String filter =
                "and pe.expiry_date "
                        + (FilterStatus.ACTIVE.equals(status) ? ">=" : "<")
                        + " current_date()";

        return find(
                        "select pe"
                                + "from User u"
                                + "left join Family f on f.id = u.family_id"
                                + "left join User fm on fm.family_id = f.id and fm.id != u.id"
                                + "left join ProductExpiry pe on pe.user_id = u.id or pe.user_id = fm.id"
                                + "where u.id = :id"
                                + (FilterStatus.ALL.equals(status) ? "" : filter),
                        Parameters.with(":id", user.getId()))
                .list();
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
