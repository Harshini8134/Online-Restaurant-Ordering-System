package com.restaurant.pojo;

import java.io.Serializable;
import java.sql.Time;
import java.sql.Timestamp;

public class Restaurant implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int restaurantId;
    private String name;
    private String description;
    private String cuisineType;
    private String email;
    private String phone;
    private String address;
    private String city;
    private String state;
    private String zipcode;
    private String country;
    private Time openingTime;
    private Time closingTime;
    private boolean isActive;
    private String imageUrl;
    private Timestamp createdAt;
    private Timestamp updatedAt;
    
    // Constructors
    public Restaurant() {
    }
    
    public Restaurant(String name, String cuisineType, String email, String phone, String address, String city) {
        this.name = name;
        this.cuisineType = cuisineType;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
    }
    
    public Restaurant(int restaurantId, String name, String description, String cuisineType, 
                     String email, String phone, String address, String city, String state, 
                     String zipcode, String country, Time openingTime, Time closingTime, 
                     boolean isActive, String imageUrl) {
        this.restaurantId = restaurantId;
        this.name = name;
        this.description = description;
        this.cuisineType = cuisineType;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zipcode = zipcode;
        this.country = country;
        this.openingTime = openingTime;
        this.closingTime = closingTime;
        this.isActive = isActive;
        this.imageUrl = imageUrl;
    }
    
    // Getters and Setters
    public int getRestaurantId() {
        return restaurantId;
    }
    
    public void setRestaurantId(int restaurantId) {
        this.restaurantId = restaurantId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getCuisineType() {
        return cuisineType;
    }
    
    public void setCuisineType(String cuisineType) {
        this.cuisineType = cuisineType;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getAddress() {
        return address;
    }
    
    public void setAddress(String address) {
        this.address = address;
    }
    
    public String getCity() {
        return city;
    }
    
    public void setCity(String city) {
        this.city = city;
    }
    
    public String getState() {
        return state;
    }
    
    public void setState(String state) {
        this.state = state;
    }
    
    public String getZipcode() {
        return zipcode;
    }
    
    public void setZipcode(String zipcode) {
        this.zipcode = zipcode;
    }
    
    public String getCountry() {
        return country;
    }
    
    public void setCountry(String country) {
        this.country = country;
    }
    
    public Time getOpeningTime() {
        return openingTime;
    }
    
    public void setOpeningTime(Time openingTime) {
        this.openingTime = openingTime;
    }
    
    public Time getClosingTime() {
        return closingTime;
    }
    
    public void setClosingTime(Time closingTime) {
        this.closingTime = closingTime;
    }
    
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean active) {
        isActive = active;
    }
    
    public String getImageUrl() {
        return imageUrl;
    }
    
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    
    public Timestamp getCreatedAt() {
        return createdAt;
    }
    
    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    public Timestamp getUpdatedAt() {
        return updatedAt;
    }
    
    public void setUpdatedAt(Timestamp updatedAt) {
        this.updatedAt = updatedAt;
    }
    
    @Override
    public String toString() {
        return "Restaurant{" +
                "restaurantId=" + restaurantId +
                ", name='" + name + '\'' +
                ", cuisineType='" + cuisineType + '\'' +
                ", city='" + city + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}
