package articles.management.articlesmanagement.repository;

import articles.management.articlesmanagement.model.Role;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(Role.RoleName roleUser);
}
