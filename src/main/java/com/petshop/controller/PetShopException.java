package com.petshop.controller;

// Cầu nối thông báo lỗi giữa Controller và GUI
public class PetShopException extends RuntimeException {
    
    public PetShopException(String message) {
        super(message);
    }

    public PetShopException(String message, Throwable cause) {
        super(message, cause);
    }
}