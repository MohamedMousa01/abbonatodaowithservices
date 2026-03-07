package it.prova.dao.abbonato;

import it.prova.dao.AbstractMySQLDAO;
import it.prova.models.Abbonato;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AbbonatoDAOImpl extends AbstractMySQLDAO implements AbbonatoDAO {

    public void setConnection(Connection connection) {
        this.connection = connection;
    }


    @Override
    public List<Abbonato> list() throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        ArrayList<Abbonato> result = new ArrayList<Abbonato>();
        try (Statement ps = connection.createStatement(); ResultSet rs = ps.executeQuery("select * from abbonato")) {

            while (rs.next()) {
                Abbonato userTemp = new Abbonato();
                userTemp.setNome(rs.getString("NOME"));
                userTemp.setCognome(rs.getString("COGNOME"));
                userTemp.setImportoMensile(rs.getInt("importomensile"));
                userTemp.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                userTemp.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                userTemp.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);
                userTemp.setId(rs.getLong("id"));
                result.add(userTemp);

            }

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }


    @Override
    public Abbonato get(Long idInput) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (idInput == null || idInput < 1)
            throw new Exception("Valore di input non ammesso.");

        Abbonato result = null;
        try(PreparedStatement ps = connection.prepareStatement("select * from user where id=?")) {

            ps.setLong(1, idInput);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    result = new Abbonato();
                    result.setNome(rs.getString("NOME"));
                    result.setCognome(rs.getString("COGNOME"));
                    result.setImportoMensile(rs.getInt("importomensile"));
                    result.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                    result.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                    result.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);
                    result.setId(rs.getLong("ID"));
                } else {
                    result = null;
                }
            } // niente catch qui
        }catch (Exception e) {
            e.printStackTrace();
            throw e;
        }

        return null;
    }

    @Override
    public int insert(Abbonato input) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (input == null)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement(
                "INSERT INTO user (nome, cognome, importomensile, datanascita, dateCreated) VALUES (?, ?, ?, ?, ?);")) {
            ps.setString(1, input.getNome());
            ps.setString(2, input.getCognome());
            ps.setInt(3, input.getImportoMensile());
            ps.setDate(4, java.sql.Date.valueOf(input.getDataDiNascita()));
            // quando si fa il setDate serve un tipo java.sql.Date
            ps.setDate(5, java.sql.Date.valueOf(input.getDataStipula()));
            ps.setDate(5, java.sql.Date.valueOf(input.getDataCessazione()));

            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }


    @Override
    public int update(Abbonato input) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (input == null || input.getId() == null || input.getId() < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement(
                "UPDATE user SET nome=?, cognome=?, login=?, password=?, dateCreated=? where id=?;")) {
            ps.setString(1, input.getNome());
            ps.setString(2, input.getCognome());
            ps.setInt(3, input.getImportoMensile());
            ps.setDate(4, java.sql.Date.valueOf(input.getDataDiNascita()));
            // quando si fa il setDate serve un tipo java.sql.Date
            ps.setDate(5, java.sql.Date.valueOf(input.getDataStipula()));
            ps.setDate(5, java.sql.Date.valueOf(input.getDataCessazione()));

        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;
    }



    @Override
    public int delete(Long idDaRimuovere) throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (idDaRimuovere == null || idDaRimuovere < 1)
            throw new Exception("Valore di input non ammesso.");

        int result = 0;
        try (PreparedStatement ps = connection.prepareStatement("DELETE FROM user WHERE ID=?")) {
            ps.setLong(1, idDaRimuovere);
            result = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            throw e;
        }
        return result;

    }


    @Override
    public Abbonato getMorePaying() throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        ResultSet rs = null;
        Abbonato result = null;

        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM abbonato WHERE importomensile = (SELECT MAX(importomensile) FROM abbonato)")){
            rs = ps.executeQuery();

            result = new Abbonato();

            if (rs.next()) {
                result.setId(rs.getLong("ID"));
                result.setNome(rs.getString("nome"));
                result.setCognome(rs.getString("cognome"));
                result.setImportoMensile(rs.getInt("importomensile"));
                result.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                result.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                result.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);
            }
        }
        return result;
    }



    public List<Abbonato> getAllAbbonatiInBetween(LocalDate dataInf, LocalDate dataSup)  throws Exception{

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if(dataInf == null){throw new Exception("data inferiore nulla, non può essere");}

        ResultSet rs = null;
        List<Abbonato> result = new ArrayList<>();

        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM abbonato WHERE datastipula > ? AND (datacessazione is null or datacessazione < ?) ")){

            ps.setDate(1, java.sql.Date.valueOf(dataInf));
            if(dataSup == null) {
                ps.setNull(2, java.sql.Types.DATE);
            }

            rs = ps.executeQuery();

            while(rs.next()) {
                Abbonato temp = new Abbonato();
                temp.setId(rs.getLong("ID"));
                temp.setNome(rs.getString("nome"));
                temp.setCognome(rs.getString("cognome"));
                temp.setImportoMensile(rs.getInt("importomensile"));
                temp.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                temp.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                temp.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);

                result.add(temp);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return result;
    }




    public List<Abbonato> getLast6Month() throws Exception{

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        ResultSet rs = null;
        List<Abbonato> result = new ArrayList<>();
        LocalDate seiMesiFa = LocalDate.now().minusMonths(6);

        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM abbonato WHERE datastipula >= ? ")){

            ps.setDate(1, java.sql.Date.valueOf(seiMesiFa));

            rs = ps.executeQuery();

            while(rs.next()) {
                Abbonato temp = new Abbonato();
                temp.setId(rs.getLong("ID"));
                temp.setNome(rs.getString("nome"));
                temp.setCognome(rs.getString("cognome"));
                temp.setImportoMensile(rs.getInt("importomensile"));
                temp.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                temp.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                temp.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);

                result.add(temp);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return result;
    }
    
    
    
    public List<Abbonato> getAllAbbonatiOverEtaDisdettoDopoSogliaConCognome(String cognome, int eta, int anno) throws Exception{

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        if (cognome == null || eta <= 0 || anno <1950 )
            throw new Exception("Dati inseriti non validi");

        ResultSet rs = null;
        List<Abbonato> result = new ArrayList<>();

        LocalDate dataNascita = LocalDate.now().minusYears(eta).withMonth(1).withDayOfMonth(1);
        LocalDate dataDisdetta = LocalDate.of(anno, 1,1);

        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM abbonato WHERE cognome = ? AND datanascita < ? AND datacessazione > ? ")){

            ps.setString(1, cognome);
            ps.setDate(2, java.sql.Date.valueOf(dataNascita));
            ps.setDate(3, java.sql.Date.valueOf(dataDisdetta));

            rs = ps.executeQuery();

            while(rs.next()) {
                Abbonato temp = new Abbonato();
                temp.setId(rs.getLong("ID"));
                temp.setNome(rs.getString("nome"));
                temp.setCognome(rs.getString("cognome"));
                temp.setImportoMensile(rs.getInt("importomensile"));
                temp.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                temp.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                temp.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);

                result.add(temp);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return result;
    }


    @Override
    public List<Abbonato> getAllSituazioniAnomale() throws Exception {

        if (isNotActive())
            throw new Exception("Connessione non attiva. Impossibile effettuare operazioni DAO.");

        ResultSet rs = null;
        List<Abbonato> result = new ArrayList<>();

        try(PreparedStatement ps = connection.prepareStatement("SELECT * FROM abbonato WHERE datacessazione < datastipula ")){

            rs = ps.executeQuery();

            while(rs.next()) {
                Abbonato temp = new Abbonato();
                temp.setId(rs.getLong("ID"));
                temp.setNome(rs.getString("nome"));
                temp.setCognome(rs.getString("cognome"));
                temp.setImportoMensile(rs.getInt("importomensile"));
                temp.setDataDiNascita(rs.getDate("datanascita").toLocalDate());
                temp.setDataStipula(rs.getDate("datastipula") != null ? rs.getDate("datastipula").toLocalDate() : null);
                temp.setDataCessazione(rs.getDate("datacessazione") != null ? rs.getDate("datacessazione").toLocalDate() : null);

                result.add(temp);
            }

        }catch (Exception e){
            e.printStackTrace();
        }
        return result;

    }
}
