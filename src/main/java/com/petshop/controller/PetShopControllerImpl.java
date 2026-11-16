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
        if (!petRepo.addPet(pet)) {
            throw new PetShopException("Can not add pet");
        }
    }

    @Override
    public void updatePet(Pet pet) {
        if (!petRepo.updatePet(pet)) {
            throw new PetShopException("Can not update pet");
        }
    }

    @Override
    public void deletePet(int id) {
        checkDeletePermission();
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
        if (!productRepo.addProduct(product)) {
            throw new PetShopException("Can not add product");
        }
    }

    @Override
    public void updateProduct(Product product) {
        if (!productRepo.updateProduct(product)) {
            throw new PetShopException("Can not update product");
        }
    }

    @Override
    public void deleteProduct(int id) {
        checkDeletePermission();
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

        // Khởi tạo Order
        Order newOrder = new Order(0, LocalDateTime.now(), customer);

        // Lặp qua danh sách giỏ hàng và thêm từng dòng vào Order bằng hàm addOrderLine
        for (OrderLine line : lines) {
            newOrder.addOrderLine(line);
        }

        // Lưu Order xuống DB thông qua Repository
        if (!orderRepo.saveOrder(newOrder)) {
            throw new PetShopException("Error when saving order");
        }

        // Cập nhật lại kho hàng và trạng thái thú cưng
        for (OrderLine line : lines) {
            if (line.getItemType() == ItemType.PET) {
                petRepo.markAsSold(line.getItemId());
            } else if (line.getItemType() == ItemType.PRODUCT) {
                productRepo.deductStock(line.getItemId(), line.getQuantity());
            }
        }
    }

    @Override
    public Map<String, Long> getDailyRevenue(String startDate, String endDate) {
        if (currentUser == null || !currentUser.canViewReports()) {
            throw new PetShopException("You do not have permission");
        }
        return orderRepo.getDailyRevenue(startDate, endDate);
    }

    // Hàm phụ (helper) để kiểm tra quyền xóa
    private void checkDeletePermission() {
        if (currentUser == null || !currentUser.canDelete()) {
            throw new PetShopException("Only the manager can delete");
        }
    }
}