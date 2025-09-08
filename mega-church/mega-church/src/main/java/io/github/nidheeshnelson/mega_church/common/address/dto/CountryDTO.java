package io.github.nidheeshnelson.mega_church.common.address.dto;

import java.io.Serial;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "CountryDTO", description = "Country details")
public class CountryDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(name = "countryId", description = "Country code", example = "IN")
    private String countryId;

    @Schema(name = "countryCode", description = "Country code", example = "IN")
    private String countryCode;

    @Schema(name = "countryName", description = "Country name", example = "India")
    private String countryName;
    
}
