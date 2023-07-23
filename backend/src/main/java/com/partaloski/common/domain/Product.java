package com.partaloski.common.domain;

import static java.util.Objects.isNull;

import com.partaloski.common.utils.common.Constants;
//import com.partaloski.product.model.ProductRequestModel;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import io.quarkus.panache.common.Parameters;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name = "products")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product extends PanacheEntityBase {
    @Id
    UUID id;

    String barcode;

    String name;

    String description;

    @Column(name = "image_url")
    String imageUrl;

    @JoinColumn(name = "created_by")
    @ManyToOne
    User createdBy;

    @ManyToOne
    @JoinColumn(name = "manufacturer_id")
    Manufacturer manufacturer;

    public static Optional<Product> findById(UUID id) {
        return findByIdOptional(id);
    }

    public static Optional<Product> findByBarcode(String barcode) {
        return find("barcode", barcode).singleResultOptional();
    }

    public static List<Product> findAllByNameLike(String name) {
        String nameLike = String.format("%%%s%%", name);

        return list(
                "select * from Product p where p.name ilike :name",
                Parameters.with("name", nameLike));
    }

//    @Transactional
//    public static UUID save(
//            ProductRequestModel productRequestModel, Manufacturer manufacturer, User user) {
//        var product =
//                Product.builder()
//                        .id(UUID.randomUUID())
//                        .barcode(productRequestModel.barcode())
//                        .name(productRequestModel.name())
//                        .description(productRequestModel.description())
//                        .manufacturer(manufacturer)
//                        .imageUrl(
//                                !isNull(productRequestModel.imageUrl())
//                                        ? productRequestModel.imageUrl()
//                                        : Constants.PRODUCT_PLACEHOLDER_THUMBNAIL_URL)
//                        .createdBy(user)
//                        .build();
//
//        product.persist();
//
//        return product.getId();
//    }
}
