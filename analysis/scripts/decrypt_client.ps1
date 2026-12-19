param(
    [Parameter(Mandatory=$true)][string]$ZipPath,
    [Parameter(Mandatory=$true)][string]$OutDir,
    [ValidateSet('class','raw')][string]$Mode = 'class'
)
$ErrorActionPreference = 'Stop'

Add-Type -AssemblyName System.IO.Compression.FileSystem
$ClassKeyHex = '6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE'
$ClassIvHex = '9A5342C07B2BF0D190CD6FACB137E065'
function HexToBytes([string]$s) {
    $b = New-Object byte[] ($s.Length / 2)
    for ($i = 0; $i -lt $b.Length; $i++) { $b[$i] = [Convert]::ToByte($s.Substring($i * 2, 2), 16) }
    return $b
}
$key = HexToBytes $ClassKeyHex
$iv = HexToBytes $ClassIvHex
$aes = New-Object System.Security.Cryptography.AesCryptoServiceProvider
$aes.Mode = [System.Security.Cryptography.CipherMode]::CBC
$aes.Padding = [System.Security.Cryptography.PaddingMode]::None
$aes.Key = $key
$aes.IV = $iv

$zip = [System.IO.Compression.ZipFile]::OpenRead($ZipPath)
try {
    $count = 0; $bad = 0; $classes = 0; $other = 0; $errors = 0
    foreach ($entry in $zip.Entries) {
        $name = $entry.FullName
        if ([string]::IsNullOrEmpty($name)) { continue }
        if (-not $name.EndsWith('.class') -and $Mode -eq 'class') {
            # non-class entry: still write raw under assets subdir
        }
        $outPath = Join-Path $OutDir ($name -replace '/', '\')
        $parent = Split-Path -Parent $outPath
        if ($parent -and -not (Test-Path -LiteralPath $parent)) { New-Item -ItemType Directory -Force -Path $parent | Out-Null }
        $stream = $entry.Open()
        $ms = New-Object System.IO.MemoryStream
        $stream.CopyTo($ms); $stream.Dispose()
        $data = $ms.ToArray()
        try {
            if ($Mode -eq 'class' -and $name.EndsWith('.class')) {
                if (($data.Length % 16) -ne 0) { Write-Warning "not block aligned: $name ($($data.Length))"; $bad++; continue }
                $dec = $aes.CreateDecryptor()
                try { $plain = $dec.TransformFinalBlock($data, 0, $data.Length) } finally { $dec.Dispose() }
                if (-not ($plain.Length -ge 4 -and $plain[0] -eq 0xCA -and $plain[1] -eq 0xFE -and $plain[2] -eq 0xBA -and $plain[3] -eq 0xBE)) {
                    Write-Warning "bad class magic: $name"
                    $bad++
                }
                [System.IO.File]::WriteAllBytes($outPath, $plain)
                $classes++
            } else {
                [System.IO.File]::WriteAllBytes($outPath, $data)
                $other++
            }
        } catch {
            Write-Warning "error writing $name : $($_.Exception.Message)"
            $errors++
        }
        $count++
    }
    Write-Output "entries=$count classes=$classes raw=$other bad=$bad errors=$errors out=$OutDir"
} finally {
    $zip.Dispose(); $aes.Dispose()
}
