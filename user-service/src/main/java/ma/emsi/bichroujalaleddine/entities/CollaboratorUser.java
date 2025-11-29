package ma.emsi.bichroujalaleddine.entities;

import lombok.Data;

import javax.persistence.Entity;

@Entity
@Data
public class CollaboratorUser extends UserEntity {

    String numPro;
    String experience;
}
