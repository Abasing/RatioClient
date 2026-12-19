param(
    [Parameter(Mandatory=$true)][string]$InZip,
    [Parameter(Mandatory=$true)][string]$OutZip,
    [Parameter(Mandatory=$false)][string]$AssetsDir
)
$ErrorActionPreference = 'Stop'
Add-Type -AssemblyName System.IO.Compression
Add-Type -AssemblyName System.IO.Compression.FileSystem
$ClassKeyHex = '6266A675CAFEC5ED35759D5930DAF6A827F25B8822E7599A0598CD707DCA4AEE'
$ClassIvHex = '9A5342C07B2BF0D190CD6FACB137E065'
function HexToBytes([string]$s) {
    $b = New-Object byte[] ($s.Length / 2)
    for ($i = 0; $i -lt $b.Length; $i++) { $b[$i] = [Convert]::ToByte($s.Substring($i * 2, 2), 16) }
    return $b
}
$aes = New-Object System.Security.Cryptography.AesCryptoServiceProvider
$aes.Mode = [System.Security.Cryptography.CipherMode]::CBC
$aes.Padding = [System.Security.Cryptography.PaddingMode]::None
$aes.Key = HexToBytes $ClassKeyHex
$aes.IV = HexToBytes $ClassIvHex

if (Test-Path -LiteralPath $OutZip) { Remove-Item -LiteralPath $OutZip -Force }
$in = [System.IO.Compression.ZipFile]::OpenRead($InZip)
$out = [System.IO.Compression.ZipFile]::Open($OutZip, [System.IO.Compression.ZipArchiveMode]::Create)
try {
    $count = 0; $classes = 0; $raw = 0; $bad = 0
    foreach ($entry in $in.Entries) {
        if ([string]::IsNullOrEmpty($entry.FullName)) { continue }
        $s = $entry.Open(); $ms = New-Object System.IO.MemoryStream; $s.CopyTo($ms); $s.Dispose()
        $data = $ms.ToArray()
        if ($entry.FullName.EndsWith('.class')) {
            if (($data.Length % 16) -ne 0) { Write-Warning "not aligned: $($entry.FullName)"; $bad++; continue }
            $dec = $aes.CreateDecryptor()
            try { $plain = $dec.TransformFinalBlock($data, 0, $data.Length) } finally { $dec.Dispose() }
            if (-not ($plain.Length -ge 4 -and $plain[0] -eq 0xCA -and $plain[1] -eq 0xFE -and $plain[2] -eq 0xBA -and $plain[3] -eq 0xBE)) {
                Write-Warning "bad magic: $($entry.FullName)"; $bad++
            }
            $data = $plain; $classes++
        } else {
            $raw++
            if ($AssetsDir) {
                $p = Join-Path $AssetsDir ($entry.FullName -replace '/', '\')
                $parent = Split-Path -Parent $p
                if ($parent -and -not (Test-Path -LiteralPath $parent)) { New-Item -ItemType Directory -Force -Path $parent | Out-Null }
                [System.IO.File]::WriteAllBytes($p, $data)
            }
        }
        $newEntry = $out.CreateEntry($entry.FullName, [System.IO.Compression.CompressionLevel]::Optimal)
        $os = $newEntry.Open(); $os.Write($data, 0, $data.Length); $os.Dispose()
        $count++
    }
    Write-Output "entries=$count classes=$classes raw=$raw bad=$bad out=$OutZip"
} finally {
    $out.Dispose(); $in.Dispose(); $aes.Dispose()
}
