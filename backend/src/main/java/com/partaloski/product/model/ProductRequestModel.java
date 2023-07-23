package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.Builder;

import java.util.UUID;

@RegisterForReflection
@Builder
public record ProductRequestModel(String barcode, String name, String description, String imageUrl, UUID manufacturerId) {
}
