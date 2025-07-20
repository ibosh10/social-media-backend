package org.example.socialmediabackend.mapper;

import org.example.socialmediabackend.dto.CreatePostDto;
import org.example.socialmediabackend.dto.PostResponseDto;
import org.example.socialmediabackend.dto.UpdatePostDto;
import org.example.socialmediabackend.model.Post;
import org.example.socialmediabackend.model.PostReaction;
import org.mapstruct.*;

@Mapper(componentModel = "spring", uses = {UserMapper.class})
public interface PostMapper {


    @Mapping(target = "author", source = "author")
    @Mapping(target = "likesCount", ignore = true)
    @Mapping(target = "dislikesCount", ignore = true)
    @Mapping(target = "userReaction", ignore = true)
    PostResponseDto toPostResponseDto(Post post);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true) // Set separately in service
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Post toPost(CreatePostDto createPostDto);


    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    void updatePostFromDto(UpdatePostDto updatePostDto, @MappingTarget Post post);


    @Mapping(target = "author", source = "post.author")
    @Mapping(target = "id", source = "post.id")
    @Mapping(target = "caption", source = "post.caption")
    @Mapping(target = "place", source = "post.place")
    @Mapping(target = "createdAt", source = "post.createdAt")
    @Mapping(target = "updatedAt", source = "post.updatedAt")
    @Mapping(target = "likesCount", source = "likesCount")
    @Mapping(target = "dislikesCount", source = "dislikesCount")
    @Mapping(target = "userReaction", source = "userReaction")
    PostResponseDto toPostResponseDtoWithReactions(
            Post post,
            long likesCount,
            long dislikesCount,
            PostReaction.ReactionType userReaction
    );
}