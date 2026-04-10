package bd.edu.seu.fmp.repository;

import bd.edu.seu.fmp.Utility.TransectionType;
import bd.edu.seu.fmp.model.Registration;
import bd.edu.seu.fmp.model.Transection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TransectionRepository extends JpaRepository<Transection, Integer> {
   List<Transection> findByNumberOrUserNumberTransection(String number, String userNumber);
    List<Transection> findByNumber(String number);

    List<Transection> findByNumberAndTType(String number, TransectionType type);//cashin/transefr using number and type

    List<Transection> findByUserNumberTransection(String number);//cost find

   // List<Transection> findByNumber(String number, TransectionType type);//paybill


    //agent history
    List<Transection> findByNumberAndTTypeOrAgentNumberTransection(String number,TransectionType type,String aNumber);
    //cost
    List<Transection> findByAgentNumberTransection(String number);






}
