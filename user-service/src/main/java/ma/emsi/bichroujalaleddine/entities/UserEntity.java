package ma.emsi.bichroujalaleddine.entities;

import lombok.Data;

import javax.persistence.*;

@Entity
@Table(name = "T_USERS")
@IdClass(UserId.class)
@Inheritance(strategy = InheritanceType.JOINED)
@Data
public class UserEntity {

    @Id
    private String categoryCode;
    @Id
    private Long id;

    @Column(name = "C_NAME")
    private String name;

    /*@Column(name = "C_EMAIL")5
    private String email;*/
}
