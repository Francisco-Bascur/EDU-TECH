proyecto edu tech bienvenidos 
 Proyecto DevOps – Microservicio EDU-TECH

Francisco Bascur 

Este repositorio contiene la implementación del pipeline CI/CD, monitoreo, políticas de cumplimiento y mecanismos de calidad.
 se documenta la integración que permite asegurar observabilidad, calidad continua y cumplimiento normativo dentro del ciclo DevOps.

---------------------------------------------------------------------------------------------------------------------------------------

1. Pipeline CI/CD (GitHub Actions)

El pipeline CI/CD está configurado en (.github/workflows/ci.yml) y ejecuta automáticamente:

- Descarga del código  
- Configuración de Java  
- Compilación del microservicio  
- Validación de dependencias  
- Ejecución de pruebas  
- Reporte de errores y logs  

Cada ejecución del pipeline se registra en **GitHub Actions**, permitiendo observar el comportamiento del sistema en tiempo real.


2. – Integración de Monitoreo, Métricas y Seguridad

Este proyecto integra herramientas de monitoreo y calidad dentro del pipeline CI/CD, permitiendo detectar problemas tempranos y tomar decisiones técnicas informadas.

Monitoreo de Logs
- Cada etapa del pipeline genera **logs detallados** accesibles desde GitHub Actions.
- Estos logs permiten identificar errores de compilación, dependencias no resueltas y fallos generales.

Métricas Automatizadas
El pipeline entrega métricas claves como:
- Tiempo total de ejecución  
- Estado del build (Success / Failed)  
- Resultados de pruebas  
- Fallas críticas detectadas  

Estas métricas funcionan como un **dashboard técnico integrado**, permitiendo evaluar calidad y estabilidad del microservicio.

 Seguridad y Calidad Automatizada
- Validación de código antes de fusionar  
- Bloqueo automático si existen errores  
- Reglas strictas en la rama (main) 

Estas medidas aseguran que solo código válido y de calidad llegue al entorno productivo simulado.



3. – Políticas de Cumplimiento (Branch Protection Rule)

Se configuró una **Branch Protection Rule** sobre la rama `main` para garantizar trazabilidad, seguridad y flujo controlado:

Reglas activas:
- Require pull request before merging
-Require 1 approval
-Dismiss stale approvals
-Require status checks to pass (CI edutech)
-Require branches to be up to date
- Do not allow bypassing settings

Estas políticas evitan que código defectuoso sea fusionado y garantizan cumplimiento normativo en el ciclo DevOps.

---

4. – Mecanismo de Detención ante Fallas Críticas

El pipeline está configurado para **detenerse automáticamente** cuando se produce alguna falla crítica, tales como:

- Errores de compilación  
- Tests fallidos  
- Dependencias incompatibles  
- Configuración inválida  
- Código con errores sintácticos  

Este mecanismo protege el entorno de producción simulado y asegura que solo versiones estables avancen en el ciclo de desarrollo.

---

 5. Entrega Final

- Proyecto alojado en GitHub  
- Pipeline CI/CD operativo  
- Políticas de cumplimiento implementadas  
- Monitoreo básico integrado  
- Mecanismos de calidad y detención automática funcionando  
