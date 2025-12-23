package com.example.dawanlocations;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static org.hamcrest.Matchers.anyOf;

import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import com.example.dawanlocations.presentation.MainActivity;

import org.junit.Test;
import org.junit.runner.RunWith;

import androidx.test.espresso.matcher.ViewMatchers;

/**
 * Tests Espresso simples sur l'écran principal.
 */
@RunWith(AndroidJUnit4.class)
public class MapFragmentEspressoTest {

    @Test
    public void map_view_is_displayed() {
        ActivityScenario.launch(MainActivity.class);

        onView(withId(R.id.mapView))
                .check(matches(isDisplayed()));
    }

    @Test
    public void progress_indicator_exists_and_has_valid_visibility() {
        ActivityScenario.launch(MainActivity.class);

        // Le loader peut être VISIBLE (si refresh en cours) ou GONE (si idle).
        // On vérifie juste qu'il est dans la hiérarchie et que sa visibilité est cohérente.
        onView(withId(R.id.progress))
                .check(matches(anyOf(
                        ViewMatchers.withEffectiveVisibility(ViewMatchers.Visibility.VISIBLE),
                        ViewMatchers.withEffectiveVisibility(ViewMatchers.Visibility.GONE)
                )));
    }
}
