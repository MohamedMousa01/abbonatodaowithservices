package it.prova.service;

import it.prova.dao.abbonato.AbbonatoDAOImpl;
import it.prova.service.abbonato.AbbonatoService;
import it.prova.service.abbonato.AbbonatoServiceImpl;

public class MyServiceFactory {

    public static AbbonatoService getAbbonatoServive(){
        AbbonatoService abbonatoService = new AbbonatoServiceImpl();
        abbonatoService.setAbbonatoDAO(new AbbonatoDAOImpl());
        return abbonatoService;
    }

}
