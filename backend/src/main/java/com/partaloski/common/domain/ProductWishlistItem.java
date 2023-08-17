package com.partaloski.common.domain;

import static com.partaloski.product.utils.constants.ExceptionStringsContainer.NOT_FOUND_PRODUCT_WISHLIST_BY_ID;

import static java.util.Objects.isNull;

import com.partaloski.common.model.common.FilterStatus;
import com.partaloski.product.model.ProductWishlistItemSortType;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.Comparator;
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
    @NamedQuery(
            name = "ProductWishlistItem.getAllWishlistItemsForUser",
            query = "select pw from ProductWishlistItem pw where pw.user.id = :user"),
    @NamedQuery(
            name = "ProductWishlistItem.getAllWishlistItemsForUserByStatus",
            query =
                    "select pw from ProductWishlistItem pw where pw.user.id = :user and pw.status = :status"),
    @NamedQuery(
            name = "ProductWishlistItem.getAllWishlistItemsForUserWithFamily",
            query =
                    "select pw from ProductWishlistItem pw join User cu on cu.id = :user join User u on u.family.id = pw.user.family.id where (pw.user.id = :user or (pw.user.family is not NULL and pw.user.family.id = cu.family.id))"),
    @NamedQuery(
            name = "ProductWishlistItem.getAllWishlistItemsForUserWithFamilyByStatus",
            query =
                    "select pw from ProductWishlistItem pw join User cu on cu.id = :user join User u on u.family.id = pw.user.family.id where pw.status = :status and (pw.user.id = cu.id or (pw.user.family is not NULL and pw.user.family.id = cu.family.id))")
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

    @Column(name = "created_at")
    Timestamp createdAt;

    @Enumerated(EnumType.STRING)
    FilterStatus status;

    public static Optional<ProductWishlistItem> findWishlistItemById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    private static final Comparator<ProductWishlistItem> productWishlistItemByCreatedAtComparator =
            Comparator.comparing(ProductWishlistItem::getCreatedAt).reversed();
    private static final Comparator<ProductWishlistItem> productWishlistItemByQuantityComparator =
            Comparator.comparing(ProductWishlistItem::getQuantity);

    private static List<ProductWishlistItem> findAllForUser(
            User user, FilterStatus filterStatus, ProductWishlistItemSortType sortType) {
        List<ProductWishlistItem> wishlistItems;

        if (FilterStatus.ALL.equals(filterStatus)) {
            wishlistItems =
                    list(
                            "#ProductWishlistItem.getAllWishlistItemsForUser",
                            Parameters.with("user", user.getId()).map());
        } else {
            wishlistItems =
                    list(
                            "#ProductWishlistItem.getAllWishlistItemsForUserByStatus",
                            Parameters.with("user", user.getId())
                                    .and("status", filterStatus)
                                    .map());
        }

        wishlistItems.sort(
                ProductWishlistItemSortType.CREATED_AT.equals(sortType)
                        ? productWishlistItemByCreatedAtComparator
                        : productWishlistItemByQuantityComparator);

        return wishlistItems;
    }

    public static List<ProductWishlistItem> findAllForUserAndFamily(
            User user, FilterStatus filterStatus, ProductWishlistItemSortType sortType) {
        if (isNull(user.getFamily())) {
            return findAllForUser(user, filterStatus, sortType);
        }

        List<ProductWishlistItem> wishlistItems;

        if (FilterStatus.ALL.equals(filterStatus)) {
            wishlistItems =
                    list(
                            "#ProductWishlistItem.getAllWishlistItemsForUserWithFamily",
                            Parameters.with("user", user.getId()).map());
        } else {
            wishlistItems =
                    list(
                            "#ProductWishlistItem.getAllWishlistItemsForUserWithFamilyByStatus",
                            Parameters.with("user", user.getId())
                                    .and("status", filterStatus)
                                    .map());
        }

        wishlistItems.sort(
                ProductWishlistItemSortType.CREATED_AT.equals(sortType)
                        ? productWishlistItemByCreatedAtComparator
                        : productWishlistItemByQuantityComparator);

        return wishlistItems;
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
    public static ProductWishlistItem save(Product product, int quantity, User user) {
        var wishlistItem =
                ProductWishlistItem.builder()
                        .id(UUID.randomUUID())
                        .product(product)
                        .quantity(quantity)
                        .user(user)
                        .status(FilterStatus.ACTIVE)
                        .createdAt(Timestamp.from(Instant.now()))
                        .build();

        wishlistItem.persist();

        return wishlistItem;
    }
}
