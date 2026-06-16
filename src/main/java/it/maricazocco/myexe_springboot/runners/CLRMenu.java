package it.maricazocco.myexe_springboot.runners;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import it.maricazocco.myexe_springboot.models.Menu;

@Component
public class CLRMenu implements CommandLineRunner{

		@Autowired	
		private Menu menuAutowired;
	
		@Override
		public void run(String... args) throws Exception {
    
        // Stampa menu
        menuAutowired.stampaMenu();
			
		}

	}
