package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.controller;

import com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model.User;
import lombok.Data;



@Data
public class LoginResponse {
    private final boolean success;
    private final String message;
    private final User transactions;

    public LoginResponse(boolean success, String message, User transactions) {
        this.success = success;
        this.message = message;
        this.transactions = transactions;
    }


    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public User getTransactions() {
        return transactions;
    }

}