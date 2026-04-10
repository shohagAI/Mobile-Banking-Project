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
public class TransferController {
    private final NumberSrvice numberSrvice;
    private final TransectionService transectionService;

    public TransferController(NumberSrvice numberSrvice, TransectionService transectionService) {
        this.numberSrvice = numberSrvice;
        this.transectionService = transectionService;
    }

    @GetMapping("/transfer")
    public String transfer(Model model) {

        return "transfer";
    }

    @PostMapping("enterTransfer")
    public String enterTransfer(@RequestParam String number,
                                @RequestParam double amount,
                                @RequestParam String password,
                                Model model) {
        String aNumber=numberSrvice.getLoginnumber();
        Transection trans = new Transection();

        trans.setNumber(number);
        trans.setAmount(amount);
        trans.setDate(Date.from(Instant.now()));
        trans.settType(TransectionType.TRANSFER);
        trans.setAgentNumberTransection(aNumber);


        transectionService.save(trans);


        return "agentHomePage";

    }
}
