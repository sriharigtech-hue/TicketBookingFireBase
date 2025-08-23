package com.example.ticketbookingfb.activity;

import android.os.Bundle;
import android.util.Log;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.example.ticketbookingfb.R;
import com.example.ticketbookingfb.databinding.ActivityTicketDetailBinding;
import com.example.ticketbookingfb.model.Flight;

public class TicketDetailActivity extends BaseActivity {
    private ActivityTicketDetailBinding binding;
    private Flight flight;


    @Override
    protected void onCreate(Bundle savedInstanceState) {



        super.onCreate(savedInstanceState);
        binding = ActivityTicketDetailBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        getIntentExtra();
        setVariable();


    }

    private void setVariable() {
        binding.backBtn.setOnClickListener(v -> finish());
        Log.d("yjrbvgrvefcehngfsdafvc", "flight: " + flight.getNumberSeat());
        binding.fromTxt.setText(flight.getFrom());
        binding.toTxt.setText(flight.getTo());
        binding.fromShortTxt.setText(flight.getFrom());
        binding.toShortTxt.setText(flight.getTo());
        binding.dateTxt.setText(flight.getDate());
        binding.timeTxt.setText(flight.getTime());
        binding.fromSmallTxt.setText(flight.getFrom());
        binding.toSmallTxt.setText(flight.getTo());
        binding.classTxt.setText(flight.getClassSeat());
        binding.seatsTxt.setText(flight.getNumberSeat().toString());
        binding.airlinesTxt.setText(flight.getAirlineName());
        binding.priceTxt.setText("$"+flight.getPrice());
        binding.arrivalTxt.setText(flight.getArriveTime());

        Glide.with(TicketDetailActivity.this)
                .load(flight.getAirlineLogo()).into(binding.logo);


    }

    private void getIntentExtra() {
        flight = (Flight) getIntent().getSerializableExtra("flight");

    }
}