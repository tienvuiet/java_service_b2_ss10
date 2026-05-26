package org.example.bai02_ss10.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai02_ss10.dto.PaymentRequest;
import org.example.bai02_ss10.entity.Order;
import org.example.bai02_ss10.entity.User;
import org.example.bai02_ss10.entity.UserAccount;
import org.example.bai02_ss10.exception.BusinessException;
import org.example.bai02_ss10.repository.OrderRepository;
import org.example.bai02_ss10.repository.UserAccountRepository;
import org.example.bai02_ss10.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    @Transactional
    public String pay(PaymentRequest request) {
        try {
            if(request.getAmount() == 9999){
                throw new RuntimeException("Đứt kết nối DB");
            }

            User user = userRepository
                    .findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy userId={}", request.getUserId());
                        return new BusinessException("User không tồn tại");
                    });

            Order order = orderRepository
                    .findById(request.getOrderId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy orderId={}",
                                request.getOrderId()
                        );

                        return new BusinessException("Order không tồn tại");
                    });

            if(!order.getUser().getId().equals(user.getId())){

                log.warn(
                        "User {} cố thanh toán order {} không thuộc sở hữu",
                        user.getId(),
                        order.getId()
                );

                throw new BusinessException("Không có quyền thanh toán");
            }

            if("PAID".equals(order.getStatus())){
                log.warn(
                        "Order {} đã thanh toán trước đó",
                        order.getId()
                );

                throw new BusinessException("Order đã được thanh toán");
            }

            UserAccount account = accountRepository
                    .findByUserId(user.getId())
                    .orElseThrow(() -> {

                        log.warn(
                                "User {} chưa có tài khoản",
                                user.getId()
                        );

                        return new BusinessException("Không tìm thấy tài khoản");
                    });

            if(account.getBalance() < request.getAmount()){

                log.warn(
                        "Tài khoản không đủ tiền. userId={}, balance={}, amount={}",
                        user.getId(),
                        account.getBalance(),
                        request.getAmount()
                );

                throw new BusinessException("Số dư không đủ");
            }

            account.setBalance(account.getBalance() - request.getAmount());
            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info(
                    "Thanh toán thành công. orderId={}, userId={}, amount={}",
                    order.getId(),
                    user.getId(),
                    request.getAmount()
            );

            return "Thanh toán thành công";

        } catch (BusinessException e){
            throw e;
        }
        catch (Exception e){
            log.error("Lỗi hệ thống khi thanh toán", e);
            throw e;
        }
    }
}
