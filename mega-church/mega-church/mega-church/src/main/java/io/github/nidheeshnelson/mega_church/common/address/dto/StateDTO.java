package io.github.nidheeshnelson.mega_church.common.address.dto;

import java.io.Serial;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "StateDTO", description = "State or province details")
public class StateDTO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(name = "stateId", description = "State code", example = "KL")
    private String stateId;

    @Schema(name = "stateCode", description = "State code", example = "KL")
    private String stateCode;

    @Schema(name = "stateName", description = "State name", example = "Kerala")
    private String stateName;

    @Schema(name = "country", description = "Country this state belongs to")
    private CountryDTO country;
}
