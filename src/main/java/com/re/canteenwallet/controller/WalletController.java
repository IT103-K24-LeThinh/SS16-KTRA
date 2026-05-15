package com.re.canteenwallet.controller;

import com.re.canteenwallet.entity.Wallet;
import com.re.canteenwallet.repository.WalletRepository;
import com.re.canteenwallet.service.WalletService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("")
@RequiredArgsConstructor
public class WalletController {
    private final WalletService walletService;
    private final WalletRepository walletRepository;

    @GetMapping("/")
    public String index(Model model) {
        List<Wallet> wallets = walletRepository.findAll();
        model.addAttribute("wallets", wallets);
        return "index";
    }

    @GetMapping("/transfer")
    public String showTransferForm(Model model) {
        List<Wallet> wallets = walletRepository.findAll();
        model.addAttribute("wallets", wallets);
        return "transfer";
    }

    @PostMapping("/transfer")
    public String doTransfer(
            @RequestParam Long fromWalletId,
            @RequestParam Long toWalletId,
            @RequestParam Double amount,
            Model model) {
        try {
            walletService.transferMoney(fromWalletId, toWalletId, amount);
            model.addAttribute("message", "Chuyển tiền thành công!");
            model.addAttribute("messageType", "success");
        } catch (Exception e) {
            model.addAttribute("message", "Lỗi: " + e.getMessage());
            model.addAttribute("messageType", "error");
        }

        List<Wallet> wallets = walletRepository.findAll();
        model.addAttribute("wallets", wallets);
        return "transfer";
    }
}
