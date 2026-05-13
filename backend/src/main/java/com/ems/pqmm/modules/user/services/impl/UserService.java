package com.ems.pqmm.modules.user.services.impl;


import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import com.ems.pqmm.domain.entities.User;
import com.ems.pqmm.helpers.exceptions.UserNotFoundException;
import com.ems.pqmm.modules.user.dtos.requests.UpdateMeRequest;
import com.ems.pqmm.modules.user.dtos.UserDto;
import com.ems.pqmm.modules.user.repositories.UserRepository;
import com.ems.pqmm.modules.user.services.interfaces.IUserService;
import com.ems.pqmm.services.BaseService;
import com.ems.pqmm.services.CloudinaryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService extends BaseService implements IUserService {
    private final UserRepository userRepository;
    private final CloudinaryService cloudinaryService;

    private User currentUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException());
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getCurrentUserProfile(){
        User u = currentUser();
        return new UserDto(u.getId(), u.getEmail(), u.getFullName(), u.getAvatarUrl(), u.getRoleNames());
    }

    @Override
    @Transactional
    public UserDto updateCurrentUserProfile(UpdateMeRequest request){
        User u = currentUser();
        u.setFullName(request.getFullName().trim());
        String avatarUrl = request.getAvatarUrl();
        if (avatarUrl != null) {
            String normalizedAvatarUrl = avatarUrl.trim();
            u.setAvatarUrl(normalizedAvatarUrl.isEmpty() ? null : normalizedAvatarUrl);
        }
        userRepository.save(u);
        return new UserDto(u.getId(), u.getEmail(), u.getFullName(), u.getAvatarUrl(), u.getRoleNames());
    }

    @Override
    @Transactional
    public UserDto updateCurrentUserAvatar(MultipartFile file) {
        User u = currentUser();
        String uploadedAvatarUrl = cloudinaryService.uploadAvatar(file);
        u.setAvatarUrl(uploadedAvatarUrl);
        userRepository.save(u);
        return new UserDto(u.getId(), u.getEmail(), u.getFullName(), u.getAvatarUrl(), u.getRoleNames());
    }


}
