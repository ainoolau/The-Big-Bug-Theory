package API.User.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate; // Novo import para data de nascimento
import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

@Table(name = "usuarios")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Builder
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", nullable = false, updatable = false)
    private UUID uuid;

    @Column(name = "nome", nullable = false)
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "senha", nullable = false)
    private String password;

    @Column(name = "data_nascimento", nullable = false)
    private LocalDate dateOfBirth;

    @CreatedDate
    @Column(name = "data_e_hora_cadastro", nullable = false, updatable = false)
    private LocalDateTime registrationDateTime;

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) return true;
        if (!(otherObject instanceof User otherUser)) return false;
        return Objects.equals(uuid, otherUser.uuid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(uuid);
    }
}