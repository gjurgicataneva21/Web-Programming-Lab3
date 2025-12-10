package mk.ukim.finki.wp.lab.web.servlet.controller;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.model.exceptions.ChefNotFoundException;
import mk.ukim.finki.wp.lab.model.exceptions.DishNotFoundException;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;
    private final ChefService chefService;

    public DishController(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }

    @GetMapping
    public String getDishesPage(@RequestParam(required = false) String error,
                                Model model,
                                @RequestParam(required = false) Long chefId) {

        List<Dish> dishes = dishService.listDishes();

        if(chefId != null)
            dishes = dishService.findAllByChefId(chefId);

        model.addAttribute("dishes", dishes);
        model.addAttribute("error", error);

        List<Chef> chefs = chefService.listChefs();
        model.addAttribute("chefs", chefs);
        model.addAttribute("chefId", chefId);

        return "listDishes";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteDish(@PathVariable Long id) {
        dishService.delete(id);
        return "redirect:/dishes";
    }

    @GetMapping("/dish-form")
    public String getAddDishPage(Model model) {
        List<Chef> chefs =  chefService.listChefs();
        model.addAttribute("chefs", chefs);
        return "dish-form";
    }

    @GetMapping("/dish-form/{id}")
    public String getEditDishForm(@PathVariable Long id, Model model) {

        try {

            Dish dish = dishService.findById(id);
            model.addAttribute("dish", dish);

            List<Chef> chefs =  chefService.listChefs();
            model.addAttribute("chefs", chefs);

            return "dish-form";

        } catch (DishNotFoundException e) {
            return "redirect:/dishes?error=DishNotFound";
        }
    }

    @PostMapping("/add")
    public String saveDish(@RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime, @RequestParam(required = false) Long chefId) {

        dishService.create(dishId, name, cuisine, preparationTime, chefId);
        return "redirect:/dishes";

    }

    @PostMapping("/edit/{id}")
    public String editDish(@PathVariable Long id, @RequestParam String dishId, @RequestParam String name, @RequestParam String cuisine, @RequestParam int preparationTime, @RequestParam(required = false) Long chefId) {

        dishService.update(id, dishId, name, cuisine, preparationTime, chefId);
        return "redirect:/dishes";
    }

    @PostMapping("/dish")
    public String addDishToChefSelectChef(@RequestParam String chefId, Model model) {

        try {
            Chef chef = chefService.findById(Long.parseLong(chefId));
            model.addAttribute("chef", chef);

            List<Dish> dishes = dishService.listDishes();
            model.addAttribute("dishes", dishes);
            return "/dishesList";

        } catch (ChefNotFoundException e) {
            return "redirect:/dishes?error=ChefNotFound";
        }
    }

    @PostMapping("/addDishToChef")
    public String addDishToChef(@RequestParam Long dishId, @RequestParam Long chefId, Model model) {

        try {
            dishService.addDishToChef(dishId, chefId);

            return "redirect:/chefDetails?chefId=" + chefId;

        } catch (IllegalArgumentException | ChefNotFoundException e) {
            return "redirect:/dishes?error=AddDishToChefUnsuccessful";
        }
    }

    @PostMapping("/deleteDishFromChef")
    public String deleteDishFromChef(@RequestParam Long dishId, @RequestParam Long chefId, Model model) {
        try {
            dishService.deleteDishFromChef(dishId, chefId);

            return "redirect:/chefDetails?chefId=" + chefId;

        } catch (IllegalArgumentException | ChefNotFoundException e) {
            return "redirect:/dishes?error=DeleteDishFromChefUnsuccessful";
        }
    }
}