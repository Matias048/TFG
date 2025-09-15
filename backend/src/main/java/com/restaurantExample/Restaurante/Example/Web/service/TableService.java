package com.restaurantExample.Restaurante.Example.Web.service;

import com.restaurantExample.Restaurante.Example.Web.model.Tables;
import com.restaurantExample.Restaurante.Example.Web.repository.TableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class TableService {

    @Autowired
    private TableRepository tableRepository;

    @Async
    public void scheduleTableDeactivation(Long tableId, long delayInSeconds) {
        System.out.println("⌛ Iniciando temporizador para mesa ID: " + tableId);
        try {
            Thread.sleep(delayInSeconds * 1000); // Espera 10 segundos
            Optional<Tables> optionalTable = tableRepository.findById(tableId);
            if (optionalTable.isPresent()) {
                Tables table = optionalTable.get();
                table.setActive(false);
                table.setUser(null);
                tableRepository.save(table);
                System.out.println("Mesa " + table.getTableNumber() + " desactivada automáticamente.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

