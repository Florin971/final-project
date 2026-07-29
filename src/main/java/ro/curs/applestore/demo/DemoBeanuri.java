package ro.curs.applestore.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class DemoBeanuri implements CommandLineRunner {

    private final HelloService helloService;

    public DemoBeanuri(HelloService helloService) {
        this.helloService = helloService;
        System.out.println("HelloService a fost injectat");
    }


    @Override
    public void run(String... args) throws Exception {
        System.out.println(helloService.sayHello("Florin"));
    }
}
