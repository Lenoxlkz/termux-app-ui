# Plan de UI (fork no oficial)

Alcance: **solo interfaz**. No se toca `terminal-emulator`, PTY, sesiones ni ninguna logica.

## Orden de trabajo
1. `docs/` y README (este commit).
2. Paleta y fuente.
3. Iconos y tema (`app/src/main/res/`).
4. Notificacion.
5. Extra keys (`ExtraKeysView` / `TermuxActivity`).
6. Drawer de sesiones (`termux_activity.xml` + adapters).

## Reglas
- Un cambio por commit, diffs minimos. Orden: recursos -> layouts -> Java de UI.
- Compilacion **solo** en GitHub Actions, con los workflows del repo original (`.github/workflows/debug_build.yml`).
- GPLv3: se conservan `LICENSE.md` y todos los avisos de copyright.
- Los APK de este fork llevan firma distinta: no se instalan sobre el Termux oficial y los add-ons oficiales no funcionan con ellos.

## Como probar
Cada push/PR genera artifacts `termux-app_v<version>+<sha>-apt-android-7-github-debug_<abi>`.
Para la mayoria de moviles: variante `apt-android-7`, ABI `arm64-v8a` (o `universal`).

Estado: baseline en curso (disparo de CI tras habilitar Actions).
