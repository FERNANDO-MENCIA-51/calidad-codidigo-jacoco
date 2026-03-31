# Reporte de Mejora de Calidad y Refactorización

**Proyecto:** Calidad Código con JaCoCo  
**Curso:** S06 | EE1 - Reto en clase  

## 1. Objetivo del Proyecto
El objetivo fue intervenir un sistema con fallos frecuentes, lógica duplicada y baja cobertura de pruebas, aplicando principios de **Clean Code**, **SOLID** y métricas de **JaCoCo** para transformarlo en un código mantenible y robusto.

## 2. Resumen de Mejoras Implementadas

| Categoría | Mejora Realizada | Beneficio |
| :--- | :--- | :--- |
| **Arquitectura** | Implementación de Enum `ClienteType`. | Elimina errores por "Strings mágicos" y centraliza tipos de cliente. |
| **Diseño** | Uso de constantes para porcentajes y umbrales. | Facilita ajustes de negocio en un solo punto del código. |
| **Robustez** | Validación de entradas (IllegalArgumentException). | Previene cálculos erróneos con precios o cantidades negativas. |
| **Legibilidad** | División de métodos (Single Responsibility). | Código más fácil de leer, testear y mantener. |
| **Calidad** | Cobertura al 100% en la capa de Servicio. | Garantiza que toda la lógica de negocio está verificada. |

## 3. Evidencia de Cobertura (JaCoCo)

Gracias a la implementación de 10 pruebas unitarias exhaustivas en `PedidoServiceTest.java`, hemos logrado una cobertura perfecta en la lógica crítica del negocio:

![Evidencia de JaCoCo](image.png)

> [!NOTE]
> Como se observa en el reporte `index.html`, el paquete `vallegrande.edu.pe.service` (donde reside la lógica de negocio refactorizada) alcanzó el **100% de cobertura en líneas y ramas**.

## 4. Análisis Crítico

1. **¿Qué problemas tenía el código original?**  
   Presentaba lógica duplicada e implícita, dependía de cadenas de texto (Strings mágicos) altamente propensas a errores y carecía de validación de entradas de datos.

2. **¿Cómo ayudó JaCoCo a identificarlos?**  
   JaCoCo resaltó visualmente las ramas no cubiertas (como los casos de descuento adicional o valores negativos), lo que permitió diseñar pruebas específicas para cerrar esas brechas.

3. **¿Qué mejoras se implementaron?**  
   Se aplicó diseño orientado a objetos con Enums, se extrajeron constantes, se modularizaron los métodos y se añadieron excepciones controladas.

4. **¿El código ahora es más mantenible?**  
   Sí, porque sigue el principio de **Responsabilidad Única (SRP)**. Cualquier cambio en las reglas de negocio ahora es centralizado, seguro y no requiere modificar la estructura del cálculo.

---

