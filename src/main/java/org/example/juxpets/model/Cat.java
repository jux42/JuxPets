package org.example.juxpets.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

import lombok.*;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Data
@SuperBuilder
@Entity
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("Cat")
public class Cat extends Animal{


    private String race = "European";
    private CatColor color;

    @Column(name = "child_type", insertable = false, updatable = false)
    protected String childType;

    @Override
    public String toString() {
        return super.toString()+ "Cat{"+
                "race='" + race + '\'' +
                ", color=" + color +
                '}';
    }
}