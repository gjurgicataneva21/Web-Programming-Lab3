//package mk.ukim.finki.wp.lab.repository.impl;
//
//import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
//import mk.ukim.finki.wp.lab.model.Dish;
//import mk.ukim.finki.wp.lab.repository.DishRepository;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//import java.util.Optional;
//
//@Repository
//public class InMemoryDishRepository implements DishRepository {
//
//    @Override
//    public List<Dish> findAll() {
//        return DataHolder.dishes;
//    }
//
//    @Override
//    public Dish findByDishId(String dishId) {
//        return DataHolder.dishes.stream()
//                .filter(dish -> dish.getDishId().equals(dishId))
//                .findFirst()
//                .orElse(null);
//    }
//
//    @Override
//    public void deleteByDishId(String dishId) {
//        DataHolder.dishes.removeIf(c -> c.getDishId().equals(dishId));
//
//
//    }
//
//    @Override
//    public Dish save(Dish dish) {
//        DataHolder.dishes.removeIf(dish1 -> dish1.getDdishId().equals(dish.getDdishId()));
//        DataHolder.dishes.add(dish);
//        return dish;
//    }
//
//    @Override
//    public Optional<Dish> findById(Long id) {
//        return DataHolder.dishes.stream()
//                .filter(dish -> dish.getDdishId().equals(id))
//                .findFirst();
//    }
//
//    @Override
//    public void deleteById(Long id) {
//        DataHolder.dishes.removeIf(c -> c.getDdishId().equals(id));
//
//    }
//
//
//}
