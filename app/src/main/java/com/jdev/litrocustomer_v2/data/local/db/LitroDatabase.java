package com.jdev.litrocustomer_v2.data.local.db;


import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.jdev.litrocustomer_v2.data.local.db.dao.ProductDao;
import com.jdev.litrocustomer_v2.data.local.db.entities.ProductEntity;

@Database(
        entities = {ProductEntity.class},
        version = 1,
        exportSchema = false
)
public abstract class LitroDatabase extends RoomDatabase {
    // DAOs
    public abstract ProductDao productDao();

    //Singleton pattern
    private static volatile LitroDatabase INSTANCE;

    public LitroDatabase getInstance(Context context) {

        if (INSTANCE == null) {
            synchronized (LitroDatabase.class) {
                Room.databaseBuilder(
                                context.getApplicationContext(),
                                LitroDatabase.class,
                                "litro_db"
                        )
                        .fallbackToDestructiveMigration()
                        .build();
            }
        }
        return INSTANCE;
    }
}
