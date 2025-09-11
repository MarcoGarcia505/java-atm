# Proyecto Java - Cajero Automático

Este documento describe los pasos necesarios para levantar el proyecto Java en un entorno local, así como la ejecución de **Seeds** para la carga inicial de datos de prueba.

---

## 🚀 Prueba del Proyecto

1. **Ejecutar Seed**
   2. EndPoint -> POST -> http://localhost:5000/api/v1/sucursales/seed
         ```json 
         [
            {
            "name": "Sucursal Banamex Tepeji del Río",
            "atms": [
                {
                    "number": "UNIT123",
                    "cashes": [
                        { "type": "Billete", "quantity": 2, "denomination": 1000, "total": 2000 },
                        { "type": "Billete", "quantity": 5, "denomination": 500, "total": 2500 },
                        { "type": "Billete", "quantity": 10, "denomination": 200, "total": 2000 },
                        { "type": "Billete", "quantity": 20, "denomination": 100, "total": 2000 },
                        { "type": "Billete", "quantity": 30, "denomination": 50, "total": 1500 },
                        { "type": "Billete", "quantity": 40, "denomination": 20, "total": 800 },
                        { "type": "Moneda", "quantity": 50, "denomination": 10, "total": 500 },
                        { "type": "Moneda", "quantity": 100, "denomination": 5, "total": 500 },
                        { "type": "Moneda", "quantity": 200, "denomination": 2, "total": 400 },
                        { "type": "Moneda", "quantity": 300, "denomination": 1, "total": 300 },
                        { "type": "Moneda", "quantity": 100, "denomination": 0.5, "total": 50 }
                    ]
                },
                {
                    "number": "UNIT223",
                    "cashes": [
                        { "type": "Billete", "quantity": 2, "denomination": 1000, "total": 2000 },
                        { "type": "Billete", "quantity": 5, "denomination": 500, "total": 2500 },
                        { "type": "Billete", "quantity": 10, "denomination": 200, "total": 2000 },
                        { "type": "Billete", "quantity": 20, "denomination": 100, "total": 2000 },
                        { "type": "Billete", "quantity": 30, "denomination": 50, "total": 1500 },
                        { "type": "Billete", "quantity": 40, "denomination": 20, "total": 800 },
                        { "type": "Moneda", "quantity": 50, "denomination": 10, "total": 500 },
                        { "type": "Moneda", "quantity": 100, "denomination": 5, "total": 500 },
                        { "type": "Moneda", "quantity": 200, "denomination": 2, "total": 400 },
                        { "type": "Moneda", "quantity": 300, "denomination": 1, "total": 300 },
                        { "type": "Moneda", "quantity": 100, "denomination": 0.5, "total": 50 }
                    ]
                }
            ]
            },
            {
                "name": "Sucursal Banamex Tula",
                "atms": [
                    {
                    "number": "POPO342",
                    "cashes": [
                        { "type": "Billete", "quantity": 2, "denomination": 1000, "total": 2000 },
                        { "type": "Billete", "quantity": 5, "denomination": 500, "total": 2500 },
                        { "type": "Billete", "quantity": 10, "denomination": 200, "total": 2000 },
                        { "type": "Billete", "quantity": 20, "denomination": 100, "total": 2000 },
                        { "type": "Billete", "quantity": 30, "denomination": 50, "total": 1500 },
                        { "type": "Billete", "quantity": 40, "denomination": 20, "total": 800 },
                        { "type": "Moneda", "quantity": 50, "denomination": 10, "total": 500 },
                        { "type": "Moneda", "quantity": 100, "denomination": 5, "total": 500 },
                        { "type": "Moneda", "quantity": 200, "denomination": 2, "total": 400 },
                        { "type": "Moneda", "quantity": 300, "denomination": 1, "total": 300 },
                        { "type": "Moneda", "quantity": 100, "denomination": 0.5, "total": 50 }
                    ]
                },
                {
                    "number": "POPO988",
                    "cashes": [
                        { "type": "Billete", "quantity": 2, "denomination": 1000, "total": 2000 },
                        { "type": "Billete", "quantity": 5, "denomination": 500, "total": 2500 },
                        { "type": "Billete", "quantity": 10, "denomination": 200, "total": 2000 },
                        { "type": "Billete", "quantity": 20, "denomination": 100, "total": 2000 },
                        { "type": "Billete", "quantity": 30, "denomination": 50, "total": 1500 },
                        { "type": "Billete", "quantity": 40, "denomination": 20, "total": 800 },
                        { "type": "Moneda", "quantity": 50, "denomination": 10, "total": 500 },
                        { "type": "Moneda", "quantity": 100, "denomination": 5, "total": 500 },
                        { "type": "Moneda", "quantity": 200, "denomination": 2, "total": 400 },
                        { "type": "Moneda", "quantity": 300, "denomination": 1, "total": 300 },
                        { "type": "Moneda", "quantity": 100, "denomination": 0.5, "total": 50 }
                    ]
                }
                ]
            }
        ]


1. **Obtener balance**
    2. EndPoint -> GET -> http://localhost:5000/api/v1/sucursales/{idSucursal}/cajeros/{idCajero}
1. **Hacer retiro**
   2. EndPoint -> PUT -> http://localhost:5000/api/v1/sucursales/{idSucursal}/cajeros/{idCajero}/montos/{monto}
1. **Recargar cajeros por sucursal**
    2. EndPoint -> POST -> http://localhost:5000/api/v1/sucursales/{idSucursal}/cajeros
    ```json
     [
         {
             "id_cajero": 1,
             "efectivo": [
                  {
                     "denominacion": 500,
                     "tipo": "billete",
                     "cantidad": 10
                  },
                 {
                     "denominacion": 200,
                     "tipo": "billete",
                     "cantidad": 10
                 },
                 {
                     "denominacion": 20,
                     "tipo": "billete",
                     "cantidad": 60
                 }
             ]
         },
         {
             "id_cajero": 2,
             "efectivo": [
                 {
                     "denominacion": 1000,
                     "tipo": "billete",
                     "cantidad": 8
                 },
                 {
                     "denominacion": 100,
                     "tipo": "billete",
                     "cantidad": 20
                 }
              ]
          }
      ]