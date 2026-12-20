# Download Folder Sorter

Java tool that sorts a cluttered Downloads folder into subfolders by file type, with a preview mode so nothing moves until you confirm.

## Built with
- Java 21
- Maven
- JUnit 5

## Run
```
mvn package
java -jar target/download-folder-sorter-1.0-SNAPSHOT.jar
```

## Test
```
mvn test
```

## Run automatically every day
`run-daily.bat` runs the sorter in `--auto` mode (no prompts), using the classes
VS Code compiles into `target\classes`.

Schedule it once from Command Prompt:
```
schtasks /create /tn "Download Folder Sorter" /tr "\"C:\Github Repos\Download-Folder_Sorter\run-daily.bat\"" /sc daily /st 21:00
```
Test it immediately: `schtasks /run /tn "Download Folder Sorter"`
Remove it: `schtasks /delete /tn "Download Folder Sorter" /f`
