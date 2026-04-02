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
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Field;

public class MainActivity extends AppCompatActivity {
    CheckBox cb;
    LinearLayout ll;
    RadioGroup rgdog;
    ImageView imgv;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        cb = findViewById(R.id.cb);
        ll = findViewById(R.id.ll);
        Button btn= findViewById(R.id.btn);
        rgdog = findViewById(R.id.rgdog);
        imgv = findViewById(R.id.imgv);

        btn.setOnClickListener(btnListener);
        cb.setOnCheckedChangeListener(checkListener);
    }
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
            int checkedId = rgdog.getCheckedRadioButtonId();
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
}