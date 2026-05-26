package org.example.bai02_ss10.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bai02_ss10.dto.AccountRequest;
import org.example.bai02_ss10.entity.User;
import org.example.bai02_ss10.entity.UserAccount;
import org.example.bai02_ss10.exception.BusinessException;
import org.example.bai02_ss10.repository.UserAccountRepository;
import org.example.bai02_ss10.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountService {
    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    public UserAccount create(AccountRequest request){
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new BusinessException("Không tìm thấy user"));

        UserAccount account = new UserAccount();

        account.setUser(user);
        account.setBalance(request.getBalance());

        log.info(
                "Tạo tài khoản thành công cho userId={}",
                user.getId()
        );

        return accountRepository.save(account);
    }
}