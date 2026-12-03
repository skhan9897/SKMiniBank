<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Fund Transfer | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="../assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">

    <nav class="navbar navbar-expand-lg bank-header sticky-top">
        <div class="container">
            <a class="navbar-brand d-flex align-items-center" href="dashboard.jsp">
                <i class="bi bi-bank2 text-warning fs-2 me-2"></i>
                <div>
                    <span class="d-block lh-1 fw-bold">SK PUBLIC SERVICE BANK</span>
                </div>
            </a>
            <div class="collapse navbar-collapse" id="dashNav">
                <ul class="navbar-nav ms-auto">
                    <li class="nav-item"><a class="nav-link" href="dashboard.jsp">Dashboard</a></li>
                    <li class="nav-item"><a class="nav-link active" href="transfer.jsp">Fund Transfer</a></li>
                    <li class="nav-item"><a class="nav-link" href="cards.jsp">Cards</a></li>
                    <li class="nav-item"><a class="nav-link" href="transactions.jsp">Statement</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="card p-4 shadow-lg border-0 rounded-4 bg-white">
                    <h4 class="fw-bold text-primary mb-4"><i class="bi bi-send-fill me-2"></i>Instant Fund Transfer</h4>

                    <div id="globalAlert" class="alert alert-danger d-none" role="alert"></div>

                    <form id="transferForm">
                        <div class="mb-3">
                            <label class="form-label fw-semibold">From Account</label>
                            <select id="fromAccount" class="form-select form-select-lg">
                                <option value="1000000001">1000000001 - Savings Account (₹ 50,000.00)</option>
                            </select>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Beneficiary Account Number</label>
                            <input type="text" id="toAccount" class="form-control form-control-lg" placeholder="Enter recipient account number" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">IFSC Code (Internal: SKPB0000001)</label>
                            <input type="text" id="ifscCode" class="form-control form-control-lg" value="SKPB0000001" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Transfer Amount (₹)</label>
                            <input type="number" id="amount" class="form-control form-control-lg" min="1" step="0.01" placeholder="1000.00" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Payment Mode</label>
                            <select id="paymentMode" class="form-select form-select-lg">
                                <option value="INTERNAL">Internal Bank Transfer</option>
                                <option value="UPI">UPI Sandbox</option>
                                <option value="IMPS">IMPS Immediate Transfer</option>
                            </select>
                        </div>
                        <button type="submit" class="btn btn-saffron btn-lg w-100 py-2 fw-bold mt-2"><i class="bi bi-shield-check me-1"></i>Confirm & Transfer Funds</button>
                    </form>
                </div>
            </div>
        </div>
    </div>

    <script src="../assets/js/main.js"></script>
    <script>
        document.getElementById('transferForm').addEventListener('submit', async function(e) {
            e.preventDefault();
            const fromAccountNumber = document.getElementById('fromAccount').value;
            const toAccountNumber = document.getElementById('toAccount').value;
            const amount = parseFloat(document.getElementById('amount').value);
            const paymentMode = document.getElementById('paymentMode').value;

            const res = await apiFetch('/transactions/transfer', 'POST', {
                fromAccountNumber,
                toAccountNumber,
                amount,
                paymentMode,
                idempotencyKey: 'IDEM-' + Date.now()
            });

            if (res && res.success) {
                alert('Transfer Successful! Ref ID: ' + res.data.transactionRef);
                window.location.href = 'dashboard.jsp';
            } else {
                showAlert(res ? res.message : 'Transfer failed.');
            }
        });
    </script>
</body>
</html>
