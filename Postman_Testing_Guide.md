# Postman Testing Guide - Comptable Al Amane API

## Base Configuration

**Base URL:** `http://localhost:8080/api/v1`

## Authentication Setup

### 1. Login Endpoint
**POST** `/login`

**Headers:**
```
Content-Type: application/json
```

**Body (raw JSON):**
```json
{
    "email": "user@example.com",
    "motDePasse": "password123"
}
```

**Expected Response:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "email": "user@example.com",
    "nomComplet": "User Name",
    "role": "SOCIETE",
    "societeId": 1
}
```

### 2. Set Authorization Token
After successful login, copy the `token` from response and use it in all subsequent requests:

**Headers for all protected endpoints:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
Content-Type: application/json
```

## Document Controller Endpoints

### 3. Upload Document
**POST** `/document/upload`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Body (form-data):**
- `file`: (File) Select a PDF/image file
- `numeroPiece`: (Text) "DOC001"
- `type`: (Text) "FACTURE" (or other TypeDocument values)
- `categorieComptable`: (Text) "Achats"
- `datePiece`: (Text) "2024-01-15"
- `montant`: (Text) "1500.50"
- `fournisseur`: (Text) "Fournisseur ABC"

**Expected Response:**
```json
{
    "id": 1,
    "numeroPiece": "DOC001",
    "type": "FACTURE",
    "statut": "EN_ATTENTE",
    "datePiece": "2024-01-15",
    "montant": 1500.50,
    "fournisseur": "Fournisseur ABC"
}
```

### 4. View Document by Numero Piece
**GET** `/document/file/{numeroPiece}`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Example:** `GET /document/file/DOC001`

**Expected Response:** File download/view

## Societe Controller Endpoints

### 5. Get Documents by Societe and Year
**GET** `/societe/documents/{SocieteId}/{exerciseComptable}`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Example:** `GET /societe/documents/1/2024`

**Expected Response:**
```json
[
    {
        "id": 1,
        "numeroPiece": "DOC001",
        "type": "FACTURE",
        "statut": "EN_ATTENTE",
        "datePiece": "2024-01-15",
        "montant": 1500.50
    }
]
```

## Comptable Document Controller Endpoints

### 6. Get All Pending Documents
**GET** `/comptable/pending`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Expected Response:**
```json
[
    {
        "id": 1,
        "numeroPiece": "DOC001",
        "type": "FACTURE",
        "statut": "EN_ATTENTE",
        "datePiece": "2024-01-15",
        "montant": 1500.50
    }
]
```

### 7. Get Pending Documents by Societe
**GET** `/comptable/pending/societe/{societeId}`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Example:** `GET /comptable/pending/societe/1`

### 8. Validate Document
**PUT** `/comptable/{documentId}/validate`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
Content-Type: application/json
```

**Body (raw JSON - optional):**
```json
"Document validé avec succès"
```

**Example:** `PUT /comptable/1/validate`

### 9. Reject Document
**PUT** `/comptable/{documentId}/reject`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
Content-Type: application/json
```

**Body (raw JSON):**
```json
"Document rejeté pour erreur de montant"
```

**Example:** `PUT /comptable/1/reject`

### 10. Get Documents by Societe (Comptable View)
**GET** `/comptable/documents/societe/{societeId}`

**Headers:**
```
Authorization: Bearer YOUR_JWT_TOKEN_HERE
```

**Example:** `GET /comptable/documents/societe/1`

## Testing Workflow

### Step 1: Authentication
1. Create a new collection in Postman
2. Test the login endpoint first
3. Save the JWT token from the response

### Step 2: Set Collection Variables
1. Go to your collection settings
2. Add variables:
   - `baseUrl`: `http://localhost:8080/api/v1`
   - `token`: `YOUR_JWT_TOKEN_HERE`
   - `societeId`: `1`

### Step 3: Update Request URLs
Use variables in your requests:
- URL: `{{baseUrl}}/document/upload`
- Authorization: `Bearer {{token}}`

### Step 4: Test Scenarios

#### For SOCIETE Role:
1. Login with SOCIETE credentials
2. Upload a document
3. View uploaded document
4. Get documents by societe and year

#### For COMPTABLE Role:
1. Login with COMPTABLE credentials
2. Get all pending documents
3. Get pending documents by societe
4. Validate a document
5. Reject a document
6. Get all documents by societe

## Error Handling Test Cases

### Test Invalid Authentication:
- Send requests without Authorization header
- Send requests with invalid/expired token

**Expected Error Response:**
```json
{
    "error": "Accès refusé. Vous n'avez pas les permissions nécessaires."
}
```

### Test Validation Errors:
- Upload document without required fields
- Upload document with invalid file type
- Send invalid JSON in request body

**Expected Validation Error Response:**
```json
{
    "error": "Erreurs de validation",
    "details": {
        "numeroPiece": "Le numéro de pièce est obligatoire",
        "type": "Le type de document est obligatoire"
    }
}
```

### Test Authorization Errors:
- Try COMPTABLE endpoints with SOCIETE token
- Try SOCIETE endpoints with COMPTABLE token

**Expected Authorization Error Response:**
```json
{
    "error": "Accès refusé. Vous n'avez pas les permissions nécessaires."
}
```

### Test File Upload Errors:
- Upload file larger than 10MB
- Upload invalid file type

**Expected File Error Responses:**
```json
{
    "error": "Le fichier ne doit pas dépasser 10MB"
}
```

```json
{
    "error": "Type de fichier non supporté"
}
```

## Environment Variables Setup

Create two environments in Postman:

### Development Environment:
- `baseUrl`: `http://localhost:8080/api/v1`
- `societeToken`: `SOCIETE_JWT_TOKEN`
- `comptableToken`: `COMPTABLE_JWT_TOKEN`

### Production Environment:
- `baseUrl`: `https://your-production-url.com/api/v1`
- `societeToken`: `PRODUCTION_SOCIETE_TOKEN`
- `comptableToken`: `PRODUCTION_COMPTABLE_TOKEN`

## Sample Test Data

### TypeDocument Values:
- FACTURE
- BON_COMMANDE
- RECU
- AUTRE

### Sample Login Credentials:
```json
{
    "email": "societe@example.com",
    "motDePasse": "password123"
}
```

```json
{
    "email": "comptable@example.com",
    "motDePasse": "password123"
}
```

## Notes:
- Make sure your Spring Boot application is running on port 8080
- All file uploads should be under 10MB (as configured)
- JWT tokens expire after 24 hours
- Use proper file types for document uploads (PDF, images)