package com.hcl.ocp;

public class ShippingService {
    public double getCost(ShippingCost shipping) {
        return shipping.calculateCost();
    }


}