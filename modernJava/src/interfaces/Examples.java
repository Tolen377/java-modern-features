package interfaces;
import java.util.List;
import java.util.Optional;

sealed interface Repository<T, I>  permits InMemoryUserRepository{
    public Optional<T> findById(I id);

    public default T findByIdOrThrow(I id) {
        return findById(id).orElseThrow(() ->
                new EntityNotFoundException("La entidad %s no existe".formatted(id)));
    }
}

record User(String username, String password, String role) {}

class EntityNotFoundException extends RuntimeException {
    public EntityNotFoundException(String message) {
        super(message);
    }
}

/*Si una interfaz representa un concepto aplicable a muchos tipos, debe ser genérica.*/
final class InMemoryUserRepository  implements Repository<User, String> {

    private final List<User> users = List.of(
            new User("tolenJar", "tolen123", ""),
            new User("aitolentinom", "aitolen123", "")
    );

    @Override
    public Optional<User> findById(String username) {
        return users.stream()
            .filter(user -> user.username().equals(username))
            .findFirst();
    }
}



public class Examples {
    private static final InMemoryUserRepository userRepository =
            new InMemoryUserRepository();

    public static void main(String[] args) {

        var user = userRepository.findByIdOrThrow("tolenJar");

        System.out.println(user);
    }
}