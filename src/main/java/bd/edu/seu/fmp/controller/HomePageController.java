package bd.edu.seu.fmp.controller;

import bd.edu.seu.fmp.NumberSrvice;
import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.dto.TransectionDto;
import bd.edu.seu.fmp.model.Transection;
import bd.edu.seu.fmp.service.TransectionService;
import bd.edu.seu.fmp.totalBalanceTransfer.TotalBalance;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;


import java.util.List;


@Controller
public class HomePageController {
    private final TotalBalance totalBalance;

    private  final TransectionService transectionService;
   private final NumberSrvice numberSrvice;
    public HomePageController(TotalBalance totalBalance, TransectionService transectionService, NumberSrvice numberSrvice) {
        this.totalBalance = totalBalance;
        this.transectionService = transectionService;
        this.numberSrvice = numberSrvice;
    }

    @GetMapping("/home")
    public String homepage( Model model){

        return "userHomePage";
    }


  @PostMapping("check")
    public String check(@ModelAttribute TransectionDto dto,
                        Model model){

        String userNumber=numberSrvice.getLoginnumber();

      List<Transection> costORHistory=transectionService.userHistoryOrCost(userNumber);
      List<Transection> list=transectionService.cashInAmount(userNumber,TransectionType.CASHIN);
      List<Transection> paybillList=transectionService.paybill(userNumber,TransectionType.PAYBILL);
      List<Transection> payment=transectionService.payment(userNumber,TransectionType.PAYMENT);
      //List<Transection> cost=transectionService.userHistory(balanceNUmber);

      double amount=0;
      for(Transection t:list){
          amount+=t.getAmount();
      }

      double cost=0;
      for(Transection t:costORHistory){
          cost+=t.getAmount();
      }
    double paybill=0;
      for(Transection t:paybillList){
          paybill+=t.getAmount();
      }

      double paymentAmount=0;
      for(Transection t:payment){
          paymentAmount+=t.getAmount();
      }


      double Balance=(((amount-cost)+paybill)+paymentAmount);

      totalBalance.setAccountBalance(Balance);
      model.addAttribute("amountB",Balance);



      System.out.println("balance"+Balance);
      System.out.println("cost"+cost);
      System.out.println("paybill"+paybill);
      System.out.println("paument"+payment);

        return "userHomePage";
  }


}
