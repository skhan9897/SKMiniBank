<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin APK Release Control | SK Public Service Bank of India</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.1/font/bootstrap-icons.css" rel="stylesheet">
    <link rel="stylesheet" href="../assets/css/style.css">
</head>
<body class="tricolor-flag-bg min-vh-100">

    <nav class="navbar navbar-expand-lg bg-dark navbar-dark sticky-top border-bottom border-warning">
        <div class="container-fluid">
            <a class="navbar-brand fw-bold text-warning" href="dashboard.jsp">
                <i class="bi bi-bank2 me-2"></i>SKPSBI ADMIN - APP RELEASE CONTROL
            </a>
            <div class="ms-auto">
                <a href="dashboard.jsp" class="btn btn-outline-light btn-sm me-2">Admin Dashboard</a>
                <a href="../index.jsp" class="btn btn-outline-danger btn-sm">Exit Admin</a>
            </div>
        </div>
    </nav>

    <div class="container py-4">
        <div class="row g-4">

            <!-- Publish New Release Form -->
            <div class="col-lg-5">
                <div class="card p-4 border-0 shadow-sm rounded-4 bg-white">
                    <h5 class="fw-bold text-primary mb-3"><i class="bi bi-cloud-upload-fill me-2"></i>Publish New APK Release</h5>
                    <form id="publishReleaseForm">
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Version Name (e.g. 1.1.0)</label>
                            <input type="text" id="versionName" class="form-control" placeholder="1.1.0" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">Version Code (Numeric, e.g. 2)</label>
                            <input type="number" id="versionCode" class="form-control" placeholder="2" required>
                        </div>
                        <div class="mb-3">
                            <label class="form-label fw-semibold">What's New / Release Notes</label>
                            <textarea id="releaseNotes" class="form-control" rows="3" placeholder="Performance enhancements, security updates, and instant payment fixes." required></textarea>
                        </div>
                        <div class="mb-3 form-check">
                            <input type="checkbox" class="form-check-input" id="forceUpdateCheck">
                            <label class="form-check-label fw-semibold text-danger" for="forceUpdateCheck">Mandatory Force Update (Blocks outdated Android app usage until updated)</label>
                        </div>
                        <button type="submit" class="btn btn-success btn-lg w-100 fw-bold py-2"><i class="bi bi-send-check me-1"></i>Publish New Android Release</button>
                    </form>
                </div>
            </div>

            <!-- Release History Table -->
            <div class="col-lg-7">
                <div class="card p-4 border-0 shadow-sm rounded-4 bg-white">
                    <h5 class="fw-bold text-dark mb-3"><i class="bi bi-clock-history me-2"></i>Published App Release History</h5>
                    <div class="table-responsive">
                        <table class="table table-hover align-middle">
                            <thead class="table-light">
                                <tr>
                                    <th>Version</th>
                                    <th>Code</th>
                                    <th>Force Update</th>
                                    <th>SHA-256 Checksum</th>
                                    <th>Published Date</th>
                                </tr>
                            </thead>
                            <tbody id="releaseHistoryBody">
                                <tr>
                                    <td class="fw-bold text-primary">v1.0.0</td>
                                    <td>1</td>
                                    <td><span class="badge bg-secondary">Optional</span></td>
                                    <td><small class="font-monospace text-muted">E3B0C44298FC...</small></td>
                                    <td>2025-05-15</td>
                                </tr>
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>

        </div>
    </div>

    <script src="../assets/js/main.js"></script>
    <script>
        document.getElementById('publishReleaseForm').addEventListener('submit', async function(e) {
            e.preventDefault();
            const versionName = document.getElementById('versionName').value;
            const versionCode = document.getElementById('versionCode').value;
            const releaseNotes = document.getElementById('releaseNotes').value;
            const forceUpdate = document.getElementById('forceUpdateCheck').checked;

            const res = await apiFetch('/admin/app-releases/publish?versionName=' + encodeURIComponent(versionName) + '&versionCode=' + versionCode + '&releaseNotes=' + encodeURIComponent(releaseNotes) + '&forceUpdate=' + forceUpdate, 'POST');
            if (res && res.success) {
                alert('New Android App Release v' + versionName + ' Published Successfully!');
                loadReleaseHistory();
            } else {
                alert('Failed to publish release.');
            }
        });

        async function loadReleaseHistory() {
            const res = await apiFetch('/admin/app-releases/history');
            if (res && res.success && res.data) {
                const tbody = document.getElementById('releaseHistoryBody');
                tbody.innerHTML = '';
                res.data.forEach(rel => {
                    const tr = document.createElement('tr');
                    tr.innerHTML = `
                        <td class="fw-bold text-primary">v\${rel.versionName}</td>
                        <td>\${rel.versionCode}</td>
                        <td>\${rel.forceUpdate ? '<span class="badge bg-danger">MANDATORY</span>' : '<span class="badge bg-secondary">Optional</span>'}</td>
                        <td><small class="font-monospace text-muted">\${rel.sha256Checksum.substring(0, 16)}...</small></td>
                        <td>\${rel.publishedAt || 'Just Now'}</td>
                    `;
                    tbody.appendChild(tr);
                });
            }
        }
        loadReleaseHistory();
    </script>
</body>
</html>
