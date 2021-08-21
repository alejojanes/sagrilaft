package com.data.sagrilaft.service;


import java.io.IOException;
import java.net.MalformedURLException;

public interface IndividualService {

  void deleteIndividuals();

  void saveIndividuals();

  Integer validateUrl() throws IOException;

}
