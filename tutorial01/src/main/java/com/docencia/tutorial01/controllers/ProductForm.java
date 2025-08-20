package com.docencia.tutorial01.controllers;

import jakarta.validation.constraints.Min;

import jakarta.validation.constraints.NotEmpty;

import jakarta.validation.constraints.NotNull;


public class ProductForm {


@NotEmpty(message = "The product name is required")

private String name;

@NotEmpty(message = "The description is required")

private String description;

@NotNull(message = "The price is required")
@Min(value = 0, message = "The price must be positive")
private Double price;


public String getName() {

return name;

}


public void setName(String name) {

this.name = name;

}

public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}

public Double getPrice() {

return price;

}


public void setPrice(Double price) {

this.price = price;

}

}