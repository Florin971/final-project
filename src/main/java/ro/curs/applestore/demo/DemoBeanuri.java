package ro.curs.applestore.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import java.util.Arrays;


@Component
public class DemoBeanuri implements CommandLineRunner {

    private final HelloService helloService;
    private final ApplicationContext context;


    public DemoBeanuri(HelloService helloService,
                       ApplicationContext context) {
        this.helloService = helloService;
        this.context = context;
        System.out.println("HelloService a fost injectat");

        System.out.println("\n Beanurile mele: ");
        Arrays.stream(context.getBeanDefinitionNames())
                .filter(nume -> nume.toLowerCase().contains("Hello")
                        || nume.toLowerCase().contains("demo"))
                .forEach(System.out::println);

    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("\nTotal bean-uri in aplicatie: "
                + context.getBeanDefinitionNames().length);
    }
}
