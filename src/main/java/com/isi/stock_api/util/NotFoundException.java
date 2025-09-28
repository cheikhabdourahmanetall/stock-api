package com.isi.stock_api.util;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String message) { super(message); }
}