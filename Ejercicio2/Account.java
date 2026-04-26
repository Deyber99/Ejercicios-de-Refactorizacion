package Ejercicio2;

import Ejercicio2.AccountType;

public class Account {
    private int daysOverdrawn;

    double bankCharge() {
        double result = 4.5;
        if (daysOverdrawn > 0)
            result += type.overdraftCharge(daysOverdrawn);
        return result;
    }

}