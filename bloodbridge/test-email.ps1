# BloodBridge Email System Test Script (PowerShell)
# This script tests the email notification system

Write-Host "🩸 BloodBridge Email System Test" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

# Base URL
$BASE_URL = "http://localhost:8080"

# Test email (replace with your email)
$TEST_EMAIL = "your_email@example.com"

Write-Host ""
Write-Host "1. Testing Blood Request Email..." -ForegroundColor Yellow
Write-Host "Sending test blood request email to: $TEST_EMAIL"

try {
    $response = Invoke-RestMethod -Uri "$BASE_URL/api/test/send-test-email?donorEmail=$TEST_EMAIL" -Method POST
    if ($response -like "*successfully*") {
        Write-Host "✅ Blood request email test: SUCCESS" -ForegroundColor Green
        Write-Host "Response: $response"
    } else {
        Write-Host "❌ Blood request email test: FAILED" -ForegroundColor Red
        Write-Host "Response: $response"
    }
} catch {
    Write-Host "❌ Blood request email test: FAILED" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)"
}

Write-Host ""
Write-Host "2. Testing Welcome Email..." -ForegroundColor Yellow
Write-Host "Sending test welcome email to: $TEST_EMAIL"

try {
    $response2 = Invoke-RestMethod -Uri "$BASE_URL/api/test/send-welcome-email?donorEmail=$TEST_EMAIL" -Method POST
    if ($response2 -like "*successfully*") {
        Write-Host "✅ Welcome email test: SUCCESS" -ForegroundColor Green
        Write-Host "Response: $response2"
    } else {
        Write-Host "❌ Welcome email test: FAILED" -ForegroundColor Red
        Write-Host "Response: $response2"
    }
} catch {
    Write-Host "❌ Welcome email test: FAILED" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)"
}

Write-Host ""
Write-Host "3. Testing Search with Email Notification..." -ForegroundColor Yellow
Write-Host "Testing the main search functionality..."

$searchData = @{
    name = "Test Requester"
    email = "test@example.com"
    phone = "123-456-7890"
    location = "Test City"
    bloodGroup = "O+"
} | ConvertTo-Json

try {
    $response3 = Invoke-RestMethod -Uri "$BASE_URL/api/needy/search-donors" -Method POST -Body $searchData -ContentType "application/json"
    Write-Host "✅ Search with notification test: SUCCESS" -ForegroundColor Green
    Write-Host "Response: $($response3 | ConvertTo-Json -Compress)"
} catch {
    Write-Host "❌ Search with notification test: FAILED" -ForegroundColor Red
    Write-Host "Error: $($_.Exception.Message)"
}

Write-Host ""
Write-Host "================================" -ForegroundColor Cyan
Write-Host "Test completed!" -ForegroundColor Green
Write-Host ""
Write-Host "📧 Check your email inbox for the test emails." -ForegroundColor Yellow
Write-Host "If you don't see them, check your spam folder." -ForegroundColor Yellow
Write-Host ""
Write-Host "To run this test with your email:" -ForegroundColor Cyan
Write-Host "1. Replace 'your_email@example.com' with your actual email" -ForegroundColor White
Write-Host "2. Make sure the backend is running on port 8080" -ForegroundColor White
Write-Host "3. Run: .\test-email.ps1" -ForegroundColor White




