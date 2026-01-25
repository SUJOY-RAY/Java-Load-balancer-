$jarPath = "target\balancer-0.0.1-SNAPSHOT.jar"
$port = 8080

Write-Host "Starting balancer on port $port"
Start-Process -FilePath "java" `
    -ArgumentList @(
    "-jar", 
    $jarPath,
    "--server.port=$port") `
    -WindowStyle Normal