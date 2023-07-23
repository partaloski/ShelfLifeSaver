package com.partaloski.product.model;

import com.partaloski.manufacturer.model.ManufacturerModel;

import io.quarkus.runtime.annotations.RegisterForReflection;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@RegisterForReflection
public class ProductModel {
    UUID id;
    String barcode;
    String name;
    String imageUrl;
    ManufacturerModel manufacturer;
}
