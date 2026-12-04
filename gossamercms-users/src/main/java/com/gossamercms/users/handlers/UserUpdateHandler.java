package com.gossamercms.users.handlers;

import com.gossamercms.mvc.annotations.ModuleHandler;
import com.gossamercms.security.jwt.JwtUser;
import com.gossamercms.users.api.AddressDto;
import com.gossamercms.users.api.UserDto;
import com.gossamercms.users.api.UserTelephoneDto;
import com.gossamercms.users.api.requests.UpdateUserDetailsRequest;
import com.gossamercms.users.data.UserAddressDbService;
import com.gossamercms.users.data.UserTelephonesDbService;
import com.gossamercms.users.data.UsersDbService;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;

@RequiredArgsConstructor
@ModuleHandler
public class UserUpdateHandler {

    private final UsersDbService usersDb;
    private final UserAddressDbService addressDb;
    private final UserTelephonesDbService telephonesDb;

    public UserDto handle(JwtUser admin, UserDto existing, UpdateUserDetailsRequest request) {
        UserDto savedUser = usersDb.updateById(
                admin.getUserId(),
                UserDto.builder()
                        .id(existing.getId())
                        .firstname(request.getFirstname())
                        .lastname(request.getLastname())
                        .status(existing.getStatus())
                        .ipAddress(existing.getIpAddress())
                        .createdAt(existing.getCreatedAt())
                        .build(),
                existing.getId()
        );

        if (request.getAddresses() != null) {
            List<AddressDto> addresses = request.getAddresses().stream()
                    .map(address -> address.toBuilder().userId(savedUser.getId()).build())
                    .toList();
            addressDb.createOrReplaceBulk(
                    admin.getUserId(),
                    addresses,
                    Map.of("userId", savedUser.getId()),
                    true
            );
        }

        if (request.getTelephones() != null) {
            List<UserTelephoneDto> telephones = request.getTelephones().stream()
                    .map(telephone -> telephone.toBuilder().userId(savedUser.getId()).build())
                    .toList();
            telephonesDb.createOrReplaceBulk(
                    admin.getUserId(),
                    telephones,
                    Map.of("userId", savedUser.getId()),
                    true
            );
        }

        return savedUser;
    }
}
