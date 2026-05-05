package com.example.modgabriel;

import net.minecraft.world.food.FoodProperties;
import java.lang.reflect.Method;

public class Test {
    public static void printMethods() {
        for (Method m : FoodProperties.Builder.class.getDeclaredMethods()) {
            System.out.println(m);
        }
    }
}
