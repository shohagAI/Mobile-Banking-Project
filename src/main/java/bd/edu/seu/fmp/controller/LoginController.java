package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.AccountType;
import bd.edu.seu.fmp.dto.LoginDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.RegistrationService;
import bd.edu.seu.fmp.service.TransectionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Controller
public class LoginController {
private final NumberSrvice numberSrvice;
 private final RegistrationService registrationService;
 private final TransectionService transectionService;

    public LoginController(NumberSrvice numberSrvice, RegistrationService registrationService, TransectionService transectionService) {
        this.numberSrvice = numberSrvice;
        this.registrationService = registrationService;
        this.transectionService = transectionService;
    }


    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("dto", new LoginDto());
        return "login";
    }


    @PostMapping("/signin")
    public String loginPost(@ModelAttribute LoginDto dto ,Model model) {

        model.addAttribute("dto", new LoginDto());





        Registration registration=registrationService.get(dto.getNumber());
        System.out.println(dto.getNumber());
        String number = dto.getNumber();

       numberSrvice.setLoginnumber(dto.getNumber());

         if(registration.getAccountType()== AccountType.admin && dto.getPassword().equals(registration.getPassword()) && dto.getNumber().equals(registration.getNumber())){

            return "dashboard";

        }else if(registration.getAccountType()==AccountType.user && dto.getNumber().equals(registration.getNumber()) && dto.getPassword().equals(registration.getPassword())){

             List<Transection> list=transectionService.get(dto.getNumber());
             double amount=0;
             for(Transection t:list){
                 amount+=t.getAmount();
             }
             model.addAttribute("amount",amount);
             System.out.println(amount);

             model.addAttribute("dto", new LoginDto());
             return "userHomePage";
        }else if(registration.getAccountType()==AccountType.agent && dto.getNumber().equals(registration.getNumber()) && dto.getPassword().equals(registration.getPassword())){
             model.addAttribute("dto", new LoginDto());
             return "agentHomePage";
         }else {
             model.addAttribute("dto", new LoginDto());
             return "redirect:/login";
         }

    }



}