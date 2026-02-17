package org.example;

public interface DiscountPolicy {
    Money apply(Money basePrice);
}
