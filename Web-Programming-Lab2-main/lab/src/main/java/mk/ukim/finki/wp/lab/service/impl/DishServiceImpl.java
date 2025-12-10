package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.exceptions.DishNotFoundException;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DishServiceImpl implements DishService {

    private final DishRepository dishRepository;
    private final ChefService chefService;

    public DishServiceImpl(DishRepository dishRepository, ChefService chefService) {

        this.dishRepository = dishRepository;
        this.chefService = chefService;
    }

    @Override
    public List<Dish> listDishes() {
        return dishRepository.findAll();
    }

    @Override
    public Dish findByDishId(String dishId) {
        return dishRepository.findByDishId(dishId);
    }

    @Override
    public Dish findById(Long id) {
        return dishRepository.findById(id).orElseThrow(() -> new DishNotFoundException(id));
    }

    @Override
    public Dish create(String dishId, String name, String cuisine, int preparationTime, Long chefId) {

        if (dishId == null || dishId.isEmpty()
                || name == null || name.isEmpty()
                || cuisine == null || cuisine.isEmpty()
                || preparationTime < 0) {
            throw new IllegalArgumentException();
        }

        Chef chef = null;
        if (chefId != null)
            chef = chefService.findById(chefId);

        return dishRepository.save(new Dish(dishId, name, cuisine, preparationTime, chef));
    }

    @Override
    public Dish update(Long id, String dishId, String name, String cuisine, int preparationTime, Long chefId) {

        if (id == null || id < 0
                || dishId == null || dishId.isEmpty()
                || name == null || name.isEmpty()
                || cuisine == null || cuisine.isEmpty()
                || preparationTime < 0) {
            throw new IllegalArgumentException();
        }

        Dish dish = dishRepository.findById(id).orElseThrow(() -> new DishNotFoundException(id));

        dish.setDishId(dishId);
        dish.setName(name);
        dish.setCusine(cuisine);
        dish.setPreparationTime(preparationTime);

        Chef chef = null;
        if (chefId != null)
            chef = chefService.findById(chefId);
        dish.setChef(chef);

        return dishRepository.save(dish);
    }

    @Override
    public void delete(Long id) {
        dishRepository.deleteById(id);
    }

    @Override
    public void addDishToChef(Long dishId, Long chefId) {
        Dish dish = dishRepository.findById(dishId).orElseThrow(() -> new DishNotFoundException(dishId));
        Chef chef = null;
        if (chefId != null)
            chef = chefService.findById(chefId);

        dish.setChef(chef);
        dishRepository.save(dish);
    }

    @Override
    public void deleteDishFromChef(Long dishId, Long chefId) {
        Dish dish = dishRepository.findById(dishId).orElseThrow(() -> new DishNotFoundException(dishId));
        dish.setChef(null);
        dishRepository.save(dish);
    }

    @Override
    public List<Dish> findAllByChefId(Long chefId) {
        return dishRepository.findAllByChef_Id(chefId);
    }
}