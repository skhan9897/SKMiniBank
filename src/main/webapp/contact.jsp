<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Contact Us | SK Public Service Bank of India</title>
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
                </div>
            </a>
            <div class="collapse navbar-collapse" id="navbarMain">
                <ul class="navbar-nav ms-auto mb-2 mb-lg-0 align-items-lg-center">
                    <li class="nav-item"><a class="nav-link" href="index.jsp">Home</a></li>
                    <li class="nav-item"><a class="nav-link" href="about.jsp">About Us</a></li>
                    <li class="nav-item"><a class="nav-link" href="services.jsp">Banking Services</a></li>
                    <li class="nav-item"><a class="nav-link active" href="contact.jsp">Contact Us</a></li>
                    <li class="nav-item ms-lg-3"><a class="btn btn-outline-light me-2" href="login.jsp">Internet Banking</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <div class="row g-4">
            <div class="col-md-6">
                <h2 class="fw-bold text-primary mb-3">Customer Support & Helpline</h2>
                <p>Reach out to our customer care team 24/7 for account queries, transaction status updates, or card blocking support.</p>
                <div class="card p-3 mb-3 border-0 shadow-sm">
                    <h5><i class="bi bi-telephone-fill text-success me-2"></i>Toll-Free Helpline</h5>
                    <p class="mb-0 fw-bold fs-5">1800-11-2233</p>
                </div>
                <div class="card p-3 mb-3 border-0 shadow-sm">
                    <h5><i class="bi bi-envelope-fill text-primary me-2"></i>Email Support</h5>
                    <p class="mb-0 fw-bold">support@skpublicservicebankofindia.com</p>
                </div>
            </div>
            <div class="col-md-6">
                <div class="card p-4 shadow-sm border-0">
                    <h4 class="fw-bold mb-3">Send Us a Message</h4>
                    <form onsubmit="event.preventDefault(); alert('Thank you for contacting SK Public Service Bank of India. Our support representative will respond shortly.');">
                        <div class="mb-3">
                            <label class="form-label">Full Name</label>
                            <input type="text" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Email Address</label>
                            <input type="email" class="form-control" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label">Subject / Query</label>
                            <textarea class="form-control" rows="3" required></textarea>
                        </div>
                        <button type="submit" class="btn btn-green w-100">Submit Query</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
