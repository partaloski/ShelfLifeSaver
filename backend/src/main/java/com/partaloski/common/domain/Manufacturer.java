package com.partaloski.common.domain;

import com.partaloski.manufacturer.model.ManufacturerRequestModel;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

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
@Table(name = "manufacturers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manufacturer extends PanacheEntityBase {
    @Id
    UUID id;

    String name;

    @ManyToOne
    @JoinColumn(name = "created_by")
    User createdBy;

    public static Optional<Manufacturer> findById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    public static Optional<Manufacturer> findByName(String name) {
        return find("name", name).singleResultOptional();
    }

    public static List<Manufacturer> findAllByNameLike(String name) {
        String input = String.format("%%%s%%", name);
        return list("name like ?1", input);
    }

    @Transactional
    public static Manufacturer saveManufacturer(ManufacturerRequestModel requestModel, User user) {
        Manufacturer manufacturer =
                Manufacturer.builder()
                        .id(UUID.randomUUID())
                        .name(requestModel.getName())
                        .createdBy(user)
                        .build();

        manufacturer.persist();

        return manufacturer;
    }
}
