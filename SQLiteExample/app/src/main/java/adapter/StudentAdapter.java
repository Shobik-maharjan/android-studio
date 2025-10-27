package adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

import np.edu.kathford.sqliteexample.R;
import np.edu.kathford.sqliteexample.model.StudentModel;

public class StudentAdapter extends ArrayAdapter {

    private ArrayList<StudentModel> studentModelArrayList;
    public StudentAdapter(@NonNull Context context, ArrayList<StudentModel> studentModelArrayList) {
        super(context, R.layout.item_student, studentModelArrayList);
        this.studentModelArrayList = studentModelArrayList;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_student,parent,false);
        TextView studentTextView = view.findViewById(R.id.studentTextView);

        StudentModel studentModel = studentModelArrayList.get(position);

        studentTextView.setText("" + studentModel.getId() + " " + studentModel.getFullName() +
                " " + studentModel.getAddress());

        return view;
    }
}
