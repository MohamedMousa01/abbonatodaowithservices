package it.prova.models;

import java.time.LocalDate;
import java.util.Date;

public class Abbonato {

    private Long id;
    private String nome;
    private String cognome;
    private int importoMensile;
    private LocalDate dataDiNascita;
    private LocalDate dataStipula;
    private LocalDate dataCessazione;

    public Abbonato(){}

    public Abbonato(long id, String nome, String cognome, int importoMensile, LocalDate dataDiNascita, LocalDate dataStipula, LocalDate dataCessazione) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.importoMensile = importoMensile;
        this.dataDiNascita = dataDiNascita;
        this.dataStipula = dataStipula;
        this.dataCessazione = dataCessazione;
    }

    public Long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    public int getImportoMensile() {
        return importoMensile;
    }

    public void setImportoMensile(int importoMensile) {
        this.importoMensile = importoMensile;
    }

    public LocalDate getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(LocalDate dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public LocalDate getDataStipula() {
        return dataStipula;
    }

    public void setDataStipula(LocalDate dataStipula) {
        this.dataStipula = dataStipula;
    }

    public LocalDate getDataCessazione() {
        return dataCessazione;
    }

    public void setDataCessazione(LocalDate dataCessazione) {
        this.dataCessazione = dataCessazione;
    }

    @Override
    public String toString() {
        return "Abbonato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cognome='" + cognome + '\'' +
                ", importoMensile=" + importoMensile +
                ", dataDiNascita=" + dataDiNascita +
                ", dataStipula=" + dataStipula +
                ", dataCessazione=" + dataCessazione +
                '}';
    }
}
