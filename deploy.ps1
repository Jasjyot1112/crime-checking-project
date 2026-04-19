$tomcat = "apache-tomcat-9.0.87"
if (-not (Test-Path $tomcat)) {
    tar -xf tomcat.zip
}
$root_path = "$tomcat\webapps\ROOT"

Remove-Item "$root_path\*" -Recurse -Force
New-Item -ItemType Directory -Force -Path "$root_path\WEB-INF\classes" | Out-Null
New-Item -ItemType Directory -Force -Path "$root_path\WEB-INF\lib" | Out-Null

Copy-Item -Path "web\*" -Destination "$root_path\" -Recurse -Force

$servletJar = "$tomcat\lib\servlet-api.jar"
$cp = ".;lib\*;$servletJar"
javac -cp $cp -d "$root_path\WEB-INF\classes" model\*.java dao\*.java service\*.java algorithms\*.java utils\*.java
javac -cp $cp -d "$root_path\WEB-INF\classes" web\PublicAlertsServlet.java

$env:CATALINA_HOME = "$PWD\$tomcat"
Start-Process "$tomcat\bin\startup.bat"
Write-Host "Started!"
