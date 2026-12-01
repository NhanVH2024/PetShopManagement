package com.petshop.controller;

import com.petshop.model.*;
import com.petshop.repository.*;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class PetShopControllerImpl implements PetShopController {

    private final EmployeeRepository employeeRepo;
    private final PetRepository petRepo;
    private final ProductRepository productRepo;
    private final CustomerRepository customerRepo;
    private final OrderRepository orderRepo;
    private Employee currentUser; 

    public PetShopControllerImpl() {
        this.employeeRepo = new EmployeeRepository();
        this.petRepo = new PetRepository();
        this.productRepo = new ProductRepository();
        this.customerRepo = new CustomerRepository();
        this.orderRepo = new OrderRepository();
    }

    @Override
    public Employee login(String username, String password) {
        Employee emp = employeeRepo.authenticate(username, password);
        if (emp == null) {
            throw new PetShopException("Username or password is incorrect");
        }
        this.currentUser = emp;
        return emp;
    }

    @Override
    public List<Pet> getAllPets() {
        return petRepo.getAllPets();
    }

    @Override
    public List<Pet> getAvailablePets() {
        return petRepo.getAvailablePets();
    }

    @Override
    public void addPet(Pet pet) {
        checkManagePermission();
        if (!petRepo.addPet(pet)) {
            throw new PetShopException("Can not add pet");
        }
    }

    @Override
    public void updatePet(Pet pet) {
        checkManagePermission();
        if (!petRepo.updatePet(pet)) {
            throw new PetShopException("Can not update pet");
        }
    }

    @Override
    public void deletePet(int id) {
        checkManagePermission();
        if (!petRepo.deletePet(id)) {
            throw new PetShopException("Can not delete pet");
        }
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepo.getAllProducts();
    }

    @Override
    public void addProduct(Product product) {
        checkManagePermission();
        if (!productRepo.addProduct(product)) {
            throw new PetShopException("Can not add product");
        }
    }

    @Override
    public void updateProduct(Product product) {
        checkManagePermission();
        if (!productRepo.updateProduct(product)) {
            throw new PetShopException("Can not update product");
        }
    }

    @Override
    public void deleteProduct(int id) {
        checkManagePermission();
        if (!productRepo.deleteProduct(id)) {
            throw new PetShopException("Can not delete product");
        }
    }

    @Override
    public List<Customer> getAllCustomers() {
        return customerRepo.getAllCustomers();
    }

    @Override
    public void addCustomer(Customer customer) {
        if (!customerRepo.addCustomer(customer)) {
            throw new PetShopException("Can not add customer");
        }
    }

    @Override
    public void createOrder(int customerId, List<OrderLine> lines) {
        if (lines == null || lines.isEmpty()) {
            throw new PetShopException("The order is empty");
        }

        Customer customer = customerRepo.getCustomerById(customerId);
        if (customer == null) {
            throw new PetShopException("Can not find customer's information");
        }

        Order newOrder = new Order(0, LocalDateTime.now(), customer);

        // Validate every item using OOP Polymorphism before persisting to DB
        for (OrderLine line : lines) {
            SaleItem item = (line.getItemType() == ItemType.PET)
                    ? petRepo.getPetById(line.getItemId())
                    : productRepo.getProductById(line.getItemId());

            if (item == null) {
                throw new PetShopException("Item no longer exists: " + line.getItemName());
            }
            if (!item.canSell(line.getQuantity())) {
                throw new PetShopException(item.cannotSellMessage());
            }

            newOrder.addOrderLine(line);
        }

        if (!orderRepo.saveOrder(newOrder)) {
            throw new PetShopException("Error when saving order");
        }
    }

    @Override
    public Map<String, Long> getDailyRevenue(String startDate, String endDate) {
        if (currentUser == null || !currentUser.canViewReports()) {
            throw new PetShopException("You do not have permission");
        }
        return orderRepo.getDailyRevenue(startDate, endDate);
    }

    // Helper method enforcing Manager-only privileges for inventory modifications
    private void checkManagePermission() {
        if (currentUser == null || !currentUser.canDelete()) {
            throw new PetShopException("Only the manager can add, update, or delete inventory");
        }
    }
}
