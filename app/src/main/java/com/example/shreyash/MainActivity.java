package com.example.shreyash;

import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
	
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
		
		EditText email = findViewById(R.id.editTextTextEmailAddress);
		EditText password = findViewById(R.id.editTextTextPassword);
		Button loginBtn = findViewById(R.id.button);
		CheckBox cb1 = findViewById(R.id.cb1);
		ProgressBar progressBar = findViewById(R.id.progressBar);
		
		cb1.setOnClickListener(v -> {
			if (cb1.isChecked()) {
				Toast.makeText(this, "Saved Details", Toast.LENGTH_SHORT).show();
			} else {
				Toast.makeText(this, "Unsaved Details", Toast.LENGTH_SHORT).show();
			}
		});
		
		TextWatcher watcher = new TextWatcher() {
			@Override
			public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
			
			@Override
			public void onTextChanged(CharSequence s, int start, int before, int count) {
				loginBtn.setEnabled(
						!email.getText().toString().isEmpty()
								&& !password.getText().toString().isEmpty()
				);
			}
			
			@Override
			public void afterTextChanged(Editable s) {}
		};
		
		email.addTextChangedListener(watcher);
		password.addTextChangedListener(watcher);
		
		loginBtn.setOnClickListener(v -> {
			progressBar.setVisibility(View.VISIBLE);
			loginBtn.setEnabled(false);
			
			new Handler().postDelayed(() -> {
				progressBar.setVisibility(View.GONE);
				loginBtn.setEnabled(true);
				Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
			}, 2000);
		});
	}
}
