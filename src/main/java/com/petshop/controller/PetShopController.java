package com.petshop.controller;

import com.petshop.model.*;
import java.util.List;
import java.util.Map;

public interface PetShopController {
    // Đăng nhập
    Employee login(String username, String password);

    // Quản lý Pet
    List<Pet> getAllPets();
    List<Pet> getAvailablePets();
    void addPet(Pet pet);
    void updatePet(Pet pet);
    void deletePet(int id); 

    // Quản lý Product
    List<Product> getAllProducts();
    void addProduct(Product product);
    void updateProduct(Product product);
    void deleteProduct(int id);

    // Quản lý Cútomer
    List<Customer> getAllCustomers();
    void addCustomer(Customer customer);

    // Tạo đơn
    void createOrder(int customerId, List<OrderLine> lines);

    // Report doanh thu (Dành cho Manager)
    Map<String, Long> getDailyRevenue(String startDate, String endDate);
}