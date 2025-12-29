package ma.emsi.bichroujalaleddine.services;

import ma.emsi.bichroujalaleddine.dtos.UserDto;
import ma.emsi.bichroujalaleddine.mappers.UserMapper;
import ma.emsi.bichroujalaleddine.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements IUserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository,
                           UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Override
    public UserDto addUser(UserDto userDto) {
        return userMapper.toDto(userRepository.save(userMapper.toEntity(userDto)));
    }

    @Override
    public UserDto updateUser(UserDto userDto) {
        return userMapper.toDto(userRepository.save(userMapper.toEntity(userDto)));
    }

    @Override
    public void deleteUser(Long id) {
        userRepository.deleteById(id);  // ✅ Garde comme avant
    }

    @Override
    public List<UserDto> selectUsers() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto getUserById(Long id) {
        // ✅ NOUVELLE MÉTHODE pour OpenFeign (utilise findByOnlyId)
        return userMapper.toDto(
                userRepository.findByOnlyId(id)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + id))
        );
    }
}
