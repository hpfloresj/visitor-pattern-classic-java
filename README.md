# Patrón visitor clásico
Permite separar un algoritmo de la estructura de objetos sobre la que opera.

En simple:
- Los objetos aceptan visitantes.
- El visitante ejecuta una operación diferente según el tipo de objeto.

Piensa en un inspector (Visitor):
- Si visita una cuenta de ahorros -> se aplica la regla A. 
- Si visita una cuenta corriente -> se aplica la regla B.

## Problema
Imagina que tienes una jerarquía de clases para diferentes tipos de cuentas bancarias (CuentaAhorros, CuentaCorriente, etc.) y quieres realizar operaciones específicas en cada tipo de cuenta sin modificar las clases existentes.
- Calcular intereses
- Calcular comisiones
- Generar reportes
- Realizar auditorías
- etc.

Lo típico sería agregar métodos específicos en cada clase de cuenta, pero esto puede llevar a un código difícil de mantener y escalar, especialmente si las operaciones cambian con frecuencia.

```java
class SavingsAccount {
    double calculateFee() { ... }
    String generateReport() { ... }
    double calculateInterest() { ... }
  ...
}
```


## Solución
El patrón Visitor te permite definir una nueva operación sin cambiar las clases de los elementos sobre los que opera. En lugar de agregar métodos a cada clase de cuenta, creas un visitante que implementa la lógica para cada tipo de cuenta.

Ejemplo: 
![visitor-pattern-classic-java.png](doc/visitor-pattern-classic-java.png)

### Regla de oro:
- Muchas operaciones -> Visitor OK
- Muchas clases de objetos -> Visitor KO, el costo de mantenimiento puede ser alto.