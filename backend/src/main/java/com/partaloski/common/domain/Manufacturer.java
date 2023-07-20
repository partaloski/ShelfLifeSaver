package com.partaloski.common.domain;

import com.partaloski.manufacturer.model.ManufacturerRequestModel;
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Entity
@Table(name="manufacturers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Manufacturer extends PanacheEntityBase {
    @Id
    UUID id;

    String name;

    public static Optional<Manufacturer> findById(UUID id){
        return find("id", id).singleResultOptional();
    }


    public static Optional<Manufacturer> findByName(String name){
        return find("name", name).singleResultOptional();
    }

    public static List<Manufacturer> findAllByNameLike(String name){
        String input = String.format("%%%s%%", name);
        return list("name like ?1", input);
    }

    @Transactional
    public static void saveManufacturer(ManufacturerRequestModel requestModel){
        Manufacturer manufacturer =
                Manufacturer.builder()
                        .id(UUID.randomUUID())
                        .name(requestModel.getName())
                        .build();

        manufacturer.persist();
    }
}
