package com.nsr.registry.organisation.club;

import com.nsr.registry.common.TextUtils;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ClubUpdateDto(
        @NotBlank(message = "Club name is required")
        @Size(max = 150, message = "Club name must have at most 150 characters")
        String clubName,

        @Size(max = 30, message = "Acronym must have at most 30 characters")
        String acronym,

        @Size(max = 100, message = "Registration number must have at most 100 characters")
        String registrationNumber,

        @Email(message = "Email is not valid")
        @Size(max = 150, message = "Email must have at most 150 characters")
        String email,

        @Size(max = 20, message = "Phone number must have at most 20 characters")
        String phoneNumber,

        String address,

        @NotBlank(message = "District is required")
        @Size(max = 100, message = "District must have at most 100 characters")
        String district,

        @NotNull(message = "Active must be true or false")
        Boolean active
) {
    public ClubUpdateDto {
        clubName = TextUtils.clean(clubName);
        acronym = TextUtils.clean(acronym);
        registrationNumber = TextUtils.clean(registrationNumber);
        email = TextUtils.clean(email);
        phoneNumber = TextUtils.clean(phoneNumber);
        address = TextUtils.clean(address);
        district = TextUtils.clean(district);
    }
}