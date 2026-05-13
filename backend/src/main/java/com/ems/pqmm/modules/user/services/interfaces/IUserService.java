package com.ems.pqmm.modules.user.services.interfaces;
import org.springframework.web.multipart.MultipartFile;
import com.ems.pqmm.modules.user.dtos.requests.UpdateMeRequest;
import com.ems.pqmm.modules.user.dtos.UserDto;

public interface IUserService {

    UserDto getCurrentUserProfile();

    UserDto updateCurrentUserProfile(UpdateMeRequest request);

    UserDto updateCurrentUserAvatar(MultipartFile file);
}
