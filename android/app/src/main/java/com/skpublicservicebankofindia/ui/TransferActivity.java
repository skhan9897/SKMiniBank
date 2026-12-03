package com.skpublicservicebankofindia.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.skpublicservicebankofindia.R;
import com.skpublicservicebankofindia.api.ApiClient;
import com.skpublicservicebankofindia.dto.ApiResponse;
import com.skpublicservicebankofindia.dto.TransferRequest;
import com.skpublicservicebankofindia.model.Transaction;
import com.skpublicservicebankofindia.util.SessionManager;

import java.math.BigDecimal;
import java.util.UUID;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class TransferActivity extends AppCompatActivity {

    private EditText etToAccount, etAmount;
    private Button btnConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transfer);

        etToAccount = findViewById(R.id.etToAccount);
        etAmount = findViewById(R.id.etAmount);
        btnConfirm = findViewById(R.id.btnConfirm);

        btnConfirm.setOnClickListener(v -> executeTransfer());
    }

    private void executeTransfer() {
        String toAcc = etToAccount.getText().toString().trim();
        String amtStr = etAmount.getText().toString().trim();

        if (toAcc.isEmpty() || amtStr.isEmpty()) {
            Toast.makeText(this, "Please fill in recipient account and amount.", Toast.LENGTH_SHORT).show();
            return;
        }

        TransferRequest req = new TransferRequest();
        req.setFromAccountNumber("1000000001");
        req.setToAccountNumber(toAcc);
        req.setAmount(new BigDecimal(amtStr));
        req.setPaymentMode("INTERNAL");
        req.setIdempotencyKey(UUID.randomUUID().toString());

        SessionManager session = new SessionManager(this);
        String token = "Bearer " + session.fetchAuthToken();

        ApiClient.getApiService().executeTransfer(token, req).enqueue(new Callback<ApiResponse<Transaction>>() {
            @Override
            public void onResponse(Call<ApiResponse<Transaction>> call, Response<ApiResponse<Transaction>> response) {
                if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                    Toast.makeText(TransferActivity.this, "Transfer Successful! Ref: " + response.body().getData().getTransactionRef(), Toast.LENGTH_LONG).show();
                    finish();
                } else {
                    Toast.makeText(TransferActivity.this, "Transfer Failed.", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onFailure(Call<ApiResponse<Transaction>> call, Throwable t) {
                Toast.makeText(TransferActivity.this, "Connection Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
