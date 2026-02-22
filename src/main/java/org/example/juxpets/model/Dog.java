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
@DiscriminatorValue("Dog")
public class Dog extends Animal {

    private String race;
    private DogColor color;

    @Column(name = "child_type", insertable = false, updatable = false)
    protected String childType;


    @Override
    public String toString() {
        return super.toString() + "Dog{" +
                "race='" + race + '\'' +
                ", color=" + color +
                '}';
    }
}