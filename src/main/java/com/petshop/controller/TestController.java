package com.petshop.controller;

import com.petshop.model.*;
import java.util.List;

public class TestController {
    public static void main(String[] args) {
        System.out.println("========== BẮT ĐẦU TEST ==========");

        // 1. Khởi tạo Controller
        PetShopController ctrl = new PetShopControllerImpl();

        // 2. Test chức năng Đăng nhập
        System.out.println("\n--- 1. TEST ĐĂNG NHẬP ---");
        try {
            // Đổi "admin" và "password" thành tài khoản có thật trong database của bạn
            Employee user = ctrl.login("admin", "123456");
            System.out.println("=> Đăng nhập thành công! Vai trò: " + user.getRole());
        } catch (PetShopException e) {
            System.out.println("=> Lỗi nghiệp vụ (Đúng như kỳ vọng nếu sai pass): " + e.getMessage());
        } catch (Exception e) {
            System.out.println("=> Lỗi hệ thống/Code: " + e.getMessage());
        }

        // 3. Test chức năng Lấy danh sách thú cưng
        System.out.println("\n--- 2. TEST LẤY DANH SÁCH THÚ CƯNG ---");
        try {
            List<Pet> pets = ctrl.getAllPets();
            if (pets.isEmpty()) {
                System.out.println("=> Database hiện chưa có thú cưng nào.");
            } else {
                for (Pet p : pets) {
                    System.out.println("ID: " + p.getId() + " | Tên: " + p.getName() + " | Giá: " + p.getPrice());
                }
            }
        } catch (Exception e) {
            System.out.println("=> Lỗi khi lấy danh sách: " + e.getMessage());
        }
        
        System.out.println("\n========== KẾT THÚC TEST ==========");
    }
}