package ro.curs.applestore.demo;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public HelloService() {
        System.out.println("Hello from Service");
    }

    public String sayHello(String florin) {
        return "Hello from Service";
    }
}
