package com.restaurantExample.Restaurante.Example.Web.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "restaurant_tables")
public class Tables {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "tablesSequenceGenerator")
    @SequenceGenerator( name= "tablesSequenceGenerator", allocationSize = 1)
    private Long id;

    @OneToMany(mappedBy = "table")
    private List<Order> orders;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    private int tableNumber;

    private boolean active;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<Order> getOrders() {
        return orders;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}
