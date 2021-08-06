package com.data.sagrilaft.task;

import com.data.sagrilaft.service.IndividualService;
import javax.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class Config {

  @Autowired
  IndividualService individualService;

  @PostConstruct
  void startProcess(){
    log.info("Inicio borrado de datos");
    individualService.deleteIndividuals();
    log.info("Fin borrado de datos");
    log.info("Inicio insercion nuevos datos");
    individualService.saveIndividuals();
    log.info("Fin insercion nuevos datos");
  }

}
