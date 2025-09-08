package io.github.nidheeshnelson.mega_church.common.person.dto;

import java.io.Serial;
import java.io.Serializable;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
@Schema(name = "AgeDTO")
public class AgeDTO implements Serializable {
    
    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(name = "ageId")
    private long ageId;

    @Schema(name = "age")
    private int age;
}
