package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.dto.RestaurantDto;
import com.restaurantExample.Restaurante.Example.Web.model.Address;
import com.restaurantExample.Restaurante.Example.Web.model.Restaurant;
import com.restaurantExample.Restaurante.Example.Web.model.User;
import com.restaurantExample.Restaurante.Example.Web.repository.AddressRespository;
import com.restaurantExample.Restaurante.Example.Web.repository.RestaurantRepository;
import com.restaurantExample.Restaurante.Example.Web.repository.UserRepository;
import com.restaurantExample.Restaurante.Example.Web.request.CreateRestaurantRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;


@Service
public class RestaurantImp implements RestaurantService{

    @Autowired
    private RestaurantRepository restaurantRepository;

    @Autowired
    private AddressRespository addressRespository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Restaurant createRestaurant(CreateRestaurantRequest req, User user) {
        Address address = addressRespository.save(req.getAddress());

        Restaurant restaurant = new Restaurant();
        restaurant.setAddress(address);
        restaurant.setContactInformation(req.getContactInformation());
        restaurant.setCuisineType(req.getCuisineType());
        restaurant.setDescription(req.getDescription());
        restaurant.setImages(req.getImages());
        restaurant.setName(req.getName());
        restaurant.setOpeningHours(req.getOpeningHours());
        restaurant.setRegistrationDate(LocalDateTime.now());
        restaurant.setOwner(user);

        //aqui se guarda en la base de datos y se asigna el autoincrement, es decir que si hay algun fallo, ya da error.
        return restaurantRepository.save(restaurant);
    }

    @Override
    public Restaurant updateRestaurant(Long restauranId, CreateRestaurantRequest updatedRestaurant) throws Exception {
        // Busca el restaurante en la base de datos por su ID
        Restaurant restaurant = findRestaurantById(restauranId);

        // Actualiza solo los campos que fueron enviados en la petición
        if (updatedRestaurant.getCuisineType() != null) {
            restaurant.setCuisineType(updatedRestaurant.getCuisineType());
        }

        if (updatedRestaurant.getDescription() != null) {
            restaurant.setDescription(updatedRestaurant.getDescription());
        }

        if (updatedRestaurant.getName() != null) {
            restaurant.setName(updatedRestaurant.getName());
        }

        return restaurantRepository.save(restaurant);
    }

    @Override
    @Transactional
    public void deleteRestaurant(Long restauranId) throws Exception {
        Restaurant restaurant = findRestaurantById(restauranId);
        restaurantRepository.delete(restaurant);

    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Override
    public List<Restaurant> searchRestaurantByName(String name) {
        return restaurantRepository.findBySearchQuery(name);
    }

    @Override
    public Restaurant findRestaurantById(Long id) throws Exception {
        //Optional significa que el restaurante puede existir o no.
        Optional<Restaurant> opt = restaurantRepository.findById(id);

        if(opt.isEmpty()){
            throw new Exception("Restaurant with id " + id + " not found");
        }
        return opt.get();
    }

    @Override
    public Restaurant getRestaurantByUserId(Long userId) throws Exception {
        Restaurant restaurant = restaurantRepository.findByOwnerId(userId);

        if(restaurant == null){
            throw new Exception("Restaurant with Owner Id: " + userId + " not found");
        }
        return restaurant;
    }


    @Override
    public RestaurantDto addToFavourites(Long restauranId, User user) throws Exception {
        //Se obtiene el restaurante de la base de datos
        Restaurant restaurant = findRestaurantById(restauranId);

        //Se crea un objeto RestaurantDto y se copian los datos del restaurante
        RestaurantDto dto = new RestaurantDto();
        dto.setDescription(restaurant.getDescription());
        dto.setImages(restaurant.getImages());
        dto.setTitle(restaurant.getName());
        dto.setId(restaurant.getId());

        boolean isFavorited = false;
        List<RestaurantDto> favorites = user.getFavorites();
        for (RestaurantDto favorite : favorites) {
            if (favorite.getId().equals(restauranId)) {
                isFavorited = true;
                break;
            }
        }

        if (isFavorited) {
            favorites.removeIf(favorite -> favorite.getId().equals(restauranId));
        } else {
            favorites.add(dto);
        }

        //Guarda los cambios en la base de datos, actualizando la lista de favoritos del usuario.
        userRepository.save(user);
        return dto;
    }

    @Override
    public Restaurant updateRestaurantStatus(Long idRestaurant) throws Exception {
        Restaurant restaurant = findRestaurantById(idRestaurant);
        //Cambiamos el valor de open al contrario de su valor actual siempre que se llame al metodo.
        restaurant.setOpen(!restaurant.isOpen());
        return restaurantRepository.save(restaurant);
    }
}
