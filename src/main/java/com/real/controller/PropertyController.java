package com.real.controller;

import com.real.model.Property;

import com.real.service.PropertyService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Optional;

@CrossOrigin(origins = "http://localhost:5173") // ✅ Allow frontend access
@RestController
@RequestMapping("/properties")
public class PropertyController {

    private static final Logger logger = LoggerFactory.getLogger(PropertyController.class);
    private final PropertyService propertyService;

    public PropertyController(PropertyService propertyService) {
        this.propertyService = propertyService;
    }

    // ✅ Fetch all properties
    @GetMapping("/all")
    public ResponseEntity<List<Property>> getAllProperties() {
        logger.info("Fetching all properties...");
        List<Property> properties = propertyService.getAllProperties();
        
        if (properties.isEmpty()) {
            logger.warn("No properties found.");
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(properties);
        }
        
        return ResponseEntity.ok(properties);
    }

    // ✅ Fetch properties by type (Buy/Rent)
    @GetMapping("/type/{type}")
    public ResponseEntity<List<Property>> getPropertiesByType(@PathVariable String type) {
        logger.info("Fetching properties by type: {}", type);
        List<Property> properties = propertyService.getPropertiesByType(type);

        if (properties.isEmpty()) {
            logger.warn("No properties found for type: {}", type);
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(properties);
        }

        return ResponseEntity.ok(properties);
    }

    // ✅ Fetch a single property by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getPropertyById(@PathVariable Long id) {
        logger.info("Fetching property with ID: {}", id);
        Optional<Property> property = propertyService.getPropertyById(id);

        if (property.isPresent()) {
            return ResponseEntity.ok(property.get());
        } else {
            logger.warn("Property with ID {} not found.", id);
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Property not found.");
        }
    }

    // ✅ Add a new property
    @PostMapping
    public ResponseEntity<?> addProperty(@RequestBody Property property) {
        logger.info("Received Property: {}", property);

        try {
            // 🔹 Validate required fields
            if (property.getTitle() == null || property.getTitle().isEmpty()) {
                logger.warn("Failed to add property: Title is missing.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Title is required.");
            }
            
            // 🔹 Validate latitude & longitude to avoid React Leaflet errors
          if (property.getLatitude() == null || property.getLongitude() == null) {
                logger.warn("Failed to add property: Latitude and Longitude are required.");
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Latitude and Longitude are required.");
           }

            Property savedProperty = propertyService.addProperty(property);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedProperty);
        } catch (Exception e) {
            logger.error("Error adding property: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Failed to add property.");
        }
    }
}
