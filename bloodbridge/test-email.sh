#!/bin/bash

# BloodBridge Email System Test Script
# This script tests the email notification system

echo "🩸 BloodBridge Email System Test"
echo "================================"

# Base URL
BASE_URL="http://localhost:8080"

# Test email (replace with your email)
TEST_EMAIL="your_email@example.com"

echo ""
echo "1. Testing Blood Request Email..."
echo "Sending test blood request email to: $TEST_EMAIL"

RESPONSE=$(curl -s -X POST "$BASE_URL/api/test/send-test-email?donorEmail=$TEST_EMAIL")

if [[ $RESPONSE == *"successfully"* ]]; then
    echo "✅ Blood request email test: SUCCESS"
    echo "Response: $RESPONSE"
else
    echo "❌ Blood request email test: FAILED"
    echo "Response: $RESPONSE"
fi

echo ""
echo "2. Testing Welcome Email..."
echo "Sending test welcome email to: $TEST_EMAIL"

RESPONSE2=$(curl -s -X POST "$BASE_URL/api/test/send-welcome-email?donorEmail=$TEST_EMAIL")

if [[ $RESPONSE2 == *"successfully"* ]]; then
    echo "✅ Welcome email test: SUCCESS"
    echo "Response: $RESPONSE2"
else
    echo "❌ Welcome email test: FAILED"
    echo "Response: $RESPONSE2"
fi

echo ""
echo "3. Testing Search with Email Notification..."
echo "Testing the main search functionality..."

SEARCH_DATA='{
  "name": "Test Requester",
  "email": "test@example.com",
  "phone": "123-456-7890",
  "location": "Test City",
  "bloodGroup": "O+"
}'

RESPONSE3=$(curl -s -X POST "$BASE_URL/api/needy/search-donors" \
  -H "Content-Type: application/json" \
  -d "$SEARCH_DATA")

if [[ $RESPONSE3 == *"[]"* ]] || [[ $RESPONSE3 == *"["* ]]; then
    echo "✅ Search with notification test: SUCCESS"
    echo "Response: $RESPONSE3"
else
    echo "❌ Search with notification test: FAILED"
    echo "Response: $RESPONSE3"
fi

echo ""
echo "================================"
echo "Test completed!"
echo ""
echo "📧 Check your email inbox for the test emails."
echo "If you don't see them, check your spam folder."
echo ""
echo "To run this test with your email:"
echo "1. Replace 'your_email@example.com' with your actual email"
echo "2. Make sure the backend is running on port 8080"
echo "3. Run: bash test-email.sh"




