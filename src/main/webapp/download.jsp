<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Download Official Android App | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">

    <!-- Navigation Header -->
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
                    <li class="nav-item"><a class="nav-link" href="services.jsp">Banking Services</a></li>
                    <li class="nav-item"><a class="nav-link active" href="download.jsp">Download App</a></li>
                    <li class="nav-item ms-lg-3"><a class="btn btn-saffron" href="login.jsp">Internet Banking</a></li>
                </ul>
            </div>
        </div>
    </nav>

    <div class="container py-5">
        <div class="row align-items-center g-5">
            <div class="col-lg-6">
                <span class="badge bg-success px-3 py-2 mb-3 fw-bold"><i class="bi bi-android2 me-1"></i>OFFICIAL ANDROID APP RELEASE</span>
                <h1 class="fw-bold text-primary mb-3">Bank On The Go With Official SKPSBI Mobile App</h1>
                <p class="lead text-muted mb-4">Experience instant double-entry money transfers, RuPay virtual card management, digital passbook updates, and 24/7 account monitoring directly from your Android smartphone.</p>

                <div class="card p-4 shadow-lg border-0 rounded-4 bg-white mb-4">
                    <div class="d-flex align-items-center mb-3">
                        <div class="ashoka-chakra-badge me-3">
                            <i class="bi bi-bank2"></i>
                        </div>
                        <div>
                            <h5 class="fw-bold mb-0 tricolor-gradient-text" id="appVersionName">SK Public Service Bank of India (v1.0.0)</h5>
                            <small class="text-muted">Version Code: <span id="appVersionCode">1</span> | Target SDK: 34 (Android 14)</small>
                        </div>
                    </div>

                    <div class="p-3 bg-light rounded-3 mb-3">
                        <h6 class="fw-bold text-dark mb-1"><i class="bi bi-patch-check-fill text-success me-1"></i>SHA-256 Checksum Verification:</h6>
                        <small class="text-break font-monospace text-muted fs-8" id="sha256Hash">E3B0C44298FC1C149AFBF4C8996FB92427AE41E4649B934CA495991B7852B855</small>
                    </div>

                    <div class="p-3 bg-light rounded-3 mb-4">
                        <h6 class="fw-bold text-dark mb-1"><i class="bi bi-file-earmark-text-fill text-primary me-1"></i>What's New in This Release:</h6>
                        <p class="text-muted fs-7 mb-0" id="releaseNotes">Official Initial Release featuring Instant Fund Transfers, Account Statements, and Virtual RuPay Debit Cards.</p>
                    </div>

                    <a href="api/app/download" class="btn btn-green btn-lg py-3 fw-bold text-center"><i class="bi bi-download me-2"></i>Download Official APK (Direct Server Stream)</a>
                </div>
            </div>

            <div class="col-lg-6 text-center">
                <div class="card p-4 shadow-sm border-0 rounded-4 bg-white">
                    <h5 class="fw-bold text-primary mb-3"><i class="bi bi-qr-code-scan me-2"></i>Scan QR Code To Download</h5>
                    <img src="https://api.qrserver.com/v1/create-qr-code/?size=250x250&data=http://localhost:8081/SKPublicServiceBankOfIndia/download.jsp" alt="APK Download QR Code" class="img-fluid mx-auto my-3 p-2 border rounded-3" style="max-width: 220px;">
                    <small class="text-muted d-block">Scan with your smartphone camera to open this official download page directly on your Android device.</small>
                </div>
            </div>
        </div>
    </div>

    <script src="assets/js/main.js"></script>
    <script>
        async function loadAppRelease() {
            const res = await apiFetch('/app/latest-release');
            if (res && res.success && res.data) {
                document.getElementById('appVersionName').innerText = 'SK Public Service Bank of India (v' + res.data.versionName + ')';
                document.getElementById('appVersionCode').innerText = res.data.versionCode;
                document.getElementById('sha256Hash').innerText = res.data.sha256Checksum;
                document.getElementById('releaseNotes').innerText = res.data.releaseNotes;
            }
        }
        loadAppRelease();
    </script>
</body>
</html>
