package az.developia.restaurantservice.mapper;

import az.developia.restaurantservice.entity.CustomerEntity;
import az.developia.restaurantservice.response.CustomerResponse;

public class CustomerMapper {
    public static CustomerResponse toDTO(CustomerEntity customer) {
        CustomerResponse response = new CustomerResponse();
        response.setId(customer.getId());
        response.setName(customer.getName());
        response.setSurname(customer.getSurname());
        response.setEmail(customer.getEmail());
        response.setPhone(customer.getPhone());
        response.setBirthday(customer.getBirthday());
        response.setUsername(customer.getUser().getUsername());
        response.setProfilePictureUrl(customer.getProfilePictureUrl());

        return response;
    }
}
