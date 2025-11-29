package ma.emsi.bichroujalaleddine.mappers;

import ma.emsi.bichroujalaleddine.dtos.UserDto;
import ma.emsi.bichroujalaleddine.entities.UserEntity;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserEntity toEntity(UserDto userDto);
    UserDto toDto(UserEntity userEntity);
}
