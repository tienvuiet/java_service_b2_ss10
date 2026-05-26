package org.example.bai02_ss10.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai02_ss10.dto.OrderRequest;
import org.example.bai02_ss10.entity.Order;
import org.example.bai02_ss10.entity.User;
import org.example.bai02_ss10.exception.BusinessException;
import org.example.bai02_ss10.repository.OrderRepository;
import org.example.bai02_ss10.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Order create(OrderRequest request){

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> {
                    log.warn("Không tìm thấy userId={}", request.getUserId());
                    return new BusinessException("User không tồn tại");
                });

        Order order = new Order();

        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");

        log.info(
                "Tạo đơn hàng thành công. userId={}, amount={}",
                user.getId(),
                request.getTotalAmount()
        );

        return orderRepository.save(order);
    }
}
