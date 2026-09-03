package ro.curs.applestore.config;


import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Component;
import ro.curs.applestore.dao.entity.Category;
import ro.curs.applestore.dao.entity.Product;
import ro.curs.applestore.dao.CategoryRepository;
import ro.curs.applestore.dao.ProductRepository;

import java.math.BigDecimal;

@Component
public class DataSeeder{

    private final CategoryRepository category;
    private final ProductRepository products;

    public DataSeeder(CategoryRepository category, ProductRepository products) {

        this.category = category;
        this.products = products;
    }


    @PostConstruct
    public void run(){


        Category iphone = category.save(new Category("iPhone","Apple Phones"));
        Category mac = category.save(new Category("MacBook","Laptops"));
        Category ipad = category.save(new Category("iPad","Tablet Apple"));
        Category watch = category.save(new Category("Apple Watch","Smart watches"));
        Category headphones = category.save(new Category("Audio","AirPods"));
        Category accessory = category.save(new Category("Accessory","Covers, Phone chargers"));


        products.save(new Product("iPhone 17 5G 256GB black",
                "6.1-inch Super Retina XDR display, A19 chip",
                new BigDecimal("4999.99"),15, iphone));

        products.save(new Product("iPhone 17 Pro 5G 256GB Deep Blue",
                "Screen ProMotion 120Hz, system triple photo",
                new BigDecimal("6699.99"),10, iphone));

        products.save(new Product("iPhone 17 Pro Max 5G 256GB Cosmic Orange",
                "Screen ProMotion 120Hz, system triple photo",
                new BigDecimal("7599.99"),10, iphone));

        products.save(new Product("MacBook Air 13 inch M5 16GB/256GB",
                "Ultraportable laptop, up to 18 hours battery life",
                new BigDecimal("5499.99"),10, mac));

        products.save(new Product("MacBook Pro 16 inch M5 Pro 32GB/2TB",
                "Screen Liquid Retina XDR, for professional work",
                new BigDecimal("23998.00"),5, mac));

        products.save(new Product("Mac mini M4 16GB/256GB",
                "Compact, silent desktop",
                new BigDecimal("3299.00"), 12, mac));

        products.save(new Product("iPad Air 11 M3 128GB",
                "Supports Apple Pencil Pro",
                new BigDecimal("3499.00"), 9, ipad));

        products.save(new Product("iPad Pro 13 M4 256GB",
                "Screen Ultra Retina XDR, very thin",
                new BigDecimal("7299.00"), 3, ipad));

        products.save(new Product("Apple Watch Series 10 46mm GPS",
                "Bigger screen, quick charge",
                new BigDecimal("2299.00"), 20, watch));

        products.save(new Product("Apple Watch Ultra 2 49mm",
                "Titan, resistant, for extreme sports",
                new BigDecimal("4399.00"), 5, watch));

        products.save(new Product("AirPods Pro 3",
                "Noise cancellation, spatial audio",
                new BigDecimal("1299.00"), 30, headphones));

        products.save(new Product("AirPods Max",
                "Headphones over-ear with high quality sound",
                new BigDecimal("2799.00"), 6, headphones));

        products.save(new Product("Magic Keyboard for iPad Pro 13",
                "Keyboard with trackpad and port USB-C",
                new BigDecimal("1799.00"), 11, accessory));

        products.save(new Product("Charger MagSafe 15W",
                "Charging wireless magnetic",
                new BigDecimal("249.00"), 40, accessory));

            products.save(new Product("Charger Apple 20W",
                "Quick charging",
                new BigDecimal("119.98"),50,accessory));

        System.out.println("Product database: " +
                "\nCategory: " + category.count() + "\nProduct: " + products.count());
    }
}
