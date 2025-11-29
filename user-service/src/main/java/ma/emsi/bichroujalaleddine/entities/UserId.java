package ma.emsi.bichroujalaleddine.entities;

import lombok.Data;

import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Data
@Embeddable
public class UserId implements Serializable {

    private String categoryCode;
    private Long id;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserId userId = (UserId) o;
        return Objects.equals(categoryCode, userId.categoryCode) && Objects.equals(id, userId.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(categoryCode, id);
    }
}
