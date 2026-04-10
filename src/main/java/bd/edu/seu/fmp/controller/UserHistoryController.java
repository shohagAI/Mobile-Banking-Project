package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;


import java.util.List;

@Controller
public class UserHistoryController {
  private final TransectionService transectionService;
    private final NumberSrvice numberSrvice;

    public UserHistoryController(TransectionService transectionService, NumberSrvice numberSrvice) {
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/history")
    public String UserHistoryController( Model model) {
        String userNumber=numberSrvice.getLoginnumber();
        List<Transection> allHistory=transectionService.allHistory(userNumber,userNumber);

        model.addAttribute("transectionList", allHistory);


        return "history";
    }
}
