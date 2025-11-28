package com.example.appuser;

public class RequestModel {
    private String accept;

    // Default Constructor (Required for Firebase)
    public RequestModel() {}

    public String getAccept() {
        return accept;
    }

    public void setAccept(String accept) {
        this.accept = accept;
    }
}
