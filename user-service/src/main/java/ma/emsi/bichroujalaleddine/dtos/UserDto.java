package ma.emsi.bichroujalaleddine.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDto {
    private String categoryCode;
    private Long id;
    private String name;
}
