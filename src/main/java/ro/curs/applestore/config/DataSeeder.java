package ro.curs.applestore.config;


import jakarta.annotation.PostConstruct;

import org.springframework.stereotype.Component;
import ro.curs.applestore.entity.Categorie;
import ro.curs.applestore.entity.Produs;
import ro.curs.applestore.repository.CategorieRepository;
import ro.curs.applestore.repository.ProdusRepository;

import java.math.BigDecimal;

@Component
public class DataSeeder{

    private final CategorieRepository categorii;
    private final ProdusRepository produse;

    public DataSeeder(CategorieRepository categorii, ProdusRepository produse) {

        this.categorii = categorii;
        this.produse = produse;
    }


    @PostConstruct
    public void run(){


        Categorie iphone = categorii.save(new Categorie("iPhone","Telefoane Apple"));
        Categorie mac = categorii.save(new Categorie("MacBook","Laptopuri"));
        Categorie ipad = categorii.save(new Categorie("iPad","Tablete Apple"));
        Categorie watch = categorii.save(new Categorie("Apple Watch","Ceasuri inteligente"));
        Categorie casti = categorii.save(new Categorie("Audio","AirPods"));
        Categorie accesorii = categorii.save(new Categorie("Accesorii","Huse, incarcatoare"));


        produse.save(new Produs("iPhone 17 5G 256GB Negru",
                "Ecran Super Retina XDR 6.1 inch, cip A19",
                new BigDecimal("4999.99"),15, iphone));

        produse.save(new Produs("iPhone 17 Pro 5G 256GB Deep Blue",
                "Ecran ProMotion 120Hz, sistem foto triplu",
                new BigDecimal("6699.99"),10, iphone));

        produse.save(new Produs("iPhone 17 Pro Max 5G 256GB Cosmic Orange",
                "Ecran ProMotion 120Hz, sistem foto triplu",
                new BigDecimal("7599.99"),10, iphone));

        produse.save(new Produs("MacBook Air 13 inch M5 16GB/256GB",
                "Laptop ultraportabil, autonomie 18 ore",
                new BigDecimal("5499.99"),10, mac));

        produse.save(new Produs("MacBook Pro 16 inch M5 Pro 32GB/2TB",
                "Ecran Liquid Retina XDR, pentru lucru profesional",
                new BigDecimal("23998.00"),5, mac));

        produse.save(new Produs("Mac mini M4 16GB/256GB",
                "Desktop compact, silentios",
                new BigDecimal("3299.00"), 12, mac));

        produse.save(new Produs("iPad Air 11 M3 128GB",
                "Tableta cu suport Apple Pencil Pro",
                new BigDecimal("3499.00"), 9, ipad));

        produse.save(new Produs("iPad Pro 13 M4 256GB",
                "Ecran Ultra Retina XDR, foarte subtire",
                new BigDecimal("7299.00"), 3, ipad));

        produse.save(new Produs("Apple Watch Series 10 46mm GPS",
                "Ecran mai mare, incarcare rapida",
                new BigDecimal("2299.00"), 20, watch));

        produse.save(new Produs("Apple Watch Ultra 2 49mm",
                "Titan, rezistent, pentru sporturi extreme",
                new BigDecimal("4399.00"), 5, watch));

        produse.save(new Produs("AirPods Pro 3",
                "Anulare activa a zgomotului, audio spatial",
                new BigDecimal("1299.00"), 30, casti));

        produse.save(new Produs("AirPods Max",
                "Casti over-ear cu sunet de inalta fidelitate",
                new BigDecimal("2799.00"), 6, casti));

        produse.save(new Produs("Magic Keyboard pentru iPad Pro 13",
                "Tastatura cu trackpad si port USB-C",
                new BigDecimal("1799.00"), 11, accesorii));

        produse.save(new Produs("Incarcator MagSafe 15W",
                "Incarcare wireless magnetica",
                new BigDecimal("249.00"), 40, accesorii));

        produse.save(new Produs("Incarcator retea Apple 20W",
                "Incarcare rapida",
                new BigDecimal("119.98"),50,accesorii));

        System.out.println("Baza de date produse: " +
                "\nCategorii: " + categorii.count() + "\nProduse: " + produse.count());
    }
}
