package org.example.socialmediabackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.socialmediabackend.model.Post;
import org.example.socialmediabackend.model.PostReaction;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostResponseDto {
    private Long id;
    private String caption;
    private String place;
    private UserProfileDto author;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private long likesCount;
    private long dislikesCount;
    private PostReaction.ReactionType userReaction;

}