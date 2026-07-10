package entity;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Todo {
    private Integer id;
    private String title;
    private String priority;
    private LocalDateTime created_at = LocalDateTime.now();

}