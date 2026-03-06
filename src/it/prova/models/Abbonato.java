package it.prova.models;

import java.util.Date;

public class Abbonato {

    private long id;
    private String nome;
    private String cognome;
    private int importoMensile;
    private Date dataDiNascita;
    private Date dataStipula;
    private Date dataCessazione;

    public Abbonato(){}

    public Abbonato(long id, String nome, String cognome, int importoMensile, Date dataDiNascita, Date dataStipula, Date dataCessazione) {
        this.id = id;
        this.nome = nome;
        this.cognome = cognome;
        this.importoMensile = importoMensile;
        this.dataDiNascita = dataDiNascita;
        this.dataStipula = dataStipula;
        this.dataCessazione = dataCessazione;
    }

    public long getId() {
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

    public Date getDataDiNascita() {
        return dataDiNascita;
    }

    public void setDataDiNascita(Date dataDiNascita) {
        this.dataDiNascita = dataDiNascita;
    }

    public Date getDataStipula() {
        return dataStipula;
    }

    public void setDataStipula(Date dataStipula) {
        this.dataStipula = dataStipula;
    }

    public Date getDataCessazione() {
        return dataCessazione;
    }

    public void setDataCessazione(Date dataCessazione) {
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
