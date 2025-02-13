package sc.se.softcodesign.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@JsonIgnoreProperties(ignoreUnknown = true)
public record LogoutRequest(@NotNull @Size(min = 1, max = 10) String pinCode) {
}
