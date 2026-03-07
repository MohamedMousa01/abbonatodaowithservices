package it.prova.test;

import it.prova.models.Abbonato;
import it.prova.service.MyServiceFactory;
import it.prova.service.abbonato.AbbonatoService;
import it.prova.service.abbonato.AbbonatoServiceImpl;

import java.time.LocalDate;
import java.util.List;

public class test {

    public static void main(String[] args) {

        AbbonatoService abbonatoService = MyServiceFactory.getAbbonatoServive();

        try{

            System.out.println("In tabella ci sono " + abbonatoService.listAll().size() + " elementi.");

//          testTrovaMorePayingAbbonato(abbonatoService);
//          System.out.println("------------Fine testTrovaMorePayingAbbonato------------");
//
//          testTrovaAbbonatiTra(abbonatoService);
//          System.out.println("------------Fine testTrovaAbbonatiTra---------------");

//            testTrovaAbbonatiUltimi6Mesi(abbonatoService);
//            System.out.println("-----------Fine testTrovaAbbonatiUltimi6Mesi-------------");

//            testTrovaConCognomeOverEtaDisdettoDopoAnno(abbonatoService);
//            System.out.println("----------------Fine testTrovaConCognomeOverEtaDisdettoDopoAnno ----------------");

            testTrovaSituazioniAnomale(abbonatoService);
            System.out.println("---------------Fine testTestTrovaSituazioniAnomale");


        }catch (Exception e){
            e.printStackTrace();
        }


    }


    public static void testTrovaMorePayingAbbonato( AbbonatoService abbonatoService) throws Exception{

        System.out.println("------------inzio testTrovaMorePayingAbbonato------------");

        Abbonato abbonatotrovato= abbonatoService.trovaMorePayingAbbonato();

        System.out.println("L'utente che paga di più è : " + abbonatotrovato);
    }


    public static void testTrovaAbbonatiTra( AbbonatoService abbonatoService) throws Exception{

        System.out.println("--------------inzio testTrovaAbbonatiTra-----------");

        List<Abbonato> abbonatiTrovati = abbonatoService.trovaAbbonatiTra(LocalDate.of(2022,1,1), null);

        System.out.println("Tutti gli abbonati trovati sono: " + abbonatiTrovati );
    }



    public static void testTrovaAbbonatiUltimi6Mesi( AbbonatoService abbonatoService) throws Exception{

        System.out.println("-----------Inizio testTrovaAbbonatiultimi6mesi");

        List<Abbonato> abbonatiTrovati = abbonatoService.trovaAbbonatiUltimi6Mesi();

        System.out.println("Tutti gli abbonati iscritti negli ultimi 6 mesi sono : " + abbonatiTrovati);

    }



    public static void testTrovaConCognomeOverEtaDisdettoDopoAnno(AbbonatoService abbonatoService) throws Exception{

        System.out.println(" -------------Inizio testTrovaConCognomeOverEtaDisdettoDopoAnno(String cognome , int eta, int soglia)");

        List<Abbonato> abbonatiTrovati = abbonatoService.trovaConCognomeOverEtaDisdettoDopoAnno("Verdi", 40, 2023);

        System.out.println("Tuttu gli abbonati trovati sono : " + abbonatiTrovati);
    }




    public static void testTrovaSituazioniAnomale(AbbonatoService abbonatoService) throws Exception{

        System.out.println("-------------------- Inizio testTrovaSituazioniAnomale");

        List<Abbonato> abbonatiAnomali = abbonatoService.trovaSituazioniAnomale();

        System.out.println("Tutti gli abbonati con situazioni anomale sono : " + abbonatiAnomali);
    }

}
