package com.real.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;

@Entity
@Table(name = "properties")
public class Property {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private double price;
    private String location;

    @JsonProperty("image_url") // Maps JSON key "image_url" to this field
    @Column(name = "image_url") // Ensures correct DB column name
    private String imageUrl;

    @JsonProperty("type") // Maps JSON key "type" to this field
    @Column(name = "type") // Ensures correct DB column name
    private String type;

    private Double latitude;  // ✅ Added correct latitude field
    private Double longitude; // ✅ Added correct longitude field

    // ✅ Default Constructor
    public Property() {}

    // ✅ Parameterized Constructor
    public Property(String title, String description, double price, String location, String imageUrl, String type, Double latitude, Double longitude) {
        this.title = title;
        this.description = description;
        this.price = price;
        this.location = location;
        this.imageUrl = imageUrl;
        this.type = type;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    // ✅ Getter & Setter for Latitude
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }

    // ✅ Getter & Setter for Longitude
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
}
