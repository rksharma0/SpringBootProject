package com.DependencyInjectionBakery.frosting;

import org.springframework.stereotype.Component;

@Component
public class ChocolateSyrup implements Frosting{
    @Override
    public String getFrostType() {
        return "Chocolate Syrup";
    }
}
