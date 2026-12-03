<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Portal Login | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="../assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">

    <div class="container py-5">
        <div class="row justify-content-center">
            <div class="col-md-5">
                <div class="text-center mb-4">
                    <i class="bi bi-shield-lock-fill text-warning display-3"></i>
                    <h3 class="fw-bold mt-2 text-warning">BANK ADMIN CONTROL PANEL</h3>
                    <p class="text-muted">SK Public Service Bank of India Administrative Authorization</p>
                </div>
                <div class="card p-4 shadow-lg border-0 rounded-4 text-dark bg-white">
                    <form onsubmit="event.preventDefault(); window.location.href='dashboard.jsp';">
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Admin ID / Employee Code</label>
                            <input type="text" class="form-control form-control-lg" value="admin" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Password</label>
                            <input type="password" class="form-control form-control-lg" value="Admin@123" required>
                        </div>
                        <button type="submit" class="btn btn-warning btn-lg w-100 py-2 fw-bold"><i class="bi bi-box-arrow-in-right me-1"></i>Access Admin Panel</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
