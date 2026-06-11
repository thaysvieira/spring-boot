package com.amigoscode.order.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.List;

// TODO: 4 - Implement the ConstraintValidator for @ValidOrderStatus:
//  - Implement ConstraintValidator<ValidOrderStatus, String>
//  - Define a List of valid statuses: PENDING, SHIPPED, DELIVERED, CANCELLED
//  - In isValid(), return true if value is null (let @NotBlank handle null) or if value is in the list
public class OrderStatusValidator implements ConstraintValidator<ValidOrderStatus, String> {
    private final List<Status> statuses = List.of(Status.PENDING,
            Status.SHIPPED, Status.DELIVERED,Status.CANCELLED);
    @Override
    public void initialize(ValidOrderStatus constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value == null || statuses.contains(value);
    }

}
