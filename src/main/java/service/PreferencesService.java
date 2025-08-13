package service;

import dto.preferences.PreferencesRequest;
import dto.preferences.PreferencesResponse;

public interface PreferencesService {

    PreferencesResponse getPreferences();

    PreferencesResponse updatePreferences(PreferencesRequest request);
}
