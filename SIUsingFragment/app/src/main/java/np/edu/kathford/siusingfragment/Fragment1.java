package np.edu.kathford.siusingfragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.fragment.app.Fragment;

public class Fragment1 extends Fragment {
  private EditText amt,time,rate;
  private Button btn;
  private TextView txtresult;

  public View onCreateView(LayoutInflater inflater, ViewGroup container,Bundle savedInstanceState){
    View view=inflater.inflate(R.layout.fragment1,container,false);
    amt=view.findViewById(R.id.amt);
    rate=view.findViewById(R.id.rate);
    time=view.findViewById(R.id.time);
    btn = view.findViewById(R.id.btn);
    txtresult=view.findViewById(R.id.txtresult);

    btn.setOnClickListener(new View.OnClickListener() {
      @Override
      public void onClick(View view) {
        int principal,percent,year,result;
        principal=Integer.parseInt(amt.getText().toString());
        percent=Integer.parseInt(rate.getText().toString());
        year=Integer.parseInt(time.getText().toString());
        result=(principal*percent*year)/100;
        txtresult.setText("Result= "+String.valueOf(result));
      }
    });
    return view;
  }

    }

