package fisei.uta.ec.app_002;

import android.database.sqlite.SQLiteDatabase;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import fisei.uta.ec.app_002.common.MainHelper;
import fisei.uta.ec.app_002.entities.Book;

public class FourActivity extends AppCompatActivity {


    public void buttonInsertClic(View view){

        //Crear la base de datos
        MainHelper mainHelper = new MainHelper(this, "BooksDb", null, 1);

        //abrir la base de datos modo lectura
        SQLiteDatabase sqLiteDatabase = mainHelper.getWritableDatabase();

        //String code = editTextCode.getText().toString();
        String author = editTextAuthor.getText().toString();
        String price = editTextPrice.getText.toString();
        sqLiteDatabase.EXEC("INSERT INTO Books VALUES ('nombre','descripcion', '10.5')");
    }

    public void buttonSearchClic(View view){

    }

    public void buttonModifiedClic(View view){

    }

    public void buttonDeleteClic(View view){

    }

}
