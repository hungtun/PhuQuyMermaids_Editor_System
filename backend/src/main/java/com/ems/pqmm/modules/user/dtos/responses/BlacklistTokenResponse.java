package com.ems.pqmm.modules.user.dtos.responses;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
@AllArgsConstructor
public class BlacklistTokenResponse {
    private Long id;
    private Long userId;
    private String message;
    private String token;
}
