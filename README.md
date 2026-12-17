# MicroQuest

The Spring Boot project is in the [`microquest`](./microquest) folder. From this
workspace folder, start it in PowerShell with:

```powershell
.\mvnw.cmd spring-boot:run
```

The Maven wrapper forwards commands to the project, so you can also run tests
from here:

```powershell
.\mvnw.cmd test
```

When the application starts, try:

- Quests: <http://localhost:8080/api/v1/quests>
- Health: <http://localhost:8080/api/v1/health>

See the [project README](./microquest/README.md) for the beginner learning path
and project structure.
