package it.prova.service.abbonato;

import it.prova.dao.abbonato.AbbonatoDAO;
import it.prova.models.Abbonato;

import java.time.LocalDate;
import java.util.List;

public interface AbbonatoService  {

    public void setAbbonatoDAO(AbbonatoDAO abbonatoDAO);

    public List<Abbonato> listAll() throws Exception;

    public Abbonato findById(Long idInput) throws Exception;

    public int aggiorna(Abbonato input) throws Exception;

    public int inserisciNuovo(Abbonato input) throws Exception;

    public int rimuovi(Long idDaRimuovere) throws Exception;

    public Abbonato trovaMorePayingAbbonato() throws Exception;

    public List<Abbonato> trovaAbbonatiTra(LocalDate dataInf, LocalDate dataSup) throws Exception;

    public List<Abbonato> trovaAbbonatiUltimi6Mesi() throws Exception;

    public List<Abbonato> trovaConCognomeOverEtaDisdettoDopoAnno(String cognome , int eta, int soglia) throws Exception;

    public List<Abbonato> trovaSituazioniAnomale() throws Exception;

}
