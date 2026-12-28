# Biletado Reservations Backend

Backend für die REST-Schnittstelle `biletado/reservations-v4` (Version 4.1.1),
entstanden als Programmentwurf in Webengineering II.

Gruppe BenBen: Luca Neils, Christian Thomae

## Technik

- Java 21, Quarkus 4, Maven
- Hibernate ORM mit Panache und PostgreSQL
- JWT-Prüfung über Keycloak (SmallRye JWT)

Die API-Spezifikation liegt unter [docs/reservations-v4.yaml](docs/reservations-v4.yaml).

## Installation im Cluster

Die Datei `kustomize/kustomization.yaml` baut auf der biletado-Umgebung auf und
ersetzt darin das Image und den Port des Reservations-Service.

```bash
kubectl create namespace biletado
kubectl apply -k kustomize --prune -l app.kubernetes.io/part-of=biletado -n biletado
```

Image: `ghcr.io/notmuole/backend_biletado_neils_thomae:latest`

## Konfiguration

Alle Parameter werden beim Start als Umgebungsvariablen gelesen.

| Variable | Beschreibung | Standardwert |
|---|---|---|
| `POSTGRES_RESERVATIONS_USER` | Benutzer der Datenbank | keiner, Pflicht |
| `POSTGRES_RESERVATIONS_PASSWORD` | Passwort der Datenbank | keiner, Pflicht |
| `POSTGRES_RESERVATIONS_HOST` | Host der Datenbank | `postgres` |
| `POSTGRES_RESERVATIONS_PORT` | Port der Datenbank | `5432` |
| `POSTGRES_RESERVATIONS_DBNAME` | Name der Datenbank | `reservations_v4` |
| `ASSETS_API_HOST` | Adresse des assets-Service inklusive `http://` | `http://assets` |
| `KEYCLOAK_HOST` | Host von Keycloak, von dort kommen die Schlüssel zur Prüfung der Tokens | `keycloak` |
| `KEYCLOAK_REALM` | Realm in Keycloak | `biletado` |
| `KEYCLOAK_ISSUER` | Erwarteter Aussteller (`iss`) der Tokens | `http://localhost:9090/auth/realms/biletado` |
| `LOG_LEVEL` | Log-Level der Anwendung, z. B. `DEBUG`, `INFO`, `WARN` | `INFO` |

Wird `KEYCLOAK_REALM` geändert, muss auch `KEYCLOAK_ISSUER` angepasst werden.

Weitere Quarkus-Einstellungen lassen sich ebenfalls überschreiben, zum Beispiel
der Port mit `QUARKUS_HTTP_PORT` (Standard: `8080`). Alternativ kann eine
Konfigurationsdatei unter `/deployments/config/application.properties`
eingebunden werden.

## Logging

Schreibende Zugriffe werden mit Operation, Objekttyp, Objekt-Id und User-Id
auf dem Level `INFO` protokolliert. Abgelehnte Anfragen erscheinen auf `DEBUG`.

## Build und Tests

Benötigt wird nur ein JDK 21, Maven wird über den Wrapper geladen.

```bash
./mvnw verify
```

Der Befehl kompiliert das Projekt, führt die Unit-Tests aus und prüft den Code
mit Checkstyle. Die Regeln stehen in `checkstyle.xml`.

GitHub Actions führt denselben Befehl bei jedem Push auf `main` aus und lädt das
Image in die GitHub Container Registry. Der Testbericht liegt bei jedem Lauf als
Artefakt `test-report` bereit.

## Entscheidungen

- `/public-reservations` ist wie in der Aufgabenstellung nur lesend. Das in der
  Spezifikation ab 4.1.0 beschriebene `POST` ohne Anmeldung ist bewusst nicht
  umgesetzt.
- Die Filter `before` und `after` schließen den angegebenen Tag mit ein.
- Buchungen desselben Raums werden über eine PostgreSQL-Sperre (Advisory Lock)
  nacheinander verarbeitet. So kann auch bei gleichzeitigen Anfragen keine
  Doppelbuchung entstehen.
- Nicht gefundene Einträge liefern HTTP 404 mit dem Fehlercode `not_found`, weil
  die Spezifikation dafür keinen eigenen Code vorsieht. Ungültige Ids und
  Filterwerte liefern HTTP 400 mit `schema_violation`.

## Abweichungen vom Vorabfragebogen

| Thema | Geplant | Umgesetzt |
|---|---|---|
| Quarkus | 3.40 | 4.0.2.1 |
| Hibernate ORM | 7.4 | 8, in Quarkus 4 enthalten |
| Image-Erzeugung | Quarkus-Erweiterung für Docker | `Dockerfile.jvm` in GitHub Actions |
| Tests | Unit- und Integrationstests mit `@QuarkusTest` | Unit-Test mit JUnit |
| Lizenzdatei | `MIT-License.md` | `LICENSE` |

## Lizenz

MIT, siehe [LICENSE](LICENSE).
