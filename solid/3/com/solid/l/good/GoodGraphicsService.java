package com.solid.l.good;

import java.security.Provider;

public class GoodGraphicsService {

    public void checkForArea(Shape shape) {
        int area = shape.getArea();

        System.out.println("Shape details:" + shape);
        System.out.println("Area: " + shape.getArea());


    }

}
