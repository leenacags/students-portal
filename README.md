# Students Portal API

Spring Boot REST API for user registration and JWT-based login.

## Requirements

- Java 21
- MySQL with a `login_db` database
- A locally rotated MySQL password configured as `DB_PASSWORD`
- A Base64-encoded JWT signing key of at least 32 bytes configured as `JWT_SECRET`

`.env.example` documents the required variables; Spring Boot does not load that template automatically. Set the variables in your operating system or launch terminal. Never commit actual credentials.

### PowerShell setup for the current terminal

Enter the database password at the secure prompt:

```powershell
$secure = Read-Host "Database password" -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)
} finally {
    [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr)
}

$bytes = New-Object byte[] 32
$rng = [System.Security.Cryptography.RandomNumberGenerator]::Create()
$rng.GetBytes($bytes)
$env:JWT_SECRET = [Convert]::ToBase64String($bytes)
```

Keep the same terminal open while running the application or tests so these environment variables are available.

## Run

```powershell
.\mvnw.cmd spring-boot:run
```

The API listens on port `8081`.

## Authentication endpoints

- `POST /api/auth/register` — create an account with JSON fields `name`, `email`, and `password`.
- `POST /api/auth/login` — authenticate with `email` and `password`; the response includes a JWT.

Send the token to protected API routes in the `Authorization: Bearer <token>` header.

## Test

```powershell
.\mvnw.cmd -q clean test
```
