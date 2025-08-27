# 🔐 Keycloak Custom User Storage Providers

This project contains two custom **Keycloak User Storage Provider** implementations, designed to integrate external identity sources into Keycloak for user authentication.

It is structured as a **parent Maven project** with two sub-modules:

---

## 📁 Project Structure
```text
keycloak-user-storage-parent/
│
├── user-storage-db/ --> Authenticate users from custom Database
└── user-storage-azure/ --> Authenticate users via Azure AD using password grant flow
```

## 📦 Modules Overview

### 1. `user-storage-db`

**Purpose:**  
Implements a custom **User Storage SPI** that connects to an external **database** to authenticate users directly.

**Features:**
- Validates credentials against an existing user database.
- Supports user lookup and synchronization into Keycloak.
- Customizable to fit existing DB schemas.

**Use Case:**  
Ideal when migrating from a legacy authentication system or integrating with an existing user DB.

---

### 2. `user-storage-azure-ad`

**Purpose:**  
Provides a **User Storage Provider** that authenticates users through **Azure Active Directory** using the **OAuth2 password grant** flow.

**Features:**
- Sends username and password to Azure AD token endpoint.
- Validates the access token and authenticates the user.
- Does not store passwords in Keycloak.

**Use Case:**  
Used when Keycloak acts as a broker but direct password authentication via Azure AD is required (e.g., hybrid identity setup or custom login flows).

---

## 🛠️ Prerequisites

- Java 17 
- Maven 3.x
- A running Keycloak instance (version compatible with your SPI implementation)

---

## ⚙️ Building the Project

```bash
# Clone the repository
git clone https://github.com/sidde3/keycloak-custom-storage-provider
cd keycloak-custom-storage-provider

# Build all modules
mvn clean install
