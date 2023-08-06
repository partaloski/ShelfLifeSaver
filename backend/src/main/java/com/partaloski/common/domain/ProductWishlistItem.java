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
@NamedQueries({
        @NamedQuery(name="ProductWishlistItem.getAllWishlistItemsForUser", query="select pw from ProductWishlistItem pw where pw.user.id = :user"),
        @NamedQuery(name="ProductWishlistItem.getAllWishlistItemsForUserByStatus", query="select pw from ProductWishlistItem pw where pw.user.id = :user and pw.status = :status"),
        @NamedQuery(name="ProductWishlistItem.getAllWishlistItemsForUserWithFamily", query="select pw from ProductWishlistItem pw left join Family f on f.id = pw.user.family.id left join User u on u.family.id = f.id where (pw.user.id = :user or pw.user.id = :user)"),
        @NamedQuery(name="ProductWishlistItem.getAllWishlistItemsForUserWithFamilyByStatus", query="select pw from ProductWishlistItem pw left join Family f on f.id = pw.user.family.id left join User u on u.family.id = f.id where pw.status = :status and (pw.user.id = :user or pw.user.id = :user)")
})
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
        if(FilterStatus.ALL.equals(filterStatus)){
            return list("ProductWishlistItem.getAllWishlistItemsForUserWithFamily", Parameters.with("user", user.getId()).map());
        }
        return list("ProductWishlistItem.getAllWishlistItemsForUserWithFamilyByStatus", Parameters.with("user", user.getId()).and("status", filterStatus).map());
    }

    public static List<ProductWishlistItem> findAllForUserAndFamily(
            User user, FilterStatus filterStatus) {
        if (isNull(user.getFamilyId())) {
            return findAllForUser(user, filterStatus);
        }

        if(FilterStatus.ALL.equals(filterStatus)){
            return list("ProductWishlistItem.getAllWishlistItemsForUser", Parameters.with("user", user.getId()).map());
        }
        return list("ProductWishlistItem.getAllWishlistItemsForUserByStatus", Parameters.with("user", user.getId()).and("status", filterStatus).map());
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
