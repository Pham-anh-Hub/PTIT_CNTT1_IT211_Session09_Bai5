package session09_bai5.ptit_cntt1_it211_session09_bai5;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import session09_bai5.ptit_cntt1_it211_session09_bai5.service.OrderService;

@SpringBootApplication
public class PtitCntt1It211Session09Bai5Application {

    public static void main(String[] args) {
        SpringApplication.run(PtitCntt1It211Session09Bai5Application.class, args);
    }

    @Bean
    public CommandLineRunner runner(OrderService orderService){
        return args -> {
            orderService.createOrder();
        };
    }

}
