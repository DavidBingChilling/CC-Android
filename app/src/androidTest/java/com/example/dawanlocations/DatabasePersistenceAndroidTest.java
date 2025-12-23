package com.example.dawanlocations;

import android.content.Context;

import androidx.test.ext.junit.runners.AndroidJUnit4;
import androidx.test.platform.app.InstrumentationRegistry;

import com.example.dawanlocations.data.local.AppDatabase;
import com.example.dawanlocations.data.local.LocationDao;
import com.example.dawanlocations.data.local.LocationEntity;
import com.example.dawanlocations.domain.model.LocationCenter;
import com.example.dawanlocations.data.repository.LocationRepositoryImpl;
import com.example.dawanlocations.utils.LiveDataTestUtil;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

import static org.junit.Assert.*;

/**
 * Test instrumentation (androidTest) qui prouve que les données sont persistées en SQLite/Room.
 * Pas besoin d'UI, mais ça tourne sur appareil/émulateur.
 */
@RunWith(AndroidJUnit4.class)
public class DatabasePersistenceAndroidTest {

    private Context ctx;

    @Before
    public void setUp() throws Exception {
        ctx = InstrumentationRegistry.getInstrumentation().getTargetContext();

        // Nettoie la base avant chaque test.
        AppDatabase db = AppDatabase.getInstance(ctx);
        LocationDao dao = db.locationDao();

        CountDownLatch latch = new CountDownLatch(1);
        Executors.newSingleThreadExecutor().execute(() -> {
            dao.clear();
            latch.countDown();
        });
        latch.await(3, TimeUnit.SECONDS);
    }

    @Test
    public void insert_then_observe_returns_saved_center() throws Exception {
        AppDatabase db = AppDatabase.getInstance(ctx);
        LocationDao dao = db.locationDao();

        LocationEntity entity = new LocationEntity();
        entity.id = 77L;
        entity.name = "Dawan Lyon";
        entity.fullAddress = "1 place Bellecour, 69000 Lyon";
        entity.latitude = 45.7578;
        entity.longitude = 4.8320;

        CountDownLatch insertLatch = new CountDownLatch(1);
        Executors.newSingleThreadExecutor().execute(() -> {
            dao.insertAll(Collections.singletonList(entity));
            insertLatch.countDown();
        });
        insertLatch.await(3, TimeUnit.SECONDS);

        // Passe par le repository (comme l'app) et observe via LiveData.
        LocationRepositoryImpl repo = new LocationRepositoryImpl((android.app.Application) ctx.getApplicationContext());

        List<LocationCenter> centers = LiveDataTestUtil.getOrAwaitValue(repo.observeCenters(), 5, TimeUnit.SECONDS);

        assertNotNull(centers);
        assertFalse(centers.isEmpty());
        assertEquals(77L, centers.get(0).getId());
        assertEquals("Dawan Lyon", centers.get(0).getName());
        assertEquals("1 place Bellecour, 69000 Lyon", centers.get(0).getFullAddress());
    }
}
