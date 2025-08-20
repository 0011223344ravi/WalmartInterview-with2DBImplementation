package org.example.walmartinterview.basicannotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.SpringBootConfiguration;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class BasicAnnotations {
    @Autowired
    public CommonInterface commonInterface;

    @Autowired

    @Qualifier("a")
    public CommonInterface commonInterfaceA;



    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(BasicAnnotations.class, args);

        BasicAnnotations app = context.getBean(BasicAnnotations.class);
         //app.commonInterface.disp();
        app.commonInterfaceA.disp();

    }
}
