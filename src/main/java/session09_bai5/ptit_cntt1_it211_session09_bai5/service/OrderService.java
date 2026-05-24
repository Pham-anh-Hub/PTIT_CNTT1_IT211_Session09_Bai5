package session09_bai5.ptit_cntt1_it211_session09_bai5.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OrderService {
    public void createOrder() {
        // Giả lập lỗi
        log.error("Đứt kết nối DB!");
        throw new RuntimeException("Đứt kết nối DB!");
    }

}