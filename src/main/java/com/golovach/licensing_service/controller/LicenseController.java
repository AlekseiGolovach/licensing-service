package com.golovach.licensing_service.controller;

import com.golovach.licensing_service.model.LicenseDto;
import com.golovach.licensing_service.service.LicenseService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@AllArgsConstructor(onConstructor = @__(@Autowired))
@RequestMapping("v1/organization/{organizationId}/license")
public class LicenseController {

    private final LicenseService licenseService;

    @GetMapping(value = "/{licenseId}")
    public ResponseEntity<LicenseDto> getLicense(
            final @PathVariable("licenseId") String licenseId,
            final @PathVariable("organizationId") String organizationId) {

        final LicenseDto license = licenseService.getLicense(licenseId, organizationId);
        final LicenseController licenseController = methodOn(LicenseController.class);

        license.add(
                linkTo(licenseController.getLicense(organizationId, licenseId))
                        .withSelfRel(),
                linkTo(licenseController.createLicense(organizationId, license, null))
                        .withRel("Create license"),
                linkTo(licenseController.updateLicense(organizationId, license, null))
                        .withRel("Update license"),
                linkTo(licenseController.deleteLicense(organizationId, licenseId))
                        .withRel("Delete license")
        );

        return ResponseEntity.ok(license);
    }

    @PostMapping
    public ResponseEntity<String> createLicense(
            @PathVariable("organizationId") String organizationId,
            @RequestBody LicenseDto licenseEntity,
            @RequestHeader(value = "Accept-Language", required = false) Locale locale) {

        return ResponseEntity.ok(licenseService.createLicense(licenseEntity, organizationId, locale));
    }

    @PutMapping
    public ResponseEntity<String> updateLicense(
            @PathVariable("organizationId") String organizationId,
            @RequestBody LicenseDto licenseDto,
            @RequestHeader(value = "Accept-Language", required = false) Locale locale) {

        return ResponseEntity.ok(licenseService.updateLicense(licenseDto, organizationId, locale));
    }

    @DeleteMapping(value = "/{licenseId}")
    public ResponseEntity<String> deleteLicense(
            @PathVariable("licenseId") String licenseId,
            @PathVariable("organizationId") String organizationId) {

        return ResponseEntity.ok(licenseService.deleteLicense(licenseId, organizationId));
    }
}
