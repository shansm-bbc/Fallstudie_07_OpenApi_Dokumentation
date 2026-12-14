# Todo-List Fallstudie

Dieses Repository enthält die Backend-Fallstudie "Todo-List" für Lernende. Die Commit-Historie ist didaktisch aufgebaut, damit die Zwischenstände pro Fallstudien-Schritt reproduzierbar bleiben.

## Zweck und Kontext
- Zielgruppe: Lernende in der Backend-Fallstudie ük 295.
- Lernformat: Aufgaben in Moodle mit Schritt-für-Schritt-Entwicklung.
- Anforderung: Technische Änderungen müssen in den richtigen historischen Commit-Kontexten landen.

## Tech Stack
- Java 25
- Gradle Wrapper (`gradlew` / `gradlew.bat`)
- Spring Boot 4.0.2
- Spring Data JPA
- Spring Security + OAuth2 Resource Server
- OpenAPI (`springdoc-openapi-starter-webmvc-ui`)
- MySQL 8

## Projektstruktur (vereinfacht)
- `src/main/java`: Applikationscode (Domain, Service, Controller, Security)
- `src/test/java`: Unit-/Integrationsnahe Tests
- `src/main/resources/application.properties`: lokale Laufzeitkonfiguration
- `database`: SQL-Schema, Seed-Daten und Modell (`Database.mwb`, `ERM.png`)
- `docker-compose.yml`: lokale MySQL-Instanz
- `request.http`: manuelle API-Requests
- `RELEASE-NOTES.md`: technische Änderungen pro Release

## Voraussetzungen
- Installiertes JDK 25
- Docker (für lokale MySQL-Datenbank)
- Freier Port `3306` für MySQL
- Freier Port `8080` für die Spring-Boot-Anwendung

## Lokaler Start
1. Datenbank starten:
   ```powershell
   docker compose up -d mysql
   ```
2. Anwendung starten:
   ```powershell
   .\gradlew.bat bootRun
   ```
3. Tests ausführen:
   ```powershell
   .\gradlew.bat test
   ```

## Datenbank und Seeding
Die Anwendung verbindet sich standardmäßig mit:
- URL: `jdbc:mysql://localhost:3306/db_todo_list`
- User: `db_todo_list`
- Passwort: `Pass4CRUD2020`

Lokale SQL-Skripte:
- `database/create-database.sql`
- `database/create-database-with-data.sql`

Bei Docker Compose wird das Verzeichnis `./database` in den Container gemountet (`/docker-entrypoint-initdb.d`).

## API und Doku
- OpenAPI JSON: `http://localhost:8080/v3/api-docs`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- Beispielrequests: `request.http`
- Zentrale Endpunkte:
  - `POST /auth/signup`
  - `POST /auth/signin`
  - `GET /persons`
  - `GET /items`
  - `GET /tags`

## Git-Branching-Modell

### 1) Versionierte Moodle-Release-Branches
Versionierte Moodle-Stände liegen unter:
- `origin/moodle-master-template/<YYYY-MM>/fs_01_setup` bis `fs_08_setup`
- `origin/moodle-master-template/<YYYY-MM>/fs_08_final`

Beispiele:
- `origin/moodle-master-template/2025-10/fs_07_setup`
- `origin/moodle-master-template/2026-01/fs_08_final`

Regel:
- Bereits freigegebene versionierte Moodle-Branches nicht nachträglich inhaltlich verändern.

### 2) DRAFT-Branches für die laufende Entwicklung
Für den laufenden Kursstand existieren unter `origin`:
- `main` als Integrationsbranch
- `moodle-master-template/dev/fs_01_setup` bis `fs_08_setup`
- `moodle-master-template/dev/fs_08_final`

Zusatzbranches (arbeitsbezogen):
- `feature/<JiraTicketNummer>` (z. B. `feature/INFWB21-421`)
- persönliche Arbeitsbranches `<NamensKürzel>/<BranchName>` (z. B. `hegnm/overwork/*`)

Regel:
- Produktänderungen auf `feature/<JiraTicketNummer>` umsetzen und in `main` integrieren.
- Danach die betroffenen `dev/fs_*`-Branches auf die passenden Commit-Stände von `main` rebasen.

## Workflow für DRAFT-Änderungen und Step-Synchronisation
Wenn eine technische Änderung mehrere didaktische Commit-Stellen betrifft:

1. Feature-Branch anlegen (`feature/<JiraTicketNummer>`).
2. Feature-Branch auf den relevanten Commit-Kontext von `main` rebasen.
3. Änderung commit-genau im passenden historischen Schritt umsetzen.
4. `main` auf den Feature-Branch rebasen.
5. Für weitere betroffene Schritte wiederholen.
6. Danach pro `dev/fs_*` den korrekten Ziel-Commit auf `main` identifizieren.
7. Entsprechenden Step-Branch auf genau diesen Commit rebasen.

### Sonderfall: Step-betroffene Ticket-Commits
Wenn ein Ticket einen oder mehrere Step-Commits betrifft, wird pro betroffenem Step derselbe ursprüngliche Commitname verwendet und die Ticketnummer in Klammern angehängt.

Beispiel:
- Basisname: `FS 04 - Step 6 - Tag - Controller`
- Mit Ticketbezug: `FS 04 - Step 6 - Tag - Controller (INFWB21-433)`

Zweck:
- Schnelle Übersicht, welche Steps von einem Ticket betroffen sind.
- Gezieltes Rückgängig-Machen eines Tickets über die klar markierten Ticket-Commits (Drop-Kandidaten).

### Sonderfall: Basis-Änderungen vor Release-Notes-Commits
Wenn eine Änderung die technische Basis betrifft (z. B. `INFWB21-450: Docker Compose Datei für die Datenbank`), wird sie in der Historie vor die Release-Notes-Commits eingeordnet.

Regel:
- Basis-Änderungen zuerst an die korrekte historische Stelle rebasen und committen.
- Danach die Release-Notes-Commits wieder in der passenden Reihenfolge platzieren.
- Release-Notes-Änderungen immer im Commit der jeweiligen Änderungsversion speichern (nicht als separaten Sammel-Commit).

Praktischer Bezug zur aktuellen Historie:
- Der Basis-Commit `INFWB21-450` liegt vor den Commits `Release Notes 2026-08`.
- Dieses Muster ist für vergleichbare Basis-Änderungen beizubehalten.

### Versionszug und Squash
Beim Ziehen einer Version (z. B. `2026-08`) werden die zuvor für dieselbe Änderung angelegten Step-spezifischen Ticket-Commits wieder zu einem Commit zusammengeführt (squash), damit die Release-Historie kompakt bleibt.

Ziel:
- Jede Moodle-Stufe zeigt exakt den erwarteten technischen Lernstand.

## Wichtige Arbeitsregeln
- Keine nachträglichen inhaltlichen Änderungen auf bereits veröffentlichten Moodle-Release-Branches.
- Commit-Historie muss fachlich und didaktisch nachvollziehbar bleiben.
- Bei Fixes immer zuerst bestimmen, in welchem Schritt der Fehler erstmals sichtbar wird.
- Änderungen danach über den definierten Rebase-Workflow in nachfolgende Stände propagieren.
- Release-Notes-Inhalte gehören jeweils in den Commit der zugehörigen Änderungsversion.
- Bei Step-betroffenen Tickets denselben Commitnamen verwenden und die Ticketnummer in Klammern ergänzen.
- Für den Versionszug die zugehörigen Step-spezifischen Ticket-Commits wieder sinnvoll squashen.

## Warnung: Branch-Historie ist kritisch
- In diesem Repository kann Branch-/Rebase-Arbeit Force-Pushes erfordern.
- Force-Pushes nur kontrolliert, bewusst und zeitlich begrenzt einsetzen.
- Wenn Commit-, Step- oder Zielbranch-Zuordnung unklar ist: vor dem Rebase klären.
