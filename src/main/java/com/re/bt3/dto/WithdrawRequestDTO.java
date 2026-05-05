package com.re.bt3.dto;

import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

import com.re.bt3.validation.ValidWithdrawAmount;

public class WithdrawRequestDTO {

    @NotNull(message = "So tien rut khong duoc de trong")
    @ValidWithdrawAmount
    private BigDecimal withdrawAmount;

    public BigDecimal getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(BigDecimal withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
