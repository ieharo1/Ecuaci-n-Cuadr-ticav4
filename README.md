# 🔗 N8N WEBHOOK - Receptor de Datos

Proyecto de automatización n8n para recibir datos de sistemas externos desarrollado por **Isaac Esteban Haro Torres**.

---

## 📝 Descripción

Flujo de n8n que recibe datos JSON vía webhook POST, valida y formatea los datos, los guarda en Google Sheets, envía notificaciones por Telegram y Email, y responde automáticamente al sistema externo.

---

## ✨ Características

- Trigger webhook POST
- Validación de datos entrantes
- Guardado en Google Sheets
- Notificaciones por Telegram y Email
- Respuesta automática JSON
- Completamente dockerizado con ngrok

---

## 🛠️ Stack Tecnológico

- n8n v2.6.1
- Docker
- Google Sheets
- Gmail API
- Telegram Bot API

---

## 🚀 Uso

### 1. Configurar credenciales

El archivo `.env` ya está configurado. Asegúrate de tener:

- **Google Sheets**: Credentials → New → Google Sheets OAuth2
- **Gmail**: Credentials → New → Gmail OAuth2
- **Telegram**: Credentials → New → Telegram API → Bot Token

### 2. Levantar contenedor

```bash
docker-compose up -d
```

### 3. Acceder a n8n

- URL de ngrok: https://unpersuadable-joleen-ashen.ngrok-free.dev/
- Usuario: admin
- Contraseña: 12345

### 4. Importar flujo

1. En la UI de n8n, hacer clic en "Import from File"
2. Seleccionar el archivo `workflow.json`
3. Hacer clic en el nodo "Trigger Webhook" y luego en "Test webhook"

### 5. Usar el webhook

Enviar POST request a:
```
https://unpersuadable-joleen-ashen.ngrok-free.dev/webhook/webhook
```

Ejemplo de payload JSON:
```json
{
  "nombre": "Juan Pérez",
  "email": "juan@ejemplo.com",
  "telefono": "+593990000000",
  "mensaje": "Estoy interesado en el servicio",
  "origen": "sitio-web"
}
```

---

## 📋 Campos aceptados

| Campo | Alternativas |
|-------|--------------|
| nombre | cliente |
| email | correo |
| telefono | phone |
| mensaje | message, comentario |
| origen | source |

---

## ⚙️ Configuración

### Cambiar Chat ID de Telegram

En el nodo "Notificar Telegram", cambiar `telegram_chat_id` por tu ID real.

### Cambiar email de notificación

En el nodo "Enviar Email", cambiar `email_notificacion` por tu email.

### Configurar Sheet ID

En el nodo "Guardar en Sheets", actualizar el URL de tu Google Sheet.

---

## 📁 Estructura del proyecto

```
N8N WEBHOOK/
├── workflow.json      # Flujo de n8n
├── docker-compose.yml # Configuración Docker
├── .env               # Variables de entorno
└── README.md          # Este archivo
```

---

## 👨‍💻 Desarrollado por Isaac Esteban Haro Torres

**Ingeniero en Sistemas · Full Stack · Automatización · Data**

- 📧 Email: zackharo1@gmail.com
- 📱 WhatsApp: 098805517
- 💻 GitHub: https://github.com/ieharo1
- 🌐 Portafolio: https://ieharo1.github.io/portafolio-isaac.haro/

---

© 2026 Isaac Esteban Haro Torres - Todos los derechos reservados.
