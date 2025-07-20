package org.example.socialmediabackend.mapper;

import org.example.socialmediabackend.dto.ReactionRequestDto;
import org.example.socialmediabackend.dto.ReactionResponseDto;
import org.example.socialmediabackend.model.PostReaction;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ReactionMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "post", ignore = true) // Set separately in service
    @Mapping(target = "user", ignore = true) // Set separately in service
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "reactionType", source = "reactionType")
    PostReaction toPostReaction(ReactionRequestDto reactionRequestDto);

    default ReactionResponseDto toReactionResponseDto(
            Long postId,
            long likesCount,
            long dislikesCount,
            PostReaction.ReactionType userReaction) {
        return ReactionResponseDto.builder()
                .postId(postId)
                .likesCount(likesCount)
                .dislikesCount(dislikesCount)
                .userReaction(userReaction)
                .build();
    }

    @Mapping(target = "postId", source = "postId")
    @Mapping(target = "likesCount", source = "likesCount")
    @Mapping(target = "dislikesCount", source = "dislikesCount")
    @Mapping(target = "userReaction", source = "userReaction")
    ReactionResponseDto createReactionResponseDto(
            Long postId,
            Long likesCount,
            Long dislikesCount,
            PostReaction.ReactionType userReaction);
}