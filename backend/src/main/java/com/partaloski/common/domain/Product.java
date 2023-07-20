package com.partaloski.common.domain;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name="products")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product extends PanacheEntityBase {
    @Id
    UUID id;

    String name;

    String description;

    @Column(name="image_url")
    String imageUrl;

    @ManyToOne
    @JoinColumn(name="manufacturer_id")
    Manufacturer manufacturer;
}
