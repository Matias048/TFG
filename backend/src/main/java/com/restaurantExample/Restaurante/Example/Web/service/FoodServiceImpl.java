package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.FoodDto;
import com.restaurantExample.Restaurante.Example.Web.mapper.FoodMapper;
import com.restaurantExample.Restaurante.Example.Web.model.Category;
import com.restaurantExample.Restaurante.Example.Web.model.Food;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.repository.FoodRepository;
import com.restaurantExample.Restaurante.Example.Web.request.CreateFoodRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.File;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class FoodServiceImpl implements FoodService {

    @Autowired
    private FoodRepository foodRepository;

    @Autowired
    private FoodMapper foodMapper;

    @Override
    public Food createFood(CreateFoodRequest req, Category category, Restaurant restaurant) throws Exception {

        Food food = new Food();
        food.setFoodCategory(category);
        food.setRestaurant(restaurant);
        food.setDescription(req.getDescription());
        String imagenComida = handleBase64FileUpload(req.getImage());
        food.setImage(imagenComida);
        food.setName(req.getName());
        food.setPrice(req.getPrice());
        food.setIngredients(req.getIngredients());
        food.setAllergens(req.getAllergens());
        food.setAvailable(true);
        food.setRating(req.getRating() != null ? req.getRating() : BigDecimal.valueOf(0.0)); // usar rating si viene, o 0.0

        Food savedFood = foodRepository.save(food);
        restaurant.getFoods().add(savedFood);

        return savedFood;
    }

    @Override
    public void deleteFood(Long foodId) throws Exception {
        Food food = findFoodById(foodId);
        food.setRestaurant(null);
        foodRepository.delete(food);
    }

    @Override
    public List<FoodDto> getRestaurantFoods(Long restaurantId, String foodCategory) {
        List<Food> foods = foodRepository.findByRestaurantId(restaurantId);

        if (foodCategory != null && !foodCategory.trim().isEmpty()) {
            foods = filterByCategory(foods, foodCategory);
        }

        List<FoodDto> foodDto = foodMapper.toDto(foods);
        return foodDto;
    }

    private List<Food> filterByCategory(List<Food> foods, String foodCategory) {
        return foods.stream()
                .filter(f -> f.getFoodCategory() != null && f.getFoodCategory().getName().equals(foodCategory))
                .collect(Collectors.toList());
    }

    @Override
    public List<Food> searchFood(String name) {
        return foodRepository.searchFood(name);
    }

    @Override
    public Food findFoodById(Long id) throws Exception {
        Optional<Food> food = foodRepository.findById(id);
        if (food.isEmpty()) {
            throw new Exception("Food not found");
        }
        return food.get();
    }

    @Override
    public Food updateAvailibility(Long foodId) throws Exception {
        Food food = findFoodById(foodId);
        food.setAvailable(!food.isAvailable());
        return foodRepository.save(food);
    }

    private String handleBase64FileUpload(String base64Image) throws Exception {
        try {
            if (base64Image == null || base64Image.isEmpty()) {
                throw new Exception("Base64 image string is null or empty");
            }

            // 👉 Quitar encabezado si existe (ej: "data:image/png;base64,")
            if (base64Image.contains(",")) {
                base64Image = base64Image.split(",")[1];
            }

            byte[] decodedBytes = Base64.getDecoder().decode(base64Image);

            long fileSize = decodedBytes.length;
            long maxFileSize = 5 * 1024 * 1024; // 5MB

            if (fileSize > maxFileSize) {
                throw new Exception("File size must be less or equal to 5MB");
            }

            String fileName = UUID.randomUUID().toString() + ".png";
            Path folderPath = Paths.get("uploads/");
            Files.createDirectories(folderPath);

            Path filePath = folderPath.resolve(fileName);
            Files.write(filePath, decodedBytes);

            return fileName; // o solo return fileName si querés guardar solo el nombre

        } catch (Exception e) {
            throw new Exception("Error handling the file upload: " + e.getMessage());
        }
    }


}
