package kr.ac.kopo.project4_2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Switch;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Field;

public class MainActivity2 extends AppCompatActivity {
    Switch sw;
    LinearLayout ll;
    RadioGroup rgdog;
    ImageView imgv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);

        sw = findViewById(R.id.sw);
        ll = findViewById(R.id.ll);
        Button btn_finish= findViewById(R.id.btn_finish);
        Button btn_first = findViewById(R.id.btn_first);
        rgdog = findViewById(R.id.rgdog);
        imgv = findViewById(R.id.imgv);

        btn_finish.setOnClickListener(btnListener);
        btn_first.setOnClickListener(btnListener);
        sw.setOnCheckedChangeListener(checkListener);
        rgdog.setOnCheckedChangeListener(rgListener);
    }

    RadioGroup.OnCheckedChangeListener  rgListener = new RadioGroup.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull RadioGroup group, int checkedId) {
            int imgRes = 0;
            if(checkedId == R.id.puddle1){
                imgRes = R.drawable.puppy1;
            } else if (checkedId == R.id.puddle2) {
                imgRes = R.drawable.puppy2;

            } else {
                imgRes = R.drawable.puppy3;
            }
            imgv.setImageResource(imgRes);
        }
    };
    CompoundButton.OnCheckedChangeListener checkListener = new CompoundButton.OnCheckedChangeListener() {
        @Override
        public void onCheckedChanged(@NonNull CompoundButton buttonView, boolean isChecked) {
            if(isChecked){
                ll.setVisibility(View.VISIBLE);
            } else{
                ll.setVisibility(View.INVISIBLE);
            }
        }
    };
    View.OnClickListener btnListener = new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            int clickedId = v.getId();
            if(clickedId == R.id.btn_finish){
                finish();
            } else {
                sw.setChecked(false);
                rgdog.clearCheck();
                imgv.setImageResource(0);
            }
        }
    };
}
