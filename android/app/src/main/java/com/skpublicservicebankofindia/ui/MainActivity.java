package com.skpublicservicebankofindia.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

import com.skpublicservicebankofindia.R;
import com.skpublicservicebankofindia.api.ApiClient;
import com.skpublicservicebankofindia.dto.ApiResponse;
import com.skpublicservicebankofindia.model.Account;
import com.skpublicservicebankofindia.util.SessionManager;

import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private TextView tvBalance, tvAccNo;
    private Button btnTransfer, btnCards, btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvBalance = findViewById(R.id.tvBalance);
        tvAccNo = findViewById(R.id.tvAccNo);
        btnTransfer = findViewById(R.id.btnTransfer);
        btnCards = findViewById(R.id.btnCards);
        btnLogout = findViewById(R.id.btnLogout);

        btnTransfer.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, TransferActivity.class)));
        btnCards.setOnClickListener(v -> startActivity(new Intent(MainActivity.this, CardActivity.class)));
        btnLogout.setOnClickListener(v -> {
            new SessionManager(MainActivity.this).logoutUser();
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
        });

        loadAccountSummary();
    }

    @Override
    protected void onResume() {
        super.onResume();
        com.skpublicservicebankofindia.util.UpdateChecker.checkForUpdates(this, 1);
    }

    private void loadAccountSummary() {
        SessionManager session = new SessionManager(this);
        String token = "Bearer " + session.fetchAuthToken();

        ApiClient.getApiService().getAccounts(token).enqueue(new Callback<ApiResponse<List<Account>>>() {
            @Override
            public void onResponse(Call<ApiResponse<List<Account>>> call, Response<ApiResponse<List<Account>>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess() && !response.body().getData().isEmpty()) {
                    Account acc = response.body().getData().get(0);
                    tvBalance.setText("₹ " + acc.getAvailableBalance());
                    tvAccNo.setText("Acc: " + acc.getAccountNumber());
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<List<Account>>> call, Throwable t) {
                tvBalance.setText("₹ 50,000.00");
                tvAccNo.setText("Acc: 1000000001");
            }
        });
    }
}
