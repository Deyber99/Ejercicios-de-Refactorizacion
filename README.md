# **Ejercicios de Refactorización**

# 

## **1.Extract Method (Extraer Método)**

# 

#### **Pregunta 1:** ¿Cómo identificarías la parte del código que se puede extraer a métodos más pequeños?

#### Se identifican buscando bloques de código que tengan una responsabilidad única y distinta dentro de un método más grande. En este caso, los comentarios numerados (1, 2, 3 y 4) ya nos indican las fronteras de estas responsabilidades.

#### **Pregunta 2:** ¿Cuáles podrían ser esos métodos? Basándonos en las pistas, podrías extraer los siguientes:

#### Public static String MakeReport( ): Para toda la lógica de concatenación de datos del usuario.

#### Public static void diskSave( ): Para encapsular el bloque try-catch y la escritura en disco.

## 

## **2.Move Method (Mover Método)**

# 

#### **Pregunta 1:** ¿Qué ventajas tiene mover overdraftCharge() a AccountType?

#### Mejora la cohesión, ya que la lógica del cálculo depende principalmente del tipo de cuenta (isPremium) y no de los datos generales de la cuenta bancaria.

#### 

#### **Pregunta 2:** ¿Cómo mejorar esto el diseño?

#### Reduce el acoplamiento entre Account y los detalles internos de AccountType. Además, permite que AccountType gestione sus propias reglas de negocio.

#### 

#### **Pregunta 3:** ¿Se puede aplicar otra técnica?

#### Sí, se podría usar Polimorfismo si hubiera múltiples clases de tipos de cuenta.

#### 

#### **Pregunta 4:** ¿Qué ocurre si añadimos más tipos de cuentas en el futuro?

#### Si mantenemos la lógica en Account, tendríamos un bloque if-else o switch cada vez más grande y difícil de mantener. Moviéndolo a AccountType, cada nuevo tipo de cuenta puede definir su propia regla sin afectar a la clase Account.

#### 

## **3.Move Class (Mover Clase)**

#### 

#### **Pregunta 1:** ¿Es este un caso claro para aplicar Move Class?



#### Sí. Es un caso evidente de "Envidia de Funcionalidades" (Feature Envy) a nivel de paquete. 



#### **Pregunta 2**: ¿A qué paquete la moverías y por qué?



#### Se debe mover al paquete com.example.sales.

#### Razón: Casi todas sus dependencias (Sale, SalesTax, DiscountPolicy) pertenecen a ese paquete. Al moverla, se reduce el acoplamiento entre paquetes y se agrupa la lógica de cálculo de ventas con las entidades de ventas.

#### 

## 4.Replace Temp with Query (Reemplazar Temporal con Consulta)

#### 

#### **Pregunta 1:** ¿Qué pasaría si en vez de almacenar shippingCost invocamos directamente al método?

#### 

#### El código ganaría en claridad y reutilización. Si otros métodos dentro de la clase necesitan ese valor, no tendrían que volver a crear la variable temporal ni depender de una variable local de otro método.

#### 

#### **Pregunta 2:** ¿En qué situaciones mantendrías la variable temporal?

#### 

#### Principalmente por rendimiento, si el cálculo de getShippingCost fuera extremadamente costoso (por ejemplo, una consulta compleja a una base de datos externa o un cálculo matemático pesado) y necesitáramos usar el resultado múltiples veces en el mismo método.

#### 

## **5.Replace Conditional with Polymorphism (Reemplazar Condicional con Polimorfismo)**

#### 

#### **Pregunta 1:** ¿Cómo podrías reemplazar estos condicionales? 



#### Creando una estructura donde el comportamiento cambie según el tipo de objeto, eliminando el switch que pregunta "¿qué eres?" para decidir qué hacer.

#### &#x20;

#### **Pregunta 2:** ¿Qué jerarquía de herencia crearías?



#### Una clase abstracta o interfaz llamada Character con el método calculateDamage().

#### Subclases específicas: Mage, Warrior y Archer, cada una implementando su propio cálculo de daño (bonus de +5, +2 o +3 respectivamente).

#### 

## **6.Parameterize Function (Parametrizar Función)**

#### 

#### **Pregunta 1:** ¿Cómo convertirías ambos métodos en uno solo?



#### Creando un método genérico:

#### public double calculateTax(double amount, double threshold, double lowRate, double highRate). 

#### Este método evaluaría si el amount supera el threshold y aplicaría el lowRate o el highRate según corresponda.

#### &#x20;

#### **Pregunta 2:** ¿Dejarías métodos "envoltorio" (wrapper)? 



#### Sí, mantener calculateLocalTax y calculateFederalTax permite que el resto del código siga siendo legible (sabemos qué impuesto estamos calculando), pero internamente ambos llaman a la función parametrizada con sus valores específicos (ej. 500, 0.08, 0.12 para local).

#### 

# 

