# 🎵 Music API – Documentação da Arquitetura

Bem-vindo à **Music API**, construída com **Java 21**, **Spring Boot** e seguindo boas práticas de **Clean Architecture**, **SOLID** e **camelCase**.  
Abaixo você encontra a estrutura completa do projeto, detalhes das camadas `core` (regras de negócio) e `adapter` (conexão com banco, API etc.), mapeamento com **MapStruct**, documentação com **Swagger** e instruções para execução.

---

## 📁 1. Estrutura de Pastas

```text
src/
├── main/
│   ├── java/com/musicapi/
│   │   ├── core/                              # 🧠 Camada de domínio e regras de negócio
│   │   │   ├── entities/                      # 📦 Entidades JPA (Music, Artist, Album)
│   │   │   ├── enums/                         # 🏷️ Enums (AlbumType)
│   │   │   ├── exceptions/                    # ❌ Exceções personalizadas
│   │   │   ├── handlers/                      # 🛡️ Tratamento global de exceções
│   │   │   └── usecases/                      # ⚙️ Casos de uso (interfaces)
│   │   │       └── impl/                      # 🔧 Implementações dos casos de uso
│   │   ├── adapter/                           # 🔌 Camada de adaptadores
│   │   │   ├── api/                           # 🌐 Controladores REST
│   │   │   ├── config/                        # ⚙️ Configurações (Swagger)
│   │   │   ├── dto/                           # 📨 Objetos de transferência
│   │   │   │   ├── request/                   # 📥 DTOs de entrada
│   │   │   │   └── response/                  # 📤 DTOs de saída
│   │   │   ├── repository/                    # 🗄️ Interfaces Spring Data JPA
│   │   │   └── mapper/                        # 🔄 Interfaces MapStruct
│   │   └── MusicApiApplication.java           # 🚀 Classe principal
│   └── resources/
│       ├── application.properties
│       └── data.sql (opcional)
└── test/
    └── java/com/musicapi/
        ├── core/usecases/impl/                # 🧪 Testes unitários dos casos de uso
        └── adapter/api/                       # 🧪 Testes de integração dos controllers