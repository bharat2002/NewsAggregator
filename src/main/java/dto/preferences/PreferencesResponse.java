package dto.preferences;

import lombok.Builder;
import lombok.Data;

import java.util.List;

@Data
@Builder
public class PreferencesResponse {
    private List<String> categories;
    private List<String> sources;
    private String language;
    private String country;
}
