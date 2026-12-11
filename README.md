# No Ghost Hits (Fabric 1.21.11, solo cliente)

Que hace:
1. Recalcula el objetivo (entidad/bloque) justo antes de procesar el clic de ataque.
2. Quita el bloqueo de clics de 10 ticks que vanilla aplica despues de fallar un golpe.

Que NO hace: no amplia el alcance ni las hitboxes, no envia paquetes extra. No arregla
ghost hits causados por lag o desincronizacion del servidor.

## Compilar
1. Genera una plantilla en https://fabricmc.net/develop/template (Minecraft 1.21.11, mappings **Yarn**).
2. Copia encima: build.gradle, gradle.properties, settings.gradle y la carpeta src/.
3. `./gradlew build` -> el .jar queda en build/libs/ (usa el que NO termina en -sources).
4. Ponlo en .minecraft/mods junto con Fabric API.
