package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class agenyHistoryController {
    private final TransectionService transectionService;
    private final NumberSrvice numberSrvice;

    public agenyHistoryController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/agentHistory")
    public String history(Model model) {
        String agentNUmber=numberSrvice.getLoginnumber();
        List<Transection> agentHisotory=transectionService.agentHistory(agentNUmber, TransectionType.TRANSFER,agentNUmber);
        model.addAttribute("history", agentHisotory);


        return "agentHistory";
    }
}
