package com.restaurantExample.Restaurante.Example.Web.dto;

import com.stripe.model.Customer;

import java.io.Serializable;
import java.util.Date;
import java.util.Objects;

public class ContactFormSimpleDto implements Serializable {
   private Long id;
   private CustomerSimpleDto user;
   private String comentario;
   private Date createdAt;

   public ContactFormSimpleDto() {}
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public CustomerSimpleDto getUser() {
        return user;
    }

    public void setUser(CustomerSimpleDto user) {
        this.user = user;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, user, comentario, createdAt);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        ContactFormSimpleDto o = (ContactFormSimpleDto) obj;
        return Objects.equals(id, o.id) &&
                Objects.equals(user, o.user) &&
                Objects.equals(comentario, o.comentario) &&
                Objects.equals(createdAt, o.createdAt);
    }
}
