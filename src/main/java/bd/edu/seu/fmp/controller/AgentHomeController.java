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

import java.util.List;

@Controller
public class AgentHomeController {
    private  final TransectionService transectionService;
   private final NumberSrvice numberSrvice;

    public AgentHomeController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/agentH")
    public String agentHomePage() {

        return "agentHomePage";
    }


    @PostMapping("checkA")
    public String checkA( Model model) {
        String agentNUmber=numberSrvice.getLoginnumber();
        double Balance=100000;
        List<Transection> transferList=transectionService.transfer(agentNUmber, TransectionType.TRANSFER);
       List<Transection> costList=transectionService.cost(agentNUmber);
        double amountT=0;
        for(Transection trans:transferList){
            amountT+=trans.getAmount();
        }

        double costAmount=0;
    for(Transection trans:costList){
    costAmount+=trans.getAmount();
   }


        Balance=((Balance+amountT)-costAmount);
        System.out.println("cost"+costAmount);
        System.out.println("amountA"+amountT);
        model.addAttribute("agentBalance",Balance);
        return "agentHomePage";
    }
}
