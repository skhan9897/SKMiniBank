<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Banking Services | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">
    <nav class="navbar navbar-expand-lg bank-header sticky-top">
        <div class="container">
            <a class="navbar-brand d-flex align-items-center" href="index.jsp">
                <i class="bi bi-bank2 text-warning fs-2 me-2"></i>
                <div>
                    <span class="d-block lh-1 fw-bold">SK PUBLIC SERVICE BANK</span>
                    <small class="fs-8 text-light font-monospace opacity-75">GOVERNMENT RECOGNIZED DIGITAL BANK</small>
                </div>
            </a>
            <div class="collapse navbar-collapse" id="navbarMain">
                <ul class="navbar-nav ms-auto mb-2 mb-lg-0 align-items-lg-center">
                    <li class="nav-item"><a class="nav-link" href="index.jsp">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="about.jsp">About Us</a></li>
                    <li class="nav-item"><a class="nav-link active" href="services.jsp">Banking Services</a></li>
                    <li class="nav-item"><a class="nav-link" href="contact.jsp">Contact Us</a></li>
                    <li class="nav-item ms-lg-3"><a class="btn btn-outline-light me-2" href="login.jsp">Internet Banking</a></li>
                    <li class="nav-item"><a class="btn btn-saffron" href="register.jsp">Open Account</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <h1 class="fw-bold mb-4 text-primary text-center">Comprehensive Banking Products</h1>
        <div class="row g-4">
            <div class="col-md-4">
                <div class="card p-4 shadow-sm border-0 h-100">
                    <h4 class="fw-bold text-success"><i class="bi bi-piggy-bank me-2"></i>Deposits</h4>
                    <ul class="list-unstyled mt-3">
                        <li><i class="bi bi-check-circle-fill text-success me-2"></i>Savings Account (3.50% p.a.)</li>
                        <li><i class="bi bi-check-circle-fill text-success me-2"></i>Fixed Deposits (Up to 7.00% p.a.)</li>
                        <li><i class="bi bi-check-circle-fill text-success me-2"></i>Recurring Deposits (Up to 6.75% p.a.)</li>
                    </ul>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card p-4 shadow-sm border-0 h-100">
                    <h4 class="fw-bold text-primary"><i class="bi bi-cash-coin me-2"></i>Loans</h4>
                    <ul class="list-unstyled mt-3">
                        <li><i class="bi bi-check-circle-fill text-primary me-2"></i>Personal Loan (10.50% p.a.)</li>
                        <li><i class="bi bi-check-circle-fill text-primary me-2"></i>Home Loan (8.45% p.a.)</li>
                        <li><i class="bi bi-check-circle-fill text-primary me-2"></i>Education & Vehicle Loans</li>
                    </ul>
                </div>
            </div>
            <div class="col-md-4">
                <div class="card p-4 shadow-sm border-0 h-100">
                    <h4 class="fw-bold text-warning"><i class="bi bi-phone me-2"></i>Digital Banking</h4>
                    <ul class="list-unstyled mt-3">
                        <li><i class="bi bi-check-circle-fill text-warning me-2"></i>Native Android Banking App</li>
                        <li><i class="bi bi-check-circle-fill text-warning me-2"></i>UPI, IMPS, NEFT & RTGS</li>
                        <li><i class="bi bi-check-circle-fill text-warning me-2"></i>Virtual RuPay Debit Cards</li>
                    </ul>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
