param(
    [Parameter(Mandatory)]
    [string] $TomcatHome,
    [Parameter(Mandatory)]
    [string] $ConnectorJar
)

$ErrorActionPreference = 'Stop'
$project = (Resolve-Path (Join-Path $PSScriptRoot '..')).Path
$servletApi = (Resolve-Path (Join-Path $TomcatHome 'lib/servlet-api.jar')).Path
$driver = (Resolve-Path $ConnectorJar).Path
$output = (New-Item -ItemType Directory -Force (Join-Path $project 'build')).FullName
$stage = (New-Item -ItemType Directory (Join-Path $output ([guid]::NewGuid()))).FullName
$war = Join-Path $output 'Flower_species.war'

try {
    $webRoot = Join-Path $project 'src/main/webapp'
    Copy-Item (Join-Path $webRoot '*') $stage -Recurse -Exclude 'WEB-INF'
    $webInf = New-Item -ItemType Directory (Join-Path $stage 'WEB-INF')
    Copy-Item (Join-Path $webRoot 'WEB-INF/web.xml') $webInf.FullName
    Copy-Item (Join-Path $webRoot 'WEB-INF/views') $webInf.FullName -Recurse
    $classes = New-Item -ItemType Directory (Join-Path $webInf.FullName 'classes')
    $lib = New-Item -ItemType Directory (Join-Path $webInf.FullName 'lib')
    Copy-Item -LiteralPath $driver -Destination $lib.FullName

    $sources = (Get-ChildItem (Join-Path $project 'src/main/java') -Recurse -Filter '*.java').FullName
    & javac --release 17 -encoding UTF-8 -classpath $servletApi -d $classes.FullName $sources
    if ($LASTEXITCODE -ne 0) { throw 'Java compilation failed.' }

    & jar --create --file $war -C $stage .
    if ($LASTEXITCODE -ne 0) { throw 'WAR packaging failed.' }
    Write-Output $war
}
finally {
    $resolvedStage = (Resolve-Path -LiteralPath $stage).Path
    if ((Split-Path -Parent $resolvedStage) -eq $output) {
        Remove-Item -LiteralPath $resolvedStage -Recurse -Force
    }
}
