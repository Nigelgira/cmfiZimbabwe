package com.nigelpunanji.gmail.cmfi_Zimbabwe_Registration.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
@Table(name="comments")
public class Comment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    private User author;
    @ManyToOne
    private Post post;
    @Column(length = 2000)
    private String content;
    private LocalDateTime createdAt;

}
