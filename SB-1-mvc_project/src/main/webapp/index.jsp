<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Login</title>
  <style>
    :root {
      --bg: #f3f4f6;
      --card: #ffffff;
      --text: #111827;
      --muted: #6b7280;
      --border: #e5e7eb;
      --accent: #2563eb;
    }
    * { box-sizing: border-box; }
    body {
      margin: 0;
      font-family: "Segoe UI", Arial, sans-serif;
      background: linear-gradient(135deg, #eef2ff, #f8fafc);
      display: flex;
      justify-content: center;
      align-items: center;
      min-height: 100vh;
      padding: 16px;
    }
    .card {
      width: 100%;
      max-width: 420px;
      background: var(--card);
      border-radius: 20px;
      padding: 32px;
      box-shadow: 0 12px 25px rgba(0,0,0,0.08);
      border: 1px solid var(--border);
      animation: fadeIn 0.5s ease;
    }
    @keyframes fadeIn {
      from { opacity: 0; transform: translateY(10px); }
      to { opacity: 1; transform: translateY(0); }
    }
    h1 {
      margin: 0;
      font-size: 24px;
      font-weight: 700;
      text-align: center;
      color: var(--text);
    }
    p.sub {
      margin: 6px 0 24px;
      color: var(--muted);
      font-size: 14px;
      text-align: center;
    }
    label {
      display: block;
      font-size: 14px;
      margin-bottom: 6px;
      color: var(--text);
      font-weight: 500;
    }
    input, select {
      width: 100%;
      padding: 12px 14px;
      border: 1px solid var(--border);
      border-radius: 12px;
      font-size: 15px;
      outline: none;
      background: #fff;
      transition: border-color 0.2s, box-shadow 0.2s;
    }
    input:focus, select:focus {
      border-color: var(--accent);
      box-shadow: 0 0 0 3px rgba(37,99,235,0.15);
    }
    .row {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 14px;
      margin-top: 22px;
    }
    button, a.button {
      display: inline-block;
      padding: 12px 14px;
      border-radius: 12px;
      font-size: 15px;
      font-weight: 600;
      text-align: center;
      cursor: pointer;
      text-decoration: none;
      border: none;
      transition: transform 0.06s ease, background 0.15s ease;
    }
    button:active, a.button:active { transform: translateY(1px); }
    .btn-primary {
      background: var(--accent);
      color: #fff;
    }
    .btn-primary:hover { filter: brightness(0.95); }
    .btn-secondary {
      background: #f3f4f6;
      color: var(--text);
      border: 1px solid var(--border);
    }
    .btn-secondary:hover { background: #e5e7eb; }
    .hint {
      margin-top: 16px;
      font-size: 13px;
      color: var(--muted);
      text-align: center;
    }
  </style>
</head>
<body>
  <main class="card">
    <h1>Sign In</h1>
    <p class="sub">Access your account below</p>

    <form action="login" method="post">
      <label for="uName">Username</label>
      <input type="text" id="uName" name="uName" placeholder="Enter your username" required />

      <label for="uPassword">Password</label>
      <input type="password" id="uPassword" name="uPassword" placeholder="Enter your password" required />

      <label for="role">Login as</label>
      <select id="role" name="role" required>
        <option value="USER"> User</option>
        <option value="ADMIN"> Admin</option>
      </select>

      <div class="row">
        <button type="submit" class="btn-primary">Login</button>
        <a href="register.jsp" class="btn-secondary">Register</a>
      </div>

      <p class="hint">By continuing, you agree to our basic terms.</p>
    </form>
  </main>
</body>
</html>
