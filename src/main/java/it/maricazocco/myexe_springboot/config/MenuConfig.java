package it.maricazocco.myexe_springboot.config;

import java.util.ArrayList;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import it.maricazocco.myexe_springboot.models.Birra;
import it.maricazocco.myexe_springboot.models.CheeseBurger;
import it.maricazocco.myexe_springboot.models.ChickenBurger;
import it.maricazocco.myexe_springboot.models.HamburgerSemplice;
import it.maricazocco.myexe_springboot.models.Menu;
import it.maricazocco.myexe_springboot.models.Consumazione;

@Configuration
public class MenuConfig {
	
	@Bean
	public Menu menu() {
		ArrayList<Consumazione> consumazioni = new ArrayList<>();
		consumazioni.add(hamburgerSemplice());
		consumazioni.add(cheeseBurger());
		consumazioni.add(chickenBurger());
		consumazioni.add(birra());
		return new Menu(consumazioni);
	}

    @Bean
    public HamburgerSemplice hamburgerSemplice() {
        return new HamburgerSemplice();
    }

    @Bean
    public CheeseBurger cheeseBurger() {
        return new CheeseBurger();
    }

    @Bean
    public ChickenBurger chickenBurger() {
        return new ChickenBurger();
    }

    @Bean
    public Birra birra() {
    	return new Birra();
    }
}
