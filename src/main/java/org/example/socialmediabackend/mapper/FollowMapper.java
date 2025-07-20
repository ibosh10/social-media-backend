package org.example.socialmediabackend.mapper;

import org.example.socialmediabackend.dto.FollowStatsDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface FollowMapper {


    default FollowStatsDto toFollowStatsDto(long followerCount, long followingCount, boolean isFollowing) {
        return FollowStatsDto.builder()
                .followerCount(followerCount)
                .followingCount(followingCount)
                .isFollowing(isFollowing)
                .build();
    }


    @Mapping(target = "followerCount", source = "followerCount")
    @Mapping(target = "followingCount", source = "followingCount")
    @Mapping(target = "isFollowing", source = "isFollowing")
    FollowStatsDto createFollowStatsDto(Long followerCount, Long followingCount, Boolean isFollowing);
}