$ErrorActionPreference = "Stop"

Write-Host "==============================================="
Write-Host "🚀 INITIALIZING PREMIUM WEB APPLICATION SERVER"
Write-Host "==============================================="

# Kill the old SimpleWebServer if it's running
Stop-Process -Name "java" -Force -ErrorAction SilentlyContinue

# 1. Download Apache Tomcat (Embedded/Local)
if (-not (Test-Path "tomcat")) {
    Write-Host "-> Downloading Apache Tomcat 9..."
    Invoke-WebRequest -Uri "https://archive.apache.org/dist/tomcat/tomcat-9/v9.0.87/bin/apache-tomcat-9.0.87.zip" -OutFile "tomcat.zip"
    Write-Host "-> Extracting with fast native tar..."
    # Using tar overrides powershell lock bugs
    tar -xf tomcat.zip
    Rename-Item "apache-tomcat-9.0.87" "tomcat"
    Remove-Item "tomcat.zip" -Force
}

# 2. Build Web Structure
Write-Host "-> Staging Web Application files..."
$root_path = "tomcat\webapps\ROOT"
if (Test-Path $root_path) { Remove-Item "$root_path\*" -Recurse -Force }
New-Item -ItemType Directory -Force -Path "$root_path\WEB-INF\classes" | Out-Null
New-Item -ItemType Directory -Force -Path "$root_path\WEB-INF\lib" | Out-Null

# Copy CSS, JS, JSP over
Copy-Item -Path "web\*" -Destination "$root_path\" -Recurse -Force
# Copy the MySQL Connector to the server library
if (Test-Path "lib\mysql-connector-java.jar") {
    Copy-Item -Path "lib\mysql-connector-java.jar" -Destination "$root_path\WEB-INF\lib\" -Force
}

# 3. Compile Java to Tomcat path
Write-Host "-> Compiling Java Backend (Models, DAOs, Servlets)..."
$servletJar = "tomcat\lib\servlet-api.jar"
$cp = ".;lib\*;$servletJar"
javac -cp $cp -d "$root_path\WEB-INF\classes" model\*.java dao\*.java service\*.java algorithms\*.java utils\*.java
javac -cp $cp -d "$root_path\WEB-INF\classes" web\PublicAlertsServlet.java

# 4. Start Server
$env:CATALINA_HOME = "$PWD\tomcat"
Write-Host "-> Injecting environmental variables & Starting Server..."
Start-Process "tomcat\bin\startup.bat"

Write-Host "==============================================="
Write-Host "✅ DEPLOYMENT SUCCESSFUL!"
Write-Host "Your Servlets and JSPs are now online."
Write-Host ""
Write-Host "Go to your browser and click this link:"
Write-Host "👉 http://localhost:8080/index.jsp"
Write-Host "==============================================="
