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
public class RechargeController {
   private final TransectionService transectionService;
   private final NumberSrvice numberSrvice;

    public RechargeController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/recharge")
    public String RechargeController() {
        return "recharge";
    }


    @PostMapping("enterRecharge")
    public String enterRecharge(@RequestParam String number,@RequestParam double amount,Model model) {
        String userNumber=numberSrvice.getLoginnumber();

        Transection rechargeTrans=new Transection(number,amount);

        rechargeTrans.setDate(Date.from(Instant.now()));
        rechargeTrans.settType(TransectionType.RECHARGE);
        rechargeTrans.setUserNumberTransection(userNumber);
        System.out.println(number);
        System.out.println(amount);

        transectionService.save(rechargeTrans);



        return "userHomePage";
    }
}
