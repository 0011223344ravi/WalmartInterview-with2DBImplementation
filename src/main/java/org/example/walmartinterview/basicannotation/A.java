package org.example.walmartinterview.basicannotation;

import org.springframework.stereotype.Component;

@Component
public class A implements CommonInterface{
    @Override
    public void disp() {
        System.out.println("A");
    }
}
