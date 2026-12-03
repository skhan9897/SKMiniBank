<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>About Us | SK Public Service Bank of India</title>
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
                    <li class="nav-item"><a class="nav-link active" href="about.jsp">About Us</a></li>
                    <li class="nav-item"><a class="nav-link" href="services.jsp">Banking Services</a></li>
                    <li class="nav-item"><a class="nav-link" href="contact.jsp">Contact Us</a></li>
                    <li class="nav-item ms-lg-3"><a class="btn btn-outline-light me-2" href="login.jsp">Internet Banking</a></li>
                    <li class="nav-item"><a class="btn btn-saffron" href="register.jsp">Open Account</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <h1 class="fw-bold mb-4 text-primary">About SK Public Service Bank of India</h1>
        <p class="lead">SK Public Service Bank of India is a premier digital banking institution engineered with modern transaction security, double-entry accounting ledger guarantees, and real-time multi-channel access across Web and Android applications.</p>

        <div class="row g-4 my-4">
            <div class="col-md-6">
                <div class="card p-4 shadow-sm border-0 h-100">
                    <h4 class="fw-bold text-success"><i class="bi bi-eye-fill me-2"></i>Our Vision</h4>
                    <p>To provide accessible, transparent, and ultra-secure banking infrastructure to citizens across urban and rural India, bridging digital divides through innovative financial technology.</p>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card p-4 shadow-sm border-0 h-100">
                    <h4 class="fw-bold text-primary"><i class="bi bi-shield-lock-fill me-2"></i>Our Security Commitment</h4>
                    <p>Every rupee held and transferred in our bank is managed strictly via atomic database transactions, BCrypt cryptographic password protection, and dual-authorization administrative maker-checker controls.</p>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
