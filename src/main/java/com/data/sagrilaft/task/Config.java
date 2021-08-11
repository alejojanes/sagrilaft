package com.data.sagrilaft.task;

import com.data.sagrilaft.service.EntityService;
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

  @Autowired
  EntityService entityService;

  @PostConstruct
  void startProcess(){
    log.info("Inicio borrado de datos");
    individualService.deleteIndividuals();
    entityService.deleteEntity();
    log.info("Fin borrado de datos");
    log.info("Inicio insercion nuevos datos");
    individualService.saveIndividuals();
    entityService.saveEntity();
    log.info("Fin insercion nuevos datos");
  }

}
