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
public class CashInController {
  private final TransectionService transectionService;
   private final NumberSrvice numberSrvice;

    public CashInController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/cashIn")
    public String agent(){
        return "cashin";
    }

    @PostMapping("enterCashIn")
    public String ecasIn(@RequestParam String number,
                        @RequestParam double amount, Model model) {
     String fromNumber=numberSrvice.getLoginnumber();
        Transection tran = new Transection();
        tran.setNumber(number);
        tran.setAmount(amount);
        tran.setDate(Date.from(Instant.now()));
        tran.settType(TransectionType.CASHIN);
        tran.setAgentNumberTransection(fromNumber);

        System.out.println(tran.getNumber());
        System.out.println(tran.getAmount());
        System.out.println(tran.getDate());
        System.out.println(tran.gettType());

          transectionService.save(tran);

        return "cashin";
    }
}
