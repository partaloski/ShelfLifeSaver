package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

import java.util.UUID;

@RegisterForReflection
public record ProductRequestModel(String barcode, String name, String description, String imageUrl, UUID manufacturerId) {
}
