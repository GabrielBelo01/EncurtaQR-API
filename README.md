# EncurtaQR API

API REST para geração de QR Codes com armazenamento na AWS S3, construída com Java e Spring Boot.

---

## 🚀 Tecnologias

- Java 21
- Spring Boot 3.5
- AWS SDK for Java v2 (S3)
- ZXing (geração de QR Code)
- Docker

---

## 🏗️ Arquitetura

O projeto segue o padrão **Arquitetura Hexagonal (Ports & Adapters)**:

```
controller/        → recebe as requisições HTTP
service/           → lógica de negócio
ports/             → contratos (interfaces)
infrastructure/    → implementações externas (S3)
dto/               → objetos de entrada e saída
```

---

## ⚙️ Configuração

### Variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto:

```env
AWS_ACCESS_KEY_ID=sua_access_key
AWS_SECRET_ACCESS_KEY=sua_secret_key
AWS_REGION=sa-east-1
AWS_BUCKET_NAME=nome-do-seu-bucket
```

### application.properties

```properties
aws.s3.region=${AWS_REGION}
aws.s3.bucket-name=${AWS_BUCKET_NAME}
```

---

## 🐳 Rodando com Docker

**Build da imagem:**
```bash
docker build -t encurtaqr-api:1.0 .
```

**Subindo o container:**
```bash
docker run --env-file .env -p 8080:8080 encurtaqr-api:1.0
```

---

## 📌 Endpoints

### Gerar QR Code

```
POST /qrcode
```

**Request body:**
```json
{
  "text": "https://exemplo.com"
}
```

**Response:**
```json
{
  "url": "https://seu-bucket.s3.sa-east-1.amazonaws.com/uuid-gerado"
}
```

---

## ☁️ AWS S3

O QR Code é gerado em memória (sem salvar em disco) e enviado diretamente para o bucket S3. Cada arquivo recebe um nome único gerado via `UUID`.

O bucket deve estar configurado com **acesso público de leitura** para que a URL retornada seja acessível.

---

