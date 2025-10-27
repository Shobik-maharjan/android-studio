package np.edu.kathford.fragmentmanagerexample;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class FragmentManagerExample extends Fragment {

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        Log.d("FragmentExample", "onAttach((");
    }
    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d("FragmentExample","onCreate()");
    }
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_manage_example,container,false);
        Log.d("FragmentExample","onCreateView()");
        return view;
    }

    @Override
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        Log.d("FragmentExample","onActivityCreated()");
    }
    @Override
    public void onStart() {
        super.onStart();
        Log.d("FragmentExample","onStart()");
    }
    @Override
    public void onResume() {
        super.onResume();
        Log.d("FragmentExample","onResume()");
    }

    @Override
    public void onPause() {
        super.onPause();
        Log.d("FragmentExample","onPause()");
    }

    @Override
    public void onStop() {
        super.onStop();
        Log.d("FragmentExample","onStop()");
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        Log.d("FragmentExample","onDestroyView()");
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        Log.d("FragmentExample","onDestroy()");
    }

    @Override
    public void onDetach() {
        super.onDetach();
        Log.d("FragmentExample","onDetach()");
    }





}
