package com.moksha.developer_growth_tracker.dto.request;

public class ChatRequest {

    private String email;

    private String message;

    public ChatRequest() {
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}