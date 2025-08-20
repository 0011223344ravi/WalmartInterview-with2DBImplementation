package org.example.walmartinterview;

import org.example.walmartinterview.basicannotation.BasicAnnotations;
import org.example.walmartinterview.basicannotation.CommonInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class WalmartInterviewApplication {
    @Autowired
    private CommonInterface commonInterface;
    @Autowired
    @Qualifier("a")
    private CommonInterface commonInterfaceA;

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(WalmartInterviewApplication.class, args);
        WalmartInterviewApplication app = context.getBean(WalmartInterviewApplication.class);
        app.commonInterface.disp();
        app.commonInterfaceA.disp();

    }

}
