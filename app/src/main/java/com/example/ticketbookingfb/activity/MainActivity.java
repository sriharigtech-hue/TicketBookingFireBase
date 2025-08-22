package com.example.ticketbookingfb.activity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import androidx.annotation.NonNull;

import com.example.ticketbookingfb.R;
import com.example.ticketbookingfb.databinding.ActivityMainBinding;
import com.example.ticketbookingfb.model.Location;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends BaseActivity {

    private ActivityMainBinding binding;
    private int adultPassenger = 1, childPassenger = 1;
    private SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
    private Calendar calendar = Calendar.getInstance();


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        initLocations();
        initPassengers();
        initClassSeat();
        initDatePickup();
        setVariable();
    }

    private void setVariable() {
        binding.searchBtn.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, SearchActivity.class);
            intent.putExtra("from", ((Location) binding.fromSp.getSelectedItem()).getName());
            intent.putExtra("to", ((Location) binding.toSp.getSelectedItem()).getName());
            intent.putExtra("date", binding.departureDateTxt.getText().toString());
            intent.putExtra("numPassenger", adultPassenger + childPassenger);
            startActivity(intent);


        });
    }

    private void initDatePickup() {
        Calendar calenderToday = Calendar.getInstance();
        String currentDate = dateFormat.format(calenderToday.getTime());
        binding.departureDateTxt.setText(currentDate);

        Calendar calenderTomorrow = Calendar.getInstance();
        calenderTomorrow.add(Calendar.DAY_OF_YEAR, 1);
        String tomorrowDate = dateFormat.format(calenderTomorrow.getTime());
        binding.returnDateTxt.setText(tomorrowDate);


        binding.departureDateTxt.setOnClickListener(view -> showDatePickerDialog(binding.departureDateTxt));
        binding.returnDateTxt.setOnClickListener(view -> showDatePickerDialog(binding.returnDateTxt));


    }

    private void initClassSeat() {
        binding.progressBarClass.setVisibility(View.VISIBLE);
        ArrayList<String> list = new ArrayList<>();
        list.add("Economy class");
        list.add("Business class");
        list.add("First class");
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(MainActivity.this, R.layout.sp_item, list);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        binding.classSp.setAdapter(adapter);
        binding.progressBarClass.setVisibility(View.GONE);


    }

    private void initPassengers() {
        binding.plusAdultBtn.setOnClickListener(view -> {

            adultPassenger++;
            binding.AdultTxt.setText(adultPassenger + " Adult");
        });

        binding.minusAdultBtn.setOnClickListener(view -> {
            if (adultPassenger > 1) {
                adultPassenger--;
                binding.AdultTxt.setText(adultPassenger + " Adult");

            }

        });
        binding.plusChildBtn.setOnClickListener(view -> {
            childPassenger++;
            binding.ChildTxt.setText(childPassenger + " Child");
        });
        binding.minusChildBtn.setOnClickListener(view -> {
            if (childPassenger > 0) {
                childPassenger--;
                binding.ChildTxt.setText(childPassenger + " Child");

            }

        });

    }

    private void initLocations() {
        binding.progressBarFrom.setVisibility(View.VISIBLE);
        binding.progressBarTo.setVisibility(View.VISIBLE);
        FirebaseDatabase database = FirebaseDatabase.getInstance();
        DatabaseReference myRef = database.getReference("Locations");
        ArrayList<Location> list = new ArrayList<>();

        myRef.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if (snapshot.exists()) {
                    for (DataSnapshot issue : snapshot.getChildren()) {
                        list.add(issue.getValue(Location.class));
                    }

                    ArrayAdapter<Location> adapter =
                            new ArrayAdapter<>(MainActivity.this, R.layout.sp_item, list);
                    adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

                    binding.fromSp.setAdapter(adapter);
                    binding.toSp.setAdapter(adapter);
                    binding.fromSp.setSelection(1);

                    binding.progressBarFrom.setVisibility(View.GONE);
                    binding.progressBarTo.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                // Handle error if needed
            }
        });
    }

    private void showDatePickerDialog(TextView textView) {
        int year = calendar.get(Calendar.YEAR);
        int month = calendar.get(Calendar.MONTH);
        int day = calendar.get(Calendar.DAY_OF_MONTH);
        DatePickerDialog datePickerDialog = new DatePickerDialog(this, (view, selectedYear, selectedMonth, selectedDay) -> {

            calendar.set(selectedYear, selectedMonth, selectedDay);
            String date = dateFormat.format(calendar.getTime());
            textView.setText(date);

        }, year, month, day);
        datePickerDialog.show();

    }

}

