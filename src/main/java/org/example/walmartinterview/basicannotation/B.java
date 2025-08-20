package org.example.walmartinterview.basicannotation;

import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class B implements CommonInterface{
    @Override
    public void disp() {
        System.out.println("B");
    }
}
