package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.Instant;
import java.util.Date;

@Controller
public class PaymentController {
    private final TransectionService transectionService;
  private final NumberSrvice numberSrvice;
    public PaymentController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/payment")
    public String payment() {
        return "payment";
    }
    @PostMapping("/enterPayment")
    public String enterPayment(@RequestParam String number,
                               @RequestParam double amount, Model model) {

        String userNumber=numberSrvice.getLoginnumber();

        Transection transection=new Transection();
        transection.setNumber(number);
        transection.setAmount(amount);
        transection.setDate(Date.from(Instant.now()));
        transection.settType(TransectionType.PAYMENT);
        transection.setUserNumberTransection(userNumber);



        transectionService.save(transection);

        return "userHomePage";
    }
}
