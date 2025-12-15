package com.DependencyInjectionBakery.backer;

import com.DependencyInjectionBakery.frosting.Frosting;
import com.DependencyInjectionBakery.syrup.Syrup;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(Frosting frosting, Syrup syrup) {
        this.frosting = frosting;
        this.syrup = syrup;
    }
    public void bakeCake() {
        System.out.println("🍰 Baking cake with:");
        System.out.println("- " + frosting.getFrostType());
        System.out.println("- " + syrup.getSyrupType());
    }
}
