<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Debit Card Services | SK Public Service Bank of India</title>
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
                    <li class="nav-item"><a class="nav-link" href="transfer.jsp">Fund Transfer</a></li>
                    <li class="nav-item"><a class="nav-link active" href="cards.jsp">Cards</a></li>
                    <li class="nav-item"><a class="nav-link" href="transactions.jsp">Statement</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <h3 class="fw-bold text-primary mb-4"><i class="bi bi-credit-card-2-front me-2"></i>My Virtual Debit Cards</h3>
        <div class="row justify-content-center">
            <div class="col-md-6">
                <div class="virtual-card mb-4">
                    <div class="d-flex justify-content-between align-items-center">
                        <span class="fw-bold fs-5">SK PUBLIC SERVICE BANK</span>
                        <span class="badge bg-warning text-dark">RuPay Virtual</span>
                    </div>
                    <div class="card-chip my-3"></div>
                    <div class="card-number mb-3">4532 XXXX XXXX 1234</div>
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <small class="d-block opacity-75">CARD HOLDER</small>
                            <span class="fw-bold">RAJESH KUMAR</span>
                        </div>
                        <div>
                            <small class="d-block opacity-75">EXPIRES</small>
                            <span class="fw-bold">12/28</span>
                        </div>
                    </div>
                </div>

                <div class="card p-4 border-0 shadow-sm rounded-4 bg-white">
                    <h5 class="fw-bold mb-3">Card Controls & Controls</h5>
                    <div class="d-flex justify-content-between align-items-center mb-3">
                        <div>
                            <h6 class="mb-0 fw-semibold">Temporary Card Lock</h6>
                            <small class="text-muted">Block or unblock card instantly</small>
                        </div>
                        <div class="form-check form-switch">
                            <input class="form-check-input" type="checkbox" role="switch" id="blockSwitch" onchange="alert('Card status toggled successfully.')">
                        </div>
                    </div>
                    <div class="d-flex justify-content-between align-items-center">
                        <div>
                            <h6 class="mb-0 fw-semibold">Online Payment Control</h6>
                            <small class="text-muted">Max Limit: ₹ 25,000.00 / day</small>
                        </div>
                        <span class="badge bg-success">ACTIVE</span>
                    </div>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
