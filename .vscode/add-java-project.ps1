# Makes a folder of loose .java files a Java project, so the VS Code Run button can find its classes.
# Existing .project and .classpath files are never overwritten.
param([Parameter(Mandatory = $true)][string]$Folder)

$ErrorActionPreference = 'Stop'
$Folder = (Resolve-Path -LiteralPath $Folder).Path
$name = 'dsa-' + (Split-Path -Leaf $Folder)

$project = @"
<?xml version="1.0" encoding="UTF-8"?>
<projectDescription>
	<name>$name</name>
	<buildSpec>
		<buildCommand>
			<name>org.eclipse.jdt.core.javabuilder</name>
		</buildCommand>
	</buildSpec>
	<natures>
		<nature>org.eclipse.jdt.core.javanature</nature>
	</natures>
</projectDescription>
"@

$classpath = @"
<?xml version="1.0" encoding="UTF-8"?>
<classpath>
	<classpathentry kind="src" path=""/>
	<classpathentry kind="con" path="org.eclipse.jdt.launching.JRE_CONTAINER/org.eclipse.jdt.internal.debug.ui.launcher.StandardVMType/JavaSE-21"/>
	<classpathentry kind="output" path="bin"/>
</classpath>
"@

foreach ($file in @{ '.project' = $project; '.classpath' = $classpath }.GetEnumerator()) {
    $path = Join-Path $Folder $file.Key
    if (Test-Path -LiteralPath $path) {
        Write-Host "Exists, kept: $path"
    } else {
        # WriteAllText writes UTF-8 without a BOM, which the XML parser expects.
        [IO.File]::WriteAllText($path, $file.Value)
        Write-Host "Created: $path"
    }
}
Write-Host "Now run 'Developer: Reload Window' so VS Code imports $name."
