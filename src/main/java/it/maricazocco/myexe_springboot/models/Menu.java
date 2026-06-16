package it.maricazocco.myexe_springboot.models;

import java.util.ArrayList;

import org.springframework.stereotype.Component;

@Component
public class Menu {
	

	private ArrayList<Consumazione> consumazioni = new ArrayList<>();

   
    public Menu(ArrayList<Consumazione> consumazioni) {
        this.consumazioni = consumazioni;
    }


    public void stampaMenu() {
    	
        System.out.println("===== MENU =====");

        for (Consumazione c : consumazioni)
            System.out.println(c.toString());
 
    }

	
}
