package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class dashboardController {
    private final TransectionService transectionService;

    public dashboardController(TransectionService transectionService) {
        this.transectionService = transectionService;
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Transection> list=transectionService.getAll();
        double amount=0;
        for(Transection t:list){
            amount+=t.getAmount();
        }
        model.addAttribute("amountT",amount);
        model.addAttribute("transections",list);


        return "dashboard";
    }
}
