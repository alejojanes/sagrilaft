package com.data.sagrilaft.task;

import com.data.sagrilaft.service.IndividualService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;


@Component
public class Config {

  @Autowired
  IndividualService individualService;

  @Scheduled(fixedRate = 30000)
  void startProcess(){
    System.out.println("Inicio ejecucion");
    individualService.saveIndividuals();
    System.out.println("Fin ejecucion");
  }

}
