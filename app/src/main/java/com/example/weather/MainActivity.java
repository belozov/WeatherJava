package com.example.weather;


import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.example.weather.factory.UpdateStrategyFactory;
import com.example.weather.model.WeatherData;
import com.example.weather.observer.WeatherObserver;
import com.example.weather.observer.WeatherStation;
import com.example.weather.strategy.UpdateStrategy;
import com.example.weather.strategy.ManualUpdateStrategy;


public class MainActivity extends AppCompatActivity implements WeatherObserver {

    private final WeatherStation station = new WeatherStation();
    private TextView tvCity, tvTemp, tvHumidity, tvCondition;
    private Spinner spinnerStrategy;
    private LinearLayout manualForm;
    private EditText etCity, etTemp, etHumidity, etCondition;
    private Button btnManualUpdate, btnRandomUpdate, btnApiUpdate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvCity = findViewById(R.id.tvCity);
        tvTemp = findViewById(R.id.tvTemp);
        tvHumidity = findViewById(R.id.tvHumidity);
        tvCondition = findViewById(R.id.tvCondition);

        spinnerStrategy = findViewById(R.id.spinnerStrategy);
        manualForm = findViewById(R.id.manualForm);
        etCity = findViewById(R.id.etCity);
        etTemp = findViewById(R.id.etTemp);
        etHumidity = findViewById(R.id.etHumidity);
        etCondition = findViewById(R.id.etCondition);

        btnManualUpdate = findViewById(R.id.btnManualUpdate);
        btnRandomUpdate = findViewById(R.id.btnRandomUpdate);
        btnApiUpdate = findViewById(R.id.btnApiUpdate);

        // register observer
        station.registerObserver(this);

        // spinner setup
        String[] options = {"RANDOM", "API", "MANUAL"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, options);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStrategy.setAdapter(adapter);

        spinnerStrategy.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                String type = options[position];
                if ("MANUAL".equals(type)) {
                    manualForm.setVisibility(View.VISIBLE);
                } else {
                    manualForm.setVisibility(View.GONE);
                }
                UpdateStrategy strategy = UpdateStrategyFactory.createStrategy(type);
                station.setStrategy(strategy);
                station.updateWeather();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });

        btnRandomUpdate.setOnClickListener(v -> {
            UpdateStrategy strategy = UpdateStrategyFactory.createStrategy("RANDOM");
            station.setStrategy(strategy);
            station.updateWeather();
        });

        btnApiUpdate.setOnClickListener(v -> {
            UpdateStrategy strategy = UpdateStrategyFactory.createStrategy("API");
            station.setStrategy(strategy);
            station.updateWeather();
        });

        btnManualUpdate.setOnClickListener(v -> {
            String city = etCity.getText().toString();
            double temp = parseDoubleSafe(etTemp.getText().toString());
            double hum = parseDoubleSafe(etHumidity.getText().toString());
            String cond = etCondition.getText().toString();
            WeatherData data = new WeatherData(temp, hum, cond, city);
            UpdateStrategy strategy = new ManualUpdateStrategy(data);
            station.setStrategy(strategy);
            station.updateWeather();
        });
    }

    private double parseDoubleSafe(String s) {
        try {
            return Double.parseDouble(s);
        } catch (Exception e) {
            return 0.0;
        }
    }

    @Override
    public void onWeatherUpdated(final WeatherData data) {
        runOnUiThread(() -> {
            tvCity.setText("City: " + data.getCity());
            tvTemp.setText(String.format("Temperature: %.2f°C", data.getTemperature()));
            tvHumidity.setText(String.format("Humidity: %.2f%%", data.getHumidity()));
            tvCondition.setText("Condition: " + data.getCondition());
        });
    }
}
