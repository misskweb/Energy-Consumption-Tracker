package com.example.itmba;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "EnergyConsumption.db";
    private static final int DATABASE_VERSION = 1;

    public static final String TABLE_REPORTS = "reports";

    public static final String COLUMN_ID = "id";
    public static final String COLUMN_APPLIANCE_NAME = "applianceName";
    public static final String COLUMN_CATEGORY = "category";
    public static final String COLUMN_DAILY_CONSUMPTION = "dailyConsumption";
    public static final String COLUMN_MONTHLY_CONSUMPTION = "monthlyConsumption";
    public static final String COLUMN_MONTHLY_COST = "monthlyCost";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        String createTable = "CREATE TABLE " + TABLE_REPORTS + " (" +
                COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_APPLIANCE_NAME + " TEXT, " +
                COLUMN_CATEGORY + " TEXT, " +
                COLUMN_DAILY_CONSUMPTION + " REAL, " +
                COLUMN_MONTHLY_CONSUMPTION + " REAL, " +
                COLUMN_MONTHLY_COST + " REAL)";

        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        db.execSQL("DROP TABLE IF EXISTS " + TABLE_REPORTS);
        onCreate(db);
    }

    public long insertReport(
            String applianceName,
            String category,
            double dailyConsumption,
            double monthlyConsumption,
            double monthlyCost) {

        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put(COLUMN_APPLIANCE_NAME, applianceName);
        values.put(COLUMN_CATEGORY, category);
        values.put(COLUMN_DAILY_CONSUMPTION, dailyConsumption);
        values.put(COLUMN_MONTHLY_CONSUMPTION, monthlyConsumption);
        values.put(COLUMN_MONTHLY_COST, monthlyCost);

        long result = db.insert(
                TABLE_REPORTS,
                null,
                values
        );

        db.close();

        return result;
    }

    public Cursor getLatestReport() {

        SQLiteDatabase db =
                this.getReadableDatabase();

        return db.query(
                TABLE_REPORTS,
                null,
                null,
                null,
                null,
                null,
                COLUMN_ID + " DESC",
                "1"
        );
    }
}