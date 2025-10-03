package com.example.sample;

import android.os.Bundle;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.Dialog;
import android.view.Menu;
import android.view.View.OnClickListener;
import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
@SuppressLint("CutPasteId") 
public class MainActivity extends Activity {
	EditText editTextUserName, editTextPassword, editTextConfirmPassword;
	Button btnCreateAccount;
	Context context = this;
	LoginDataBaseAdapter loginDataBaseAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        loginDataBaseAdapter = new LoginDataBaseAdapter(this);
		loginDataBaseAdapter = loginDataBaseAdapter.open();
		editTextUserName = (EditText) findViewById(R.id.editTextUserNameToLogin);
		editTextPassword = (EditText) findViewById(R.id.editTextPasswordToLogin);
		
		btnCreateAccount = (Button) findViewById(R.id.buttonSignIn);
		btnCreateAccount.setOnClickListener(new OnClickListener() {

			public void onClick(View v) {
				final Dialog dialog = new Dialog(MainActivity.this);
				dialog.setContentView(R.layout.activity_main);
				dialog.setTitle("Login");
				String userName = editTextUserName.getText().toString();
				String password = editTextPassword.getText().toString();
				String storedPassword = loginDataBaseAdapter.getSinlgeEntry(userName);
				if (password.equals(storedPassword)) {
					Toast.makeText(MainActivity.this,
							"Congrats: Login Successfull", Toast.LENGTH_LONG)
							.show();
					dialog.dismiss();
					
				} else {
					Toast.makeText(MainActivity.this,
							"User Name or Password does not match",
							Toast.LENGTH_LONG).show();				}
			}
		});
    }


    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
    @Override
	protected void onDestroy() {
		// TODO Auto-generated method stub
		super.onDestroy();

		loginDataBaseAdapter.close();
	}
    
}
