# DescuentosApp (Java)

Programa para calcular el descuento en compras usando funciones con parámetros, valor predeterminado y retorno de valores.

## Requisitos
- JDK 11+ (probado con Java 24)
- Git (para subir a GitHub)

## Estructura
```
DescuentosApp/
├── CalculoDescuento.java
├── README.md
└── out/ (se crea al compilar)
```

## Compilar y ejecutar
```bash
mkdir -p out
javac -d out CalculoDescuento.java
java -cp out CalculoDescuento
```

Ejemplo de salida
```
=== Cálculo de Descuentos ===
Compra 1 -> Monto: $200.00 | Descuento (10%): $20.00 | Total a pagar: $180.00
Compra 2 -> Monto: $500.00 | Descuento (15%): $75.00 | Total a pagar: $425.00
```