package com.netflix.netflixclone.entity;

import com.netflix.netflixclone.enums.UserActionType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_action_logs")
@Getter
@Setter
@NoArgsConstructor
public class UserActionLog extends AbstractAuditingEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private UserActionType action;

    @Column(length = 100)
    private String targetType;

    @Column(length = 100)
    private String targetId;

    @Column(length = 45)
    private String ipAddress;

    @Column(length = 1000)
    private String userAgent;

    @Column(length = 2000)
    private String details;

    public UserActionLog(
            User user,
            UserActionType action,
            String targetType,
            String targetId,
            String ipAddress,
            String userAgent,
            String details
    ) {
        this.user = user;
        this.action = action;
        this.targetType = targetType;
        this.targetId = targetId;
        this.ipAddress = ipAddress;
        this.userAgent = userAgent;
        this.details = details;
    }
}
