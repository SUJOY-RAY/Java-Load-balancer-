$jarPath = "target\myservice-0.0.1-SNAPSHOT.jar"
$ports = @(8081, 8082, 8083)

foreach ($port in $ports) {
    Write-Host "Starting service-a on port $port"
    Start-Process -FilePath "java" `
        -ArgumentList @(
        "-jar", 
        $jarPath,
        "--server.port=$port"
    )`
        -WindowStyle Normal
}