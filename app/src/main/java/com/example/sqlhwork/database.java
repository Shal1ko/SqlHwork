package com.example.sqlhwork;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class database extends SQLiteOpenHelper {

    private final String table = "Users", nameColumn = "Name", phoneColumn = "Phone", IDcolumn = "ID";

    public database(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE " + table + " (" + IDcolumn + " INTEGER PRIMARY KEY AUTOINCREMENT, " + nameColumn + " TEXT, " + phoneColumn + " TEXT" + ")");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + table);
        onCreate(db);
    }

    public long addUser(String name, String phone) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(nameColumn,name);
        values.put(phoneColumn,phone);
        long id = db.insert(table,null,values);
        db.close();
        return id;
    }

    public void deleteUser(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(table,IDcolumn + "=" + id,null);
        db.close();
    }

    public  ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(table,null,null,null,null,null,null);
        while (cursor.moveToNext()) {
            users.add(new User(cursor.getLong(0),cursor.getString(1),cursor.getString(2)));
        }
        cursor.close();
        db.close();
        return users;
    }
}
