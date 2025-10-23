package com.golovach.licensing_service.service;

import com.golovach.licensing_service.model.LicenseDto;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

import java.util.Locale;

@AllArgsConstructor(onConstructor = @__(@Autowired))
@Service
public class LicenseService {

    private final MessageSource messageSource;

    public LicenseDto getLicense(final String licenseId, final String organizationId) {
        return new LicenseDto()
                .setId(123321)
                .setLicenseId(licenseId)
                .setOrganizationId(organizationId);
    }

    public String createLicense(final LicenseDto licenseDto, final String organizationId, final Locale locale) {
        if (licenseDto != null) {
            licenseDto.setOrganizationId(organizationId);
            return  messageSource.getMessage("license.create.message", null, locale).formatted(licenseDto);
        } else {
            return null;
        }
    }

    public String updateLicense(final LicenseDto licenseDto, final String organizationId, final Locale locale) {
        if (licenseDto != null) {
            licenseDto.setOrganizationId(organizationId);
            return  messageSource.getMessage("license.update.message", null, locale).formatted(licenseDto);
        } else {
            return null;
        }
    }

    public String deleteLicense(final String licenseId, final String organizationId){
        String responseMessage = null;
        responseMessage = String.format(
                "Deleting license with id %s for the organization %s",
                licenseId, organizationId);
        return responseMessage;
    }
}
