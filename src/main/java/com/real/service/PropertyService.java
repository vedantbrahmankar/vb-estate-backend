package com.real.service;
import com.real.model.Property;

import com.real.repository.PropertyRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PropertyService {
	private final PropertyRepository propertyRepository;
	public PropertyService(PropertyRepository propertyRepository) {
		this.propertyRepository=propertyRepository;
	}
	public List<Property> getAllProperties() {
        return propertyRepository.findAll();
    }
	public List<Property> getPropertiesByType(String type) {
	    return propertyRepository.findByType(type);
	}
	public Optional<Property> getPropertyById(Long id) {
        return propertyRepository.findById(id);
    }

	


    public Property addProperty(Property property) {
        return propertyRepository.save(property);
    }

}
