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
public class SendMoneyController {

    private final TransectionService transectionService;
    private final NumberSrvice numberSrvice;
    public SendMoneyController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/sendMoney")
        public String sendMoney() {

        return "sendMoney";
        }

        @PostMapping("send")
    public String sendMoney(@RequestParam String number,
                            @RequestParam double amount,
                            @RequestParam String password,
                            Model model){
        if(amount<=100 || password==null){
            return "sendMoney";
        }else {
            String userNumber = numberSrvice.getLoginnumber();
            Transection sendTrans = new Transection(number, amount);
            sendTrans.setDate(Date.from(Instant.now()));
            sendTrans.settType(TransectionType.SENDMINEY);
            sendTrans.setUserNumberTransection(userNumber);
            System.out.println(number);
            System.out.println(amount);

            transectionService.save(sendTrans);


            return "userHomePage";
        }
        }


}
