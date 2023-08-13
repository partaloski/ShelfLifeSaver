package com.partaloski.common.domain;

import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import com.partaloski.manufacturer.model.ManufacturerSortType;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;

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
@Table(name = "manufacturers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manufacturer extends PanacheEntityBase {
    @Id UUID id;

    String name;

    @Column(name = "created_at")
    Timestamp createdAt;

    @ManyToOne
    @JoinColumn(name = "created_by")
    User createdBy;

    private static final Comparator<Manufacturer> manufacturerDefaultComparator =
            Comparator.comparing(Manufacturer::getName);
    private static final Comparator<Manufacturer> manufacturerCreatedAtComparator =
            Comparator.comparing(Manufacturer::getCreatedAt).reversed();

    public static Optional<Manufacturer> findById(UUID id) {
        return find("id", id).singleResultOptional();
    }

    public static Optional<Manufacturer> findByName(String name) {
        return find("name", name).singleResultOptional();
    }

    public static List<Manufacturer> findAllByNameLike(
            String name, ManufacturerSortType manufacturerSortType) {
        String input = String.format("%%%s%%", name);
        List<Manufacturer> response = list("name like ?1", input);

        response.sort(
                ManufacturerSortType.CREATED_AT.equals(manufacturerSortType)
                        ? manufacturerCreatedAtComparator
                        : manufacturerDefaultComparator);

        return response;
    }

    @Transactional
    public static Manufacturer saveManufacturer(ManufacturerRequestModel requestModel, User user) {
        Manufacturer manufacturer =
                Manufacturer.builder()
                        .id(UUID.randomUUID())
                        .name(requestModel.getName())
                        .createdBy(user)
                        .createdAt(Timestamp.from(Instant.now()))
                        .build();

        manufacturer.persist();

        return manufacturer;
    }
}
