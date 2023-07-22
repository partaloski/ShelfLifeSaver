package com.partaloski.product.model;

import io.quarkus.runtime.annotations.RegisterForReflection;

@RegisterForReflection
public record ProductWishlistRequestModel(String barcode, Integer quantity) {}
