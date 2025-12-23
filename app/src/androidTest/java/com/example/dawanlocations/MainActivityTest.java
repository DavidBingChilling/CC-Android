package com.example.dawanlocations;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.dawanlocations.presentation.MainActivity;

import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

/**
 * Tests Espresso basiques : vérifie que l'activité et les conteneurs sont bien affichés.
 * (Tester un clic Marker GoogleMap est possible mais plus fragile selon l'émulateur/API key.)
 */
@RunWith(AndroidJUnit4.class)
public class MainActivityTest {

    @Test
    public void app_starts_and_shows_containers() {
        // Lance l'activité.
        ActivityScenario.launch(MainActivity.class);

        // Vérifie que les zones Map + Détails existent à l'écran.
        onView(withId(R.id.mapContainer)).check(matches(isDisplayed()));
        onView(withId(R.id.detailsContainer)).check(matches(isDisplayed()));
    }
}
