package com.re.bt3.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.math.BigDecimal;

public class WithdrawAmountValidator implements ConstraintValidator<ValidWithdrawAmount, BigDecimal> {

    private static final BigDecimal MIN_WITHDRAW_AMOUNT = new BigDecimal("50000");
    private static final BigDecimal MULTIPLE_UNIT = new BigDecimal("10000");

    @Override
    public boolean isValid(BigDecimal value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        return value.compareTo(MIN_WITHDRAW_AMOUNT) >= 0
                && value.remainder(MULTIPLE_UNIT).compareTo(BigDecimal.ZERO) == 0;
    }
}
