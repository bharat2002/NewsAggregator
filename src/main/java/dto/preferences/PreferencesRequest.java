package dto.preferences;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class PreferencesRequest {

    @NotEmpty(message = "Categories list cannot be empty")
    private List<String> categories;

    @NotEmpty(message = "Sources list cannot be empty")
    private List<String> sources;

    private String language;
    private String country;
}

