$base="http://localhost:8080"
$login=Invoke-RestMethod "$base/api/auth/login" -Method Post -ContentType "application/json" -Body '{"username":"user","password":"user123"}'
$token=$login.token
$headers=@{Authorization="Bearer $token"}

Write-Host "JWT login successful"
Write-Host "Books:"
Invoke-RestMethod "$base/api/books" -Headers $headers | Format-Table id,title,author,availableCopies

Write-Host "Borrowing book 1:"
$borrow=Invoke-RestMethod "$base/api/borrow/1?username=user" -Method Post -Headers $headers
$borrow | Format-List

Write-Host "My loans:"
Invoke-RestMethod "$base/api/borrow/my?username=user" -Headers $headers | Format-Table id,bookId,status,dueDate

Write-Host "Returning the loan with a late date to demonstrate fine:"
Invoke-RestMethod "$base/api/borrow/$($borrow.id)/return?returnDate=$((Get-Date).AddDays(20).ToString('yyyy-MM-dd'))" -Method Post -Headers $headers | ConvertTo-Json -Depth 6
