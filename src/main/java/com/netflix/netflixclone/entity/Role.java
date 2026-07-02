package com.netflix.netflixclone.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "roles")
@Getter
@Setter
@NoArgsConstructor
public class Role extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @JsonIgnore
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private Set<UserRole> userRoles = new HashSet<>();

    @JsonIgnore
    @OneToMany(mappedBy = "role", cascade = CascadeType.ALL, orphanRemoval = true)
    @ToString.Exclude
    private Set<RolePermission> rolePermissions = new HashSet<>();

    public Role(String name) {
        this.name = name;
    }

    public String getAuthority() {
        return "ROLE_" + name;
    }

    public void addPermission(Permission permission) {
        boolean alreadyExists = rolePermissions.stream()
                .anyMatch(rolePermission -> rolePermission.getPermission().equals(permission));
        if (alreadyExists) {
            return;
        }

        rolePermissions.add(new RolePermission(this, permission));
    }

    public void removePermission(Permission permission) {
        rolePermissions.removeIf(rolePermission -> rolePermission.getPermission().equals(permission));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Role role)) return false;
        return id != null && id.equals(role.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
