package org.example.socialmediabackend.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.socialmediabackend.dto.PaginatedResponseDto;
import org.example.socialmediabackend.dto.UpdateProfileRequest;
import org.example.socialmediabackend.dto.UserProfileDto;
import org.example.socialmediabackend.exception.ResourceNotFoundException;
import org.example.socialmediabackend.exception.UnauthorizedAccessException;
import org.example.socialmediabackend.mapper.PaginatedMapper;
import org.example.socialmediabackend.mapper.UserMapper;
import org.example.socialmediabackend.model.User;
import org.example.socialmediabackend.repository.UserRepository;
import org.example.socialmediabackend.util.PaginationUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PaginatedMapper paginatedMapper;
    private final PaginationUtil paginationUtil; // Alternative approach

    public List<User> allUsers() {
        log.info("Getting all users");

        List<User> users = new ArrayList<>();
        userRepository.findAll().forEach(users::add);

        log.info("Successfully retrieved {} users", users.size());
        return users;
    }

    public UserProfileDto getUserProfileByEmail(String email) {
        log.info("Getting user profile by email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        UserProfileDto profile = userMapper.toUserProfileDto(user);
        log.info("Successfully retrieved user profile for email: {}", email);
        return profile;
    }

    public UserProfileDto getCurrentUserProfile(UserDetails userDetails) {
        log.info("Getting current user profile");

        if (userDetails == null) {
            log.error("User not authenticated - UserDetails is null");
            throw new UnauthorizedAccessException("User not authenticated");
        }

        User user = getUserFromUserDetails(userDetails);
        UserProfileDto profile = userMapper.toUserProfileDto(user);

        log.info("Successfully retrieved current user profile for user: {}", user.getEmail());
        return profile;
    }

    @Transactional
    public UserProfileDto updateUserProfile(UpdateProfileRequest updateRequest, UserDetails userDetails) {
        log.info("Updating user profile");

        if (userDetails == null) {
            log.error("User not authenticated - UserDetails is null");
            throw new UnauthorizedAccessException("User not authenticated");
        }

        User user = getUserFromUserDetails(userDetails);

        userMapper.updateUserFromRequest(updateRequest, user);

        User updatedUser = userRepository.save(user);
        UserProfileDto profile = userMapper.toUserProfileDto(updatedUser);

        log.info("Successfully updated user profile for user: {}", updatedUser.getEmail());
        return profile;
    }

    @Transactional
    public void deleteUserAccount(UserDetails userDetails) {
        log.info("Deleting user account");

        if (userDetails == null) {
            log.error("User not authenticated - UserDetails is null");
            throw new UnauthorizedAccessException("User not authenticated");
        }

        User user = getUserFromUserDetails(userDetails);
        userRepository.delete(user);

        log.info("Successfully deleted user account for user: {}", user.getEmail());
    }

    public PaginatedResponseDto<UserProfileDto> searchUsers(String firstName, String lastName, String username, Integer page, Integer size) {
        log.info("Searching users with criteria - firstName: {}, lastName: {}, username: {}, page: {}, size: {}",
                firstName, lastName, username, page, size);

        int pageNumber = page != null ? page : 0;
        int pageSize = size != null ? size : 10;

        Pageable pageable = PageRequest.of(pageNumber, pageSize);
        Page<User> userPage = userRepository.searchUsers(firstName, lastName, username, pageable);
        PaginatedResponseDto<UserProfileDto> response = paginationUtil.mapPage(userPage, userMapper::toUserProfileDto);


        log.info("Successfully found {} users matching search criteria (total: {})",
                response.getContent().size(), userPage.getTotalElements());
        return response;
    }

    private User getUserFromUserDetails(UserDetails userDetails) {
        log.info("Getting user from UserDetails");

        String email = userDetails.getUsername();
        log.info("Looking up user with email: {}", email);

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));

        log.info("Successfully retrieved user with email: {}", email);
        return user;
    }
}