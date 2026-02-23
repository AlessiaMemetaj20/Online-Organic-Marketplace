package com.marketplace.organicmarketplace.config;

import com.marketplace.organicmarketplace.entity.AppUser;
import com.marketplace.organicmarketplace.entity.Product;
import com.marketplace.organicmarketplace.repository.ProductRepository;
import com.marketplace.organicmarketplace.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(ProductRepository productRepository,
                      UserRepository userRepository,
                      PasswordEncoder passwordEncoder) {
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        // ====== Seed ADMIN (që /admin/** të mos japë 403) ======
        if (userRepository.findByUsername("admin").isEmpty()) {
            AppUser admin = new AppUser();
            admin.setUsername("admin");
            admin.setPasswordHash(passwordEncoder.encode("admin123"));
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
        }

        // ====== Seed disa produkte (vetëm nëse DB është bosh) ======
        if (productRepository.count() == 0) {

            Product p1 = new Product();
            p1.setName("Organic Almonds 250g");
            p1.setDescription("Raw organic almonds, perfect for snacks & smoothies.");
            p1.setCategory("Nuts");
            p1.setPrice(6.90);          // <-- DOUBLE (jo BigDecimal)
            p1.setQuantity(50);
            p1.setAuthorized(true);
            p1.setImagePath("/images/almonds.jpg");

            Product p2 = new Product();
            p2.setName("Extra Virgin Olive Oil 500ml");
            p2.setDescription("Cold-pressed EVOO, rich taste, ideal for salads.");
            p2.setCategory("Oils");
            p2.setPrice(11.50);
            p2.setQuantity(30);
            p2.setAuthorized(true);
            p2.setImagePath("/images/olive-oil.jpg");

            Product p3 = new Product();
            p3.setName("Organic Honey 400g");
            p3.setDescription("Pure organic honey from local beekeepers.");
            p3.setCategory("Honey");
            p3.setPrice(7.20);
            p3.setQuantity(40);
            p3.setAuthorized(true);
            p3.setImagePath("/images/honey.jpg");

            Product p4 = new Product();
            p4.setName("Oat Milk 1L");
            p4.setDescription("Plant-based oat milk, creamy and lactose-free.");
            p4.setCategory("Drinks");
            p4.setPrice(2.80);
            p4.setQuantity(80);
            p4.setAuthorized(true);
            p4.setImagePath("/images/oat-milk.jpg");

            Product p5 = new Product();
            p5.setName("Organic Brown Rice 1kg");
            p5.setDescription("Wholegrain brown rice, healthy and filling.");
            p5.setCategory("Grains");
            p5.setPrice(3.90);
            p5.setQuantity(60);
            p5.setAuthorized(true);
            p5.setImagePath("/images/brown-rice.jpg");

            Product p6 = new Product();
            p6.setName("Green Tea 20 bags");
            p6.setDescription("Refreshing organic green tea for daily energy.");
            p6.setCategory("Tea");
            p6.setPrice(3.50);
            p6.setQuantity(70);
            p6.setAuthorized(true);
            p6.setImagePath("/images/green-tea.jpg");

            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);
            productRepository.save(p4);
            productRepository.save(p5);
            productRepository.save(p6);
        }
    }
}