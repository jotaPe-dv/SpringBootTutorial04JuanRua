	
package com.docencia.tutorial01.controllers;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;

import org.springframework.validation.BindingResult;

import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;

import org.springframework.web.bind.annotation.PostMapping;


import jakarta.validation.Valid;

import java.util.ArrayList;

import java.util.HashMap;

import java.util.List;

import java.util.Map;


@Controller

public class ProductController {


private static final List<Map<String, String>> products = new ArrayList<>(List.of(

Map.of("id", "1", "name", "TV", "description", "Best TV", "price", "499.99"),

Map.of("id", "2", "name", "iPhone", "description", "Best iPhone", "price", "999.99"),

Map.of("id", "3", "name", "Chromecast", "description", "Best Chromecast", "price", "29.99"),

Map.of("id", "4", "name", "Glasses", "description", "Best Glasses", "price", "49.99")

));


@GetMapping("/products")

public String index(Model model) {

model.addAttribute("title", "Products - Online Store");

model.addAttribute("subtitle", "List of products");

model.addAttribute("products", products);

return "product/index";

}


@GetMapping("/products/create")

public String create(Model model) {

model.addAttribute("title", "Create Product");

model.addAttribute("productForm", new ProductForm());

return "product/create";

}

@GetMapping("/products/{id}")
public String show(@org.springframework.web.bind.annotation.PathVariable String id, Model model) {
    Map<String, String> product = products.stream()
        .filter(p -> p.get("id").equals(id))
        .findFirst()
        .orElse(null);

    if (product == null) {
        // Si el producto no existe, redirige al home
        return "redirect:/";
    }

    // Obtener el precio como double
    double price = 0;
    try {
        price = Double.parseDouble(product.getOrDefault("price", "0"));
    } catch (Exception e) {
        price = 0;
    }
    boolean isExpensive = price > 100;

    model.addAttribute("title", "Product Details");
    model.addAttribute("product", product);
    model.addAttribute("isExpensive", isExpensive);

    return "product/show";
}

@PostMapping("/products/save")

public String save(@Valid @ModelAttribute("productForm") ProductForm productForm, BindingResult result, Model model) {

if (result.hasErrors()) {

model.addAttribute("title", "Create Product");

return "product/create";

}




// Simulación de guardar el producto en la lista (sin persistencia en DB)

Map<String, String> newProduct = new HashMap<>();

newProduct.put("id", String.valueOf(products.size() + 1));

newProduct.put("name", productForm.getName());

newProduct.put("description", productForm.getDescription());

newProduct.put("price", String.valueOf(productForm.getPrice()));

products.add(newProduct);

model.addAttribute("title", "Product Created");
return "redirect:/products";

}

}