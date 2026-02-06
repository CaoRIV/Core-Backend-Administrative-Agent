package com.example.intent;

public class Contact {
    private int id;
    private String image;

    private String name;

    private String phone;

    public Contact() {
    }

    public Contact(int id, String image, String name, String phone) {
        this.id = id;
        this.image = image;
        this.name = name;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getImage() {
        return image;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
