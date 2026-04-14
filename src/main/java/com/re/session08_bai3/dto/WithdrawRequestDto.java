package com.re.session08_bai3.dto;

import com.re.session08_bai3.validation.MultipleOfTenThousand;
import jakarta.validation.constraints.NotNull;

public class WithdrawRequestDto {

    @NotNull(message = "Số tiền không được để trống")
    @MultipleOfTenThousand
    private Long withdrawAmount;

    public Long getWithdrawAmount() {
        return withdrawAmount;
    }

    public void setWithdrawAmount(Long withdrawAmount) {
        this.withdrawAmount = withdrawAmount;
    }
}
