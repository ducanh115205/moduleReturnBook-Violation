package com.ducanh.library.model;

public class Client {
    private String clientId;
    private String fullName;
    private String email;
    private String phone;

    public Client() {}

    public Client(String clientId, String fullName, String email, String phone) {
        this.clientId = clientId;
        this.fullName = fullName;
        this.email = email;
        this.phone = phone;
    }

    public String getClientId() { return clientId; }
    public void setClientId(String clientId) { this.clientId = clientId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
}
