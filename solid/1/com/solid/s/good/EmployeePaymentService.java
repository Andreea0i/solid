package com.solid.s.good;

public class EmployeePaymentService {
    private EmployeeAdditionalPaymentService additionalPaymentService;

    public EmployeePaymentService(EmployeeAdditionalPaymentService additionalPaymentService) {
        this.additionalPaymentService = additionalPaymentService;
    }

    public int calculatePay(GoodEmployee employee) {
        int basePay = 0;
        switch (employee.getStatus()) {
            case "A":
                basePay = 100;
                break;
            case "B":
                 basePay = 80;
                 break;
            case "C":
                 basePay = 50;
                 break;
        }
        return basePay + additionalPaymentService.getAdditionalPayment(employee);
    }
}
