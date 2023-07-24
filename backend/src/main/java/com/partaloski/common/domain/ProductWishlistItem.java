package com.partaloski.common.domain;

import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_FOUND_PRODUCT_WISHLIST_BY_ID;

import static java.util.Objects.isNull;

import com.partaloski.common.model.common.FilterStatus;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name = "user_product_wishlist")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductWishlistItem extends PanacheEntityBase {
    @Id UUID id;

    Integer quantity;

    @ManyToOne
    @JoinColumn(name = "user_id")
    User user;

    @ManyToOne
    @JoinColumn(name = "product_id")
    Product product;

    @Enumerated(EnumType.STRING)
    FilterStatus status;

    public static Optional<ProductWishlistItem> findWishlistItemById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    private static List<ProductWishlistItem> findAllForUser(User user, FilterStatus filterStatus) {
        String filter =
                " and pw.status "
                        + (FilterStatus.ACTIVE.equals(filterStatus) ? "= 'ACTIVE'" : "= 'DELETED'");

        return list(
                "select pw "
                        + "from ProductWishlistItem pw "
                        + "where pw.user_id = :user_id"
                        + (FilterStatus.ALL.equals(filterStatus) ? "" : filter),
                Parameters.with(":user_id", user.getId()));
    }

    public static List<ProductWishlistItem> findAllForUserAndFamily(
            User user, FilterStatus filterStatus) {
        if (isNull(user.getFamily())) {
            return findAllForUser(user, filterStatus);
        }

        String filter =
                " and pw.status "
                        + (FilterStatus.ACTIVE.equals(filterStatus) ? "= 'ACTIVE'" : "= 'DELETED'");

        return list(
                "select pw "
                        + "from User u "
                        + " left join Family f on f.id = u.family_id "
                        + "left join User fm on fm.family_id = f.id and fm.id != u.id "
                        + "left join ProductWishlistItem pw on pw.user_id = u.id or pw.user_id = fm.id "
                        + "where u.id = :id"
                        + (FilterStatus.ALL.equals(filterStatus) ? "" : filter),
                Parameters.with(":id", user.getId()));
    }

    @Transactional
    public static void updateStatus(UUID id, FilterStatus filterStatus) {
        var wishlistItem =
                findWishlistItemById(id)
                        .orElseThrow(
                                () ->
                                        new NotFoundException(
                                                String.format(
                                                        NOT_FOUND_PRODUCT_WISHLIST_BY_ID, id)));

        wishlistItem.setStatus(filterStatus);
        wishlistItem.persist();
    }

    @Transactional
    public static UUID save(Product product, int quantity, User user) {
        var wishlistItem =
                ProductWishlistItem.builder()
                        .id(UUID.randomUUID())
                        .product(product)
                        .quantity(quantity)
                        .user(user)
                        .build();

        wishlistItem.persist();

        return wishlistItem.id;
    }
}
