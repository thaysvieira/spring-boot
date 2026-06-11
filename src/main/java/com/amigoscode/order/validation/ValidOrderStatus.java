package com.amigoscode.order.validation;

import jakarta.validation.Constraint;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// TODO: 4 - Create a custom validation annotation @ValidOrderStatus:
//  - @Constraint(validatedBy = OrderStatusValidator.class)
//  - @Target({ElementType.FIELD})
//  - @Retention(RetentionPolicy.RUNTIME)
//  - Add the required attributes: message(), groups(), payload()
//  - Default message: "Status must be one of: PENDING, SHIPPED, DELIVERED, CANCELLED"
//  Then apply @ValidOrderStatus to the status field in CreateOrderRequest
@Constraint(validatedBy = OrderStatusValidator.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidOrderStatus{
    String message() default "Status must be one of: PENDING, SHIPPED, DELIVERED, CANCELLED";
    String groups() default "";
    String payload() default "";

}