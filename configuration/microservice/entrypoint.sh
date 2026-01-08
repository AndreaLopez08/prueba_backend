#!/bin/sh

# Verifica si JAVA_HOME está definido y si el ejecutable java existe
# Esto añade robustez al script.
if [ -z "$JAVA_HOME" ]; then
    echo "Error: JAVA_HOME no está definido."
    exit 1
fi

if [ ! -f "$JAVA_HOME/bin/java" ]; then
    echo "Error: El ejecutable java no se encuentra en $JAVA_HOME/bin."
    exit 1
fi

# Imprime el PATH para depuración (puedes quitar estas líneas después)
echo "PATH actual: $PATH"
echo "JAVA_HOME: $JAVA_HOME"
echo "Ejecutando la aplicación..."

# Ejecuta tu aplicación Spring Boot
# Usamos 'exec' para reemplazar el proceso del shell con el proceso Java,
# lo que es una buena práctica para que Java sea el PID 1 del contenedor
# y reciba correctamente las señales de Kubernetes (como SIGTERM para un cierre elegante).
exec "$JAVA_HOME/bin/java" \
  $JAVA_OPTS \
  -Dspring.profiles.active=prod \
  -Djava.security.egd=file:/dev/urandom \
  -jar /app/app.jar "$@"