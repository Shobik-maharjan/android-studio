package np.edu.kathford.sqliteexample.helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

import np.edu.kathford.sqliteexample.model.StudentModel;

public class StudentDBHelper extends SQLiteOpenHelper {

    private String DATABASE_NAME = "student_db";
    private int DATABASE_VERSION = 1;
    private final String STUDENT_TABLE_NAME = "student";

    private final String STUDENT_TABLE_QUERY = "CREATE TABLE student" +
            "(id INTEGER primary KEY AUTOINCREMENT, full_name Text, address Text)";
    private final String DROP_TABLE = "DROP TABLE IF EXISTS " + STUDENT_TABLE_NAME;

    public StudentDBHelper(Context context) {
        super(context, "student_db", null, 1);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(STUDENT_TABLE_QUERY);

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL(DROP_TABLE);
        onCreate(db);

    }

    public long addStudent(StudentModel studentModel) {
        SQLiteDatabase db = this.getWritableDatabase();

        ContentValues contentValues = new ContentValues();
        contentValues.put("full_name", studentModel.getFullName());
        contentValues.put("address", studentModel.getAddress());

        long rowId = db.insert(STUDENT_TABLE_NAME, null, contentValues);

        return rowId;
    }

    public ArrayList<StudentModel> getAllStudents() {
        ArrayList<StudentModel> studentModelArrayList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM " + STUDENT_TABLE_NAME, null);
        if (cursor.moveToFirst()) {
            while (cursor.moveToNext()) {
                StudentModel studentModel = new StudentModel(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2)
                );
                studentModelArrayList.add(studentModel);
            }
        }
        db.close();
        return studentModelArrayList;
    }

    public int delete(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int resultValue = db.delete(STUDENT_TABLE_NAME, "id=?", new String[]{String.valueOf(id)});
        db.close();
        return resultValue;
    }

    public int updateStudentInfo(StudentModel studentModel){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues contentValues = new ContentValues();
        contentValues.put("full_name", studentModel.getFullName());
        contentValues.put("address", studentModel.getAddress());
        int numOfRowsAffects = db.update(STUDENT_TABLE_NAME, contentValues,
                "id=?", new String[]{String.valueOf(studentModel.getId())});
        db.close();
        return numOfRowsAffects;
    }
}
