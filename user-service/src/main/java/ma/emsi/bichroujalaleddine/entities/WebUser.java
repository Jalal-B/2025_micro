package ma.emsi.bichroujalaleddine.entities;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class WebUser extends UserEntity {
    private String cin;
}
