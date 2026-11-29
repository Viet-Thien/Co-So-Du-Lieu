# Build va chay thu ma Java cua bao cao Chuong 12 (Windows PowerShell / pwsh)
$root = Split-Path -Parent $MyInvocation.MyCommand.Path
$src = Join-Path $root 'src'
$out = Join-Path $root 'out'
if (Test-Path $out) { Remove-Item $out -Recurse -Force }
New-Item -ItemType Directory -Path $out | Out-Null

$files = Get-ChildItem $src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
Write-Host "Bien dich $($files.Count) file..."
$log = & javac -encoding UTF-8 -Xlint:all -d $out @files 2>&1
$log | ForEach-Object { Write-Host $_ }
Write-Host ("javac exit = {0}; canh bao: {1}" -f $LASTEXITCODE, (($log | Select-String 'warning:').Count))
if ($LASTEXITCODE -ne 0) { Write-Host 'BUILD THAT BAI'; exit 1 }

$demos = @('ch12.p2.PersistenceDemo', 'ch12.p2.hier.HierDemo', 'ch12.p3.SqlDemo',
    'ch12.p4.emp.EmpDemo', 'ch12.p4.geo.GeoDemo', 'ch12.p5.CompanyDemo',
    'ch12.p6.Queries')
foreach ($d in $demos) {
    Write-Host ""
    Write-Host "===== $d"
    & java '-Dfile.encoding=UTF-8' -cp $out $d 2>&1 | ForEach-Object { Write-Host $_ }
}
