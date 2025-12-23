package com.example.dawanlocations.utils;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.test.platform.app.InstrumentationRegistry;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Utilitaire pour récupérer une valeur de LiveData dans un test instrumentation.
 * IMPORTANT : observeForever doit être appelé sur le thread principal.
 */
public final class LiveDataTestUtil {

    private LiveDataTestUtil() {}

    /**
     * Attend qu'une valeur soit émise par la LiveData, puis la renvoie.
     */
    public static <T> T getOrAwaitValue(
            final LiveData<T> liveData,
            long timeout,
            TimeUnit unit
    ) throws TimeoutException, InterruptedException {

        final Object[] data = new Object[1];
        final CountDownLatch latch = new CountDownLatch(1);

        final Observer<T> observer = new Observer<T>() {
            @Override
            public void onChanged(T value) {
                data[0] = value;
                latch.countDown();
                liveData.removeObserver(this);
            }
        };

        // observeForever DOIT être appelé sur le main thread
        InstrumentationRegistry.getInstrumentation().runOnMainSync(
                () -> liveData.observeForever(observer)
        );

        try {
            if (!latch.await(timeout, unit)) {
                // Retire l'observer sur le main thread
                InstrumentationRegistry.getInstrumentation().runOnMainSync(
                        () -> liveData.removeObserver(observer)
                );
                throw new TimeoutException("LiveData value was never set.");
            }
        } finally {
            // sécurité : si déjà retiré, removeObserver ne fait rien
            InstrumentationRegistry.getInstrumentation().runOnMainSync(
                    () -> liveData.removeObserver(observer)
            );
        }

        //noinspection unchecked
        return (T) data[0];
    }
}
