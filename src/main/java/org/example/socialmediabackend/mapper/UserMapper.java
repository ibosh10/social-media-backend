package org.example.socialmediabackend.mapper;

import org.example.socialmediabackend.dto.RegisterUserDto;
import org.example.socialmediabackend.dto.UpdateProfileRequest;
import org.example.socialmediabackend.dto.UserProfileDto;
import org.example.socialmediabackend.dto.UserProfileWithFollowDto;
import org.example.socialmediabackend.model.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserProfileDto toUserProfileDto(User user);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "verificationCode", ignore = true)
    @Mapping(target = "verificationCodeExpiresAt", ignore = true)
    @Mapping(target = "bio", ignore = true)
    @Mapping(target = "profilePictureUrl", ignore = true)
    @Mapping(target = "resetCode", ignore = true)
    @Mapping(target = "resetCodeExpiresAt", ignore = true)
    @Mapping(target = "following", ignore = true)
    @Mapping(target = "followers", ignore = true)
    @Mapping(target = "password", ignore = true) // Handle password encoding separately
    @Mapping(target = "authorities", ignore = true)
    @Mapping(target = "accountNonExpired", ignore = true)
    @Mapping(target = "accountNonLocked", ignore = true)
    @Mapping(target = "credentialsNonExpired", ignore = true)
    User toUser(RegisterUserDto registerUserDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "email", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "verificationCode", ignore = true)
    @Mapping(target = "verificationCodeExpiresAt", ignore = true)
    @Mapping(target = "resetCode", ignore = true)
    @Mapping(target = "resetCodeExpiresAt", ignore = true)
    @Mapping(target = "following", ignore = true)
    @Mapping(target = "followers", ignore = true)
    @Mapping(target = "authorities", ignore = true)
    @Mapping(target = "accountNonExpired", ignore = true)
    @Mapping(target = "accountNonLocked", ignore = true)
    @Mapping(target = "credentialsNonExpired", ignore = true)
    void updateUserFromRequest(UpdateProfileRequest updateRequest, @MappingTarget User user);

    @Mapping(target = "followStats", source = "followStats")
    UserProfileWithFollowDto toUserProfileWithFollowDto(User user, org.example.socialmediabackend.dto.FollowStatsDto followStats);
}