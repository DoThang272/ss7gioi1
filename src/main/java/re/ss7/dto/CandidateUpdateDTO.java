package re.ss7.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateUpdateDTO {

    @NotBlank(message = "Address cannot be empty")
    private String address;

    @Size(max = 200, message = "Bio must not exceed 200 characters")
    private String bio;
}