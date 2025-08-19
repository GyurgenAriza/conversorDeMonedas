# Conversor de Monedas en Java

Este es un proyecto práctico desarrollado en **Java** como parte de un
challenge de programación.\
El objetivo es aprender a consumir una **API de tasas de cambio**,
procesar datos en formato **JSON** y mostrar los resultados de manera
interactiva a través de la consola.

------------------------------------------------------------------------

## Funcionalidades

-   Menú interactivo en consola para elegir la conversión deseada.\
-   Conversión entre las siguientes divisas:
    -   Peso argentino (ARS)
    -   Boliviano boliviano (BOB)
    -   Real brasileño (BRL)
    -   Peso chileno (CLP)
    -   Peso colombiano (COP)
    -   Dólar estadounidense (USD)
-   Solicitudes en tiempo real a la API
    [ExchangeRate-API](https://www.exchangerate-api.com/).\
-   Manejo de entrada de usuario con **Scanner**.

------------------------------------------------------------------------

## Estructura del proyecto

El proyecto contiene las siguientes clases principales:

-   **Main.java** → Punto de entrada del programa.\
-   **ApiCliente.java** → Se encarga de conectarse a la API y obtener
    los datos JSON.\
-   **AnalizadorJson.java** → Procesa el JSON recibido y extrae las
    tasas de cambio necesarias.\
-   **Conversor.java** → Contiene el menú y la lógica de interacción con
    el usuario.

------------------------------------------------------------------------

## Requisitos

-   Tener instalado **Java 17** o superior.\
-   IntelliJ IDEA u otro IDE de tu preferencia.\
-   Agregar la librería **Gson** de Google al proyecto (para procesar
    JSON).

------------------------------------------------------------------------

## Ejecución

1.  Clona este repositorio o descarga los archivos del proyecto.\
2.  Abre el proyecto en **IntelliJ IDEA**.\
3.  Asegúrate de tener la librería **Gson** agregada en el classpath.\
4.  Ejecuta la clase **Main**.\
5.  Selecciona la conversión deseada desde el menú, ingresa el monto y
    listo.

------------------------------------------------------------------------

## Ejemplo de uso

``` text
********************************************
Sea bienvenido/a al Conversor de Moneda =]

1) Dólar ==> Peso argentino
2) Peso argentino ==> Dólar
3) Dólar ==> Real brasileño
4) Real brasileño ==> Dólar
5) Dólar ==> Peso colombiano
6) Peso colombiano ==> Dólar
7) Salir

Elija una opción válida: 1
Ingrese el monto: 100
Resultado: 100.0 USD = 95845.0 ARS
********************************************
```

------------------------------------------------------------------------

## Notas

-   Este proyecto es solo con fines educativos y de aprendizaje.\
-   Los valores dependen directamente de la API y pueden variar según el
    mercado de divisas.

------------------------------------------------------------------------

Autor: Gyurgen Ariza Buitrago

