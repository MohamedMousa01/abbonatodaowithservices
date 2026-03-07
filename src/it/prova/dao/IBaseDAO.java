package it.prova.dao;

import it.prova.models.Abbonato;

import java.sql.Connection;
import java.time.LocalDate;
import java.util.List;

public interface IBaseDAO<T> {


    public List<T> list() throws Exception;

    public T get(Long idInput) throws Exception;

    public int update(T input) throws Exception;

    public int insert(T input) throws Exception;

    public int delete(Long idDaRimuovere) throws Exception;

    public T getMorePaying() throws Exception;

    public List<Abbonato> getAllAbbonatiInBetween(LocalDate dataInf, LocalDate dataSup)  throws Exception;

    public List<Abbonato> getLast6Month() throws Exception;

    public List<Abbonato> getAllAbbonatiOverEtaDisdettoDopoSogliaConCognome(String cognome, int eta, int anno) throws Exception;

    public List<Abbonato> getAllSituazioniAnomale() throws Exception;


    public void setConnection(Connection connection);

}
