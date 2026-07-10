package entity;

import lombok.*;
import utility.Roles;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    private Integer id;
    private String login;
    private String password;
    private Roles role;
    private LocalDateTime created_at;
}
