# Für Sara – Android-App

## APK direkt vom Handy aus bauen (ohne lokale Java-/Gradle-Installation)

Dieses Projekt enthält einen GitHub Actions-Workflow unter `.github/workflows/build-apk.yml`.

1. Auf github.com anmelden und ein neues Repository erstellen (z. B. `FuerSaraAndroid`).
2. Den Inhalt dieses Projektordners in das Repository hochladen (nicht den übergeordneten ZIP-Ordner).
3. Im Repository den Tab **Actions** öffnen.
4. **Build Sara APK** auswählen und **Run workflow** antippen (oder nach dem Upload automatisch gestarteten Lauf öffnen).
5. Wenn der Lauf grün ist, den Lauf öffnen, nach unten zu **Artifacts** scrollen und `FuerSara-debug-apk` herunterladen.
6. ZIP entpacken; darin liegt `app-debug.apk`. Diese auf dem Android-Handy installieren.

Der Cloud-Build verwendet Java 17 und Gradle 8.7. Die lokale Java-8-Installation auf dem Handy wird dafür nicht benötigt.
