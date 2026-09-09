package ro.curs.applestore.config;


import jakarta.annotation.PostConstruct;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ro.curs.applestore.dao.UserRepository;
import ro.curs.applestore.dao.entity.Category;
import ro.curs.applestore.dao.entity.Product;
import ro.curs.applestore.dao.CategoryRepository;
import ro.curs.applestore.dao.ProductRepository;
import ro.curs.applestore.dao.entity.Role;
import ro.curs.applestore.dao.entity.User;

import java.math.BigDecimal;

@Component
public class DataSeeder{

    private final CategoryRepository category;
    private final ProductRepository products;
    private final UserRepository users;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(CategoryRepository category, ProductRepository products, UserRepository users, PasswordEncoder passwordEncoder) {

        this.category = category;
        this.products = products;
        this.users = users;
        this.passwordEncoder = passwordEncoder;
    }



    @PostConstruct
    public void run(){

        if(users.count() == 0) {
            users.save(new User("admin@techstore.ro",
                    passwordEncoder.encode("admin123"),
                    "Florin Juganaru", Role.ADMIN));

            users.save(new User("user@techstore.ro",
                    passwordEncoder.encode("user123"),
                    "Alexandru Dobre", Role.USER));
        }

        if (products.count() > 0) {
            return;
        }

        Category iphone = category.save(new Category("iPhone","Apple Phones"));
        Category mac = category.save(new Category("MacBook","Laptops"));
        Category ipad = category.save(new Category("iPad","Tablet Apple"));
        Category watch = category.save(new Category("Apple Watch","Smart watches"));
        Category headphones = category.save(new Category("Audio","AirPods"));
        Category accessory = category.save(new Category("Accessory","Covers, Phone chargers"));


        add(iphone, "iPhone 17 5G 256GB black",
                "6.1-inch Super Retina XDR display, A19 chip",
                "4999.99", 15, "iphone-17.jpg");

        add(iphone, "iPhone 17 Pro 5G 256GB Deep Blue",
                "Screen ProMotion 120Hz, system triple photo",
                "6699.99", 10, "iphone-17-pro.jpg");

        add(iphone, "iPhone 17 Pro Max 5G 256GB Cosmic Orange",
                "Screen ProMotion 120Hz, system triple photo",
                "7599.99", 10, "iphone-17-pro-max.jpg");

        add(mac, "MacBook Air 13 inch M5 16GB/256GB",
                "Ultraportable laptop, up to 18 hours battery life",
                "5499.99", 10, "macbook-air-13.jpg");

        add(mac, "MacBook Pro 16 inch M5 Pro 32GB/2TB",
                "Screen Liquid Retina XDR, for professional work",
                "23998.00", 5, "macbook-pro-16.jpg");

        add(mac, "Mac mini M4 16GB/256GB",
                "Compact, silent desktop",
                "3299.00", 12, "mac-mini.jpg");

        add(ipad, "iPad Air 11 M3 128GB",
                "Supports Apple Pencil Pro",
                "3499.00", 9, "ipad-air-11.jpg");

        add(ipad, "iPad Pro 13 M4 256GB",
                "Screen Ultra Retina XDR, very thin",
                "7299.00", 3, "ipad-pro-13.jpg");

        add(watch, "Apple Watch Series 10 46mm GPS",
                "Bigger screen, quick charge",
                "2299.00", 20, "watch-series-10.jpg");

        add(watch, "Apple Watch Ultra 2 49mm",
                "Titan, resistant, for extreme sports",
                "4399.00", 5, "watch-ultra-2.jpg");

        add(headphones, "AirPods Pro 3",
                "Noise cancellation, spatial audio",
                "1299.00", 30, "airpods-pro-3.jpg");

        add(headphones, "AirPods Max",
                "Headphones over-ear with high quality sound",
                "2799.00", 6, "airpods-max.jpg");

        add(accessory, "Magic Keyboard for iPad Pro 13",
                "Keyboard with trackpad and port USB-C",
                "1799.00", 11, "magic-keyboard.jpg");

        add(accessory, "Charger MagSafe 15W",
                "Charging wireless magnetic",
                "249.00", 40, "magsafe-charger.jpg");

        add(accessory, "Charger Apple 20W",
                "Quick charging",
                "119.98", 50, "charger-20w.jpg");

        System.out.println("Product database: " +
                "\nCategory: " + category.count() + "\nProduct: " + products.count());
    }


    private void add(Category category, String name, String description,
                     String price, int quantity, String image) {

        Product product = new Product(name, description,
                new BigDecimal(price), quantity, category);


        product.setImageUrl("/images/" + image);

        products.save(product);
    }
}
