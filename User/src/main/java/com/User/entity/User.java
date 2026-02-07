package com.User.entity;
import com.User.Enum.Roles;
import com.User.Enum.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name="users", uniqueConstraints= {@UniqueConstraint(columnNames = "email")})
@Getter
@Setter
@Builder
@AllArgsConstructor
@RequiredArgsConstructor
public class User {
        @Id
        @GeneratedValue(strategy = GenerationType.SEQUENCE)
        @Column(nullable = false)
        private Long id;

        @Column(nullable = false, name="email",unique = true)
        private String userEmail;

        @Column(nullable = false)
        private String password;

        @ElementCollection(fetch=FetchType.EAGER)
        @Enumerated(EnumType.STRING)
        private List<Roles> Role;

        @ElementCollection(fetch=FetchType.EAGER)
        @Enumerated(EnumType.STRING)
        private Status status;

        @Column(nullable = false, unique = true, length = 15)
        private String phone;

        @Column
        @CreationTimestamp
        private LocalDateTime createdAt;

        @Column(updatable = false)
        @UpdateTimestamp
        private LocalDateTime updatedAt;

        @PrePersist
        protected void onCreate() {
                createdAt = LocalDateTime.now();
                updatedAt = LocalDateTime.now();
                status = status.ACTIVE;
                Role = Collections.singletonList(Roles.CUSTOMER);
        }

        @PreUpdate
        protected void onUpdate() {
                updatedAt = LocalDateTime.now();
        }
}
