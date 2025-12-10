package mk.ukim.finki.wp.lab.bootstrap;

import jakarta.annotation.PostConstruct;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

public class DataHolder {
    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public DataHolder(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    public void init() {
        if (chefRepository.findAll().isEmpty()) {
            List<Chef> chefs = new ArrayList<>();
            chefs.add(new Chef("Marko", "Markovski", "Chef for 2 years"));
            chefs.add(new Chef("Lidija", "Lilova", "Private chef on a yacht"));
            chefs.add(new Chef("Mona", "Malinova", "Professional chef for 3 years"));
            chefs.add(new Chef("Bobi", "Bobovski", "Chef still in school"));
            chefs.add(new Chef("Maja", "Mirkova", "Resturant owner in Italy"));
            chefRepository.saveAll(chefs);
        }


    }
}