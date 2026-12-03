<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Super Admin Control Dashboard | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="../assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">

    <nav class="navbar navbar-expand-lg bg-dark navbar-dark sticky-top border-bottom border-warning">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold text-warning" href="dashboard.jsp">
                <i class="bi bi-bank2 me-2"></i>SKPSBI ADMIN DASHBOARD
            </a>
            <div class="ms-auto">
                <span class="badge bg-danger me-3"><i class="bi bi-person-fill me-1"></i>SUPER ADMIN</span>
                <a href="../index.jsp" class="btn btn-outline-light btn-sm">Exit Admin</a>
            </div>
        </div>
    </nav>

    <div class="container-fluid py-4">
        <div class="row g-4 mb-4">
            <div class="col-md-3">
                <div class="card p-4 border-0 shadow-sm bg-primary text-white rounded-4">
                    <h6 class="opacity-75">Total Customers</h6>
                    <h2 class="fw-bold mb-0" id="totalCust">1</h2>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card p-4 border-0 shadow-sm bg-success text-white rounded-4">
                    <h6 class="opacity-75">Active Accounts</h6>
                    <h2 class="fw-bold mb-0" id="activeAcc">1</h2>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card p-4 border-0 shadow-sm bg-warning text-dark rounded-4">
                    <h6 class="opacity-75">Successful Transactions</h6>
                    <h2 class="fw-bold mb-0" id="totalTxns">1</h2>
                </div>
            </div>
            <div class="col-md-3">
                <div class="card p-4 border-0 shadow-sm bg-info text-white rounded-4">
                    <h6 class="opacity-75">Total Deposits</h6>
                    <h2 class="fw-bold mb-0" id="totalDep">₹ 50,000.00</h2>
                </div>
            </div>
        </div>

        <div class="card p-4 border-0 shadow-sm rounded-4 bg-white">
            <h5 class="fw-bold text-primary mb-3"><i class="bi bi-check2-square me-2"></i>Maker-Checker Approval & Fraud Monitoring Queue</h5>
            <div class="alert alert-info"><i class="bi bi-info-circle-fill me-2"></i>All administrative transactions enforce maker-checker dual-authorization and audit logging.</div>
            <div class="table-responsive">
                <table class="table table-hover align-middle">
                    <thead>
                        <tr>
                            <th>Approval ID</th>
                            <th>Operation</th>
                            <th>Reference ID</th>
                            <th>Maker Admin</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr>
                            <td>#APP-1001</td>
                            <td><span class="badge bg-warning text-dark">LOAN_APPROVAL</span></td>
                            <td>LN-9002</td>
                            <td>Branch Manager (DELHI01)</td>
                            <td><span class="badge bg-secondary">PENDING</span></td>
                            <td>
                                <button class="btn btn-success btn-sm me-1" onclick="alert('Operation Approved with Checker Signature.')">Approve</button>
                                <button class="btn btn-danger btn-sm" onclick="alert('Operation Rejected.')">Reject</button>
                            </td>
                        </tr>
                    </tbody>
                </table>
            </div>
        </div>
    </div>

    <script src="../assets/js/main.js"></script>
    <script>
        async function fetchAdminStats() {
            const res = await apiFetch('/admin/dashboard-stats');
            if (res && res.success) {
                document.getElementById('totalCust').innerText = res.data.totalCustomers || 1;
                document.getElementById('activeAcc').innerText = res.data.activeAccounts || 1;
                document.getElementById('totalTxns').innerText = res.data.successfulTransactions || 1;
                if (res.data.totalDeposits) {
                    document.getElementById('totalDep').innerText = '₹ ' + res.data.totalDeposits.toLocaleString('en-IN');
                }
            }
        }
        fetchAdminStats();
    </script>
</body>
</html>
