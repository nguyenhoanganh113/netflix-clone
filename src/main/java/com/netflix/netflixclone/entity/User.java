package com.netflix.netflixclone.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@Getter
@Setter
@ToString
public class User extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    @JsonIgnore
    @ToString.Exclude
    private String password;

    @Column(nullable = false)
    private String fullName;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private Set<UserRole> userRoles = new HashSet<>();

    @Column(nullable = false)
    private boolean active = true;

    @Column(nullable = false)
    private boolean emailVerified = false;

    @Column(unique = true)
    @JsonIgnore
    @ToString.Exclude
    private String verificationToken;

    @Column
    @JsonIgnore
    @ToString.Exclude
    private Instant verificationTokenExpiry;

    @Column
    @JsonIgnore
    @ToString.Exclude
    private String resetPasswordToken;

    @Column
    @JsonIgnore
    @ToString.Exclude
    private Instant resetPasswordTokenExpiry;

    @JsonIgnore
    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private Set<UserWatchlistItem> watchlist = new HashSet<>();

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof User user)) return false;
        return id != null && id.equals(user.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    public void addToWatchlist(Movie movie) {
        boolean alreadyExists = watchlist.stream()
                .anyMatch(item -> item.getMovie().equals(movie));
        if (alreadyExists) {
            return;
        }

        UserWatchlistItem item = new UserWatchlistItem(this, movie);
        watchlist.add(item);
    }

    public void removeFromWatchlist(Movie movie) {
        watchlist.removeIf(item -> item.getMovie().equals(movie));
    }

    public void addRole(Role role) {
        boolean alreadyExists = userRoles.stream()
                .anyMatch(userRole -> userRole.getRole().equals(role));
        if (alreadyExists) {
            return;
        }

        userRoles.add(new UserRole(this, role));
    }

    public void removeRole(Role role) {
        userRoles.removeIf(userRole -> userRole.getRole().equals(role));
    }
}
