<div align="center">

# BancaSmart
### Simulador de Atención Bancaria y Turnos

[https://img.shields.io/badge/Java-Swing-0D6EFD?style=for-the-badge&logo=openjdk&logoColor=white]
[https://img.shields.io/badge/Apache%20NetBeans-GUI-0F2D55?style=for-the-badge&logo=apachenetbeanside&logoColor=white]

Aplicación de escritorio en **Java Swing** que simula la emisión de turnos, priorización de clientes y cobro de comisiones en una sucursal bancaria, gestionando toda la cola y el historial en memoria.

</div>

---

## Funciones principales

* **Turnos automáticos:** Códigos correlativos por área (`C-01` Caja, `P-01` Plataforma, `R-01` Créditos).
* **Controles dinámicos:** La interfaz habilita solo los campos propios de cada gestión.
* **Despacho por prioridad:** Atiende primero al menor nivel de prioridad (**1** máxima → **3** normal), respetando el orden de llegada.
* **Comisiones polimórficas:** Suma cargos extra (**SMS +L 10.00**, **Moneda Extranjera +L 35.00**) y exonera el **100% (L 0.00)** a clientes **VIP**.
* **Bloqueo post-atención:** Al atender un ticket, sus datos quedan inmutables.
* **Tablas y métricas en vivo:** Vista simultánea de *Cola de Espera*, *Historial de Atendidos*, conteos y total recaudado.

---

##  Reglas por gestión

| Gestión | Prefijo | Comisión base | Prioridad |
| :--- | :---: | :--- | :--- |
| **Caja** | `C-XX` | `L 0.00` Depósito / `L 25.00` Retiro > `L 10,000` | `1` Preferencial o VIP · `2` Regular |
| **Plataforma** | `P-XX` | `L 100.00` + `L 150.00` tarjeta adicional | `1` VIP · `2` Preferencial · `3` Regular |
| **Créditos** | `R-XX` | `1.5%` del monto (plazo 6–60 meses) | `1` Monto ≥ `L 50,000` · `2` Menor |

---

## Arquitectura

* **`modelo`:** `TicketAtencion` (abstracta), `TicketCaja`, `TicketPlataforma`, `TicketCreditos`.
* **`servicio`:** `GestorSucursal` (`colaEspera`, `historialAtendidos` y métricas).
* **`vista`:** `FrmBancaSmart` (interfaz gráfica en Swing).
* **`com.mycompany.bancasmart`:** `BancaSmart` (arranque principal con tema Nimbus).

---

##  Ejecución

1. Clonar el repositorio: `git clone https://github.com/sidiachavezzz/BancaSmart.git`
2. Ábrirlo en **Apache NetBeans** (*File → Open Project*).
3. Presionar(*Clean and Build*) y **`F6`** para ejecutar.

---

> Proyecto desarrollado en pareja para **Programación Orientada a Objetos** — UNAH Campus Cortés.
