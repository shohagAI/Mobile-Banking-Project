package bd.edu.seu.fmp.service;

import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.repository.RegistrationRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RegistrationService {
    private final RegistrationRepository registrationRepository;

    public RegistrationService(RegistrationRepository registrationRepository) {
        this.registrationRepository = registrationRepository;
    }


    public Registration save(Registration registration) {
        return registrationRepository.save(registration);
    }



    public Registration get(String number) {
      Optional<Registration> optional= registrationRepository.findByNumber(number);
      if(optional.isEmpty()){
          return null;
      }else{
          return optional.get();
      }
    }








//    public Registration findType(String type){
//        Optional<Registration> opt=registrationRepository.findByRegistrationType(type);
//        if (opt.isEmpty()){
//            return null;
//
//        }else {
//            return opt.get();
//        }
//    }



    public List<Registration> getAll(Registration registration) {
        return registrationRepository.findAll();
    }
}
