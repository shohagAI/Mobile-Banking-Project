package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.Utility.AccountType;
import bd.edu.seu.fmp.dto.LoginDto;
import bd.edu.seu.fmp.dto.RegistrationDto;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.service.RegistrationService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegistrationController {
    private final RegistrationService registrationService;

    public RegistrationController(RegistrationService registrationService) {
        this.registrationService = registrationService;
    }


    @GetMapping("/registration")
    public String registration(Model model) {

        model.addAttribute("dto", new RegistrationDto());

        return "registration";
    }



    @PostMapping("signup")
    public String regigistration(@ModelAttribute RegistrationDto dto,Model model){
      model.addAttribute("dto",new RegistrationDto());




        Registration registration = new Registration();
      if(dto.getName() != null && dto.getNumber().length()==11 && dto.getPassword() != null && dto.getPassword().length()>=5 ) {
          registration.setName(dto.getName());
          registration.setNumber(dto.getNumber());
          registration.setPassword(dto.getPassword());

          if (dto.getName().contains("@admin")){
              registration.setAccountType(AccountType.admin);
          } else if (dto.getName().contains("@agent")) {
              registration.setAccountType(AccountType.agent);
          } else {
              registration.setAccountType(AccountType.user);
          }

          registrationService.save(registration);

          LoginDto loginDto = new LoginDto();
         loginDto.setSuccesDto(true);
         model.addAttribute("dto",loginDto);

          return "login";
      }else {
          System.out.println("Please enter info of your registration");

          RegistrationDto registrationDto = new RegistrationDto();
          registrationDto.setSuccessRegDto(true);
          model.addAttribute("dto",registrationDto);

        return "registration";
    }

}


}
