package fisei.uta.ec.app_002.common;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.EventLogTags;

import androidx.annotation.Nullable;

public class MainHelper extends SQLiteOpenHelper {

    String CREATE_TABLE_BOOKS = "CREATE TABLE Books" +
            "(Code INTEGER PRIMARY KEY AUTOINCREMENT, Author TEXT, Price REAL)";

    public MainHelper(@Nullable Context context, @Nullable String name, @Nullable SQLiteDatabase.CursorFactory factory, int version) {
        super(context, name, factory, version);
    }

    //CREAR LOS OBJETOS DE BASE DE DATOS
    //AGREGAR DATOS DE INIICIALES
    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TABLE_BOOKS);
        //INSERT INTO BOOKS
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int i, int i1) {
        db.execSQL(CREATE_TABLE_BOOKS);
    }


}
