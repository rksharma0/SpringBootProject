package com.DependencyInjectionBakery.config;

import com.DependencyInjectionBakery.backer.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupRunner implements CommandLineRunner {
    private final CakeBaker cakeBaker;

    public StartupRunner(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
