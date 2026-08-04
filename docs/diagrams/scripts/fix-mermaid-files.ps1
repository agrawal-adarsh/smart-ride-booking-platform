Get-ChildItem "docs/diagrams" -Filter *.mmd | ForEach-Object {

    $content = Get-Content $_.FullName

    $content = $content | Where-Object {
        $_ -ne '```mermaid' -and $_ -ne '```'
    }

    Set-Content $_.FullName $content

    Write-Host "Fixed $($_.Name)"
}

Write-Host ""
Write-Host "All Mermaid files fixed."