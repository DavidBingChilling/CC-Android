
package com.example.dawanlocations;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;

import androidx.test.core.app.ActivityScenario;
import androidx.test.core.app.ApplicationProvider;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.filters.LargeTest;

import org.junit.Test;
import org.junit.runner.RunWith;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.assertion.ViewAssertions.matches;
import static androidx.test.espresso.matcher.ViewMatchers.isDisplayed;
import static androidx.test.espresso.matcher.ViewMatchers.withId;

@RunWith(AndroidJUnit4.class)
@LargeTest
public class AppLaunchEspressoTest {

    @Test
    public void app_launches_and_displays_root_view() {
        Context context = ApplicationProvider.getApplicationContext();
        PackageManager pm = context.getPackageManager();

        Intent launchIntent = pm.getLaunchIntentForPackage(context.getPackageName());
        if (launchIntent == null) {
            throw new AssertionError("Impossible de trouver l'activité LAUNCHER (launch intent) pour ce package.");
        }

        // Pour éviter d'ouvrir une nouvelle tâche imprévisible
        launchIntent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK);

        try (ActivityScenario<?> scenario = ActivityScenario.launch(launchIntent)) {
            // android.R.id.content existe sur toutes les Activity
            onView(withId(android.R.id.content)).check(matches(isDisplayed()));
        }
    }
}
