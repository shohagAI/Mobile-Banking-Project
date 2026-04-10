package bd.edu.seu.fmp.controller;


import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.dto.LoginDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import jakarta.transaction.Transaction;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.Instant;
import java.util.Date;
import java.util.List;

@Controller
public class CashOutController {

    public String getUsername() {
        return getUsername();
    }
    public void setUsername(String username) {
        this.setUsername(username);
    }


private final TransectionService transectionService;
private final NumberSrvice numberSrvice;
private final RegistrationService registrationService;
private final TotalBalance totalBalance;//for total account balance
    public CashOutController(TransectionService transectionService, NumberSrvice numberSrvice, RegistrationService registrationService, TotalBalance totalBalance) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
        this.registrationService = registrationService;
        this.totalBalance = totalBalance;
    }

    @GetMapping("/cashout")
    public String cashout() {


        return "cashout";
    }



    @PostMapping("enter")
    public String enter(@RequestParam String number,
                        @RequestParam double amount,
                        @RequestParam String password,
                        RedirectAttributes redirectAttributes,
                        Model model) {
        String balanceNumber=numberSrvice.getLoginnumber();
        Registration registration = registrationService.get(numberSrvice.getLoginnumber());
        double accountBalance=totalBalance.getAccountBalance();


      if (amount >= 100 && accountBalance<amount && password.equals(registration.getPassword())) {
          Transection trans = new Transection(number, amount);

          trans.setNumber(trans.getNumber());
          trans.setAmount(trans.getAmount());
          trans.setDate(Date.from(Instant.now()));
          trans.settType(TransectionType.CASHOUT);
          trans.setUserNumberTransection(balanceNumber);


          System.out.println("To number cash  " + number);
          System.out.println("from number cash " + balanceNumber);
          System.out.println("password" + registration.getPassword());
          System.out.println("mumber " + registration.getNumber());

          transectionService.save(trans);
          redirectAttributes.addFlashAttribute("success", "✅ Successfully CashOut!");
          return "userHomePage";
      } else {
          redirectAttributes.addFlashAttribute("error", "❌ CashOut Failed! Insufficient Balance.");
          boolean a = true;
          model.addAttribute("a", a);
          return "cashout";
      }


  }


//
}
