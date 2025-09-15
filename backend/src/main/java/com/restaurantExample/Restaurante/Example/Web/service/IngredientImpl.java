package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.model.IngredientCategory;
import com.restaurantExample.Restaurante.Example.Web.model.IngredientsItem;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.repository.IngredientCategoryRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.IngredientItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IngredientImpl implements IngredientsService{

    @Autowired
    private IngredientCategoryRepository ingredientCategoryRepository;

    @Autowired
    private IngredientItemRepository ingredientItemRepository;

    @Autowired
    private RestaurantService restaurantService;

    @Override
    public IngredientCategory createIngredientCategory(String name, Long restaurantId) throws Exception {
        Restaurant restaurant = restaurantService.findRestaurantById(restaurantId);
        IngredientCategory ingredientCategory = new IngredientCategory();
        ingredientCategory.setRestaurant(restaurant);
        ingredientCategory.setName(name);

        return ingredientCategoryRepository.save(ingredientCategory);
    }

    @Override
    public IngredientCategory findIngredientCategoryById(Long id) throws Exception {
        Optional<IngredientCategory> ingredientCategory = ingredientCategoryRepository.findById(id);

        if(ingredientCategory.isEmpty()){
            throw new Exception("Ingredient Category not found");
        }
        return ingredientCategory.get();
    }

    @Override
    public List<IngredientCategory> findIngredientCategoryByRestaurantId(Long id) throws Exception {
        restaurantService.findRestaurantById(id);
        return ingredientCategoryRepository.findByRestaurantId(id);
    }

    @Override
    public IngredientsItem createIngredientItem(Long restaurantId, String ingredientName, Long categoryId) throws Exception {
        Restaurant restaurant=restaurantService. findRestaurantById(restaurantId);
        IngredientCategory category = findIngredientCategoryById(categoryId);

        IngredientsItem item = new IngredientsItem();
        item.setName(ingredientName);
        item.setRestaurant(restaurant);
        item.setCategory(category);

        IngredientsItem ingredient=ingredientItemRepository.save(item);
        category.getIngredients().add(ingredient);

        return ingredient;
    }

    @Override
    public List<IngredientsItem> findRestaurantsIngredients(Long restaurantId) {
        return ingredientItemRepository.findByRestaurantId(restaurantId);
    }

    @Override
    public IngredientsItem updateStock(Long id) throws Exception {
        // Busca el ingrediente en la base de datos por su ID
        Optional<IngredientsItem> optionalIngredientsItem = ingredientItemRepository.findById(id);

        // Si el ingrediente no existe, lanza una excepción
        if(optionalIngredientsItem.isEmpty()){
            throw new Exception("ingredient not found");
        }
        // Obtiene el ingrediente desde el Optional
        IngredientsItem ingredientsItem = optionalIngredientsItem.get();
        // Cambia el estado de stock (de true a false o viceversa)
        ingredientsItem.setInStock(!ingredientsItem.isInStock());

        //Guarda y devuelve el ingrediente actualizado
        return ingredientItemRepository.save(ingredientsItem);
    }


}
