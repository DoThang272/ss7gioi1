package re.ss7.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateUpdateRequest {
    @NotBlank(message = "Address cannot be empty")
    private String address;

    @Size(max = 200, message = "Bio must be between 10 and 200")
    private String bio;
}
