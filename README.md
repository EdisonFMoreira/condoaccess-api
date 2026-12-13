# 🏢 CondoAccess API

API RESTful desenvolvida em **Java** e **Spring Boot** para gestão de portaria, controle de acesso de visitantes/prestadores de serviço e gerenciamento de encomendas em condomínios residenciais.

> 🚧 **Status do Projeto:** Em desenvolvimento (Modelagem de domínio e configuração de ambiente concluídas).

---

## 🎯 Sobre o Projeto

O **CondoAccess API** nasceu da experiência prática na rotina real de uma portaria de condomínio, trazendo soluções para problemas reais do dia a dia operacional:
* **Controle de Acesso Unificado:** Cadastro único para visitantes, prestadores de serviço e funcionários (`ExternalPerson`), permitindo registrar múltiplas entradas e saídas (`AccessLog`) para diferentes apartamentos ou áreas comuns sem duplicidade de cadastro.
* **Gestão de Encomendas:** Rastreamento completo desde a chegada na portaria até a retirada (`Package`), registrando exatamente qual morador retirou o pacote.

---

## 📐 Modelo de Domínio (Diagrama de Classes UML)

![Diagrama de Classes UML - CondoAccess API](docs/uml-diagrama.png)

---

## 🛠️ Tecnologias e Arquitetura

* **Java 21 (LTS)**
* **Spring Boot 4.2.0**
* **Spring Web** (API RESTful)
* **Spring Data JPA** (Mapeamento Objeto-Relacional)
* **H2 Database** (Banco de dados em memória para testes e desenvolvimento)
* **Bean Validation** (Validação de dados de entrada)
* **Maven** (Gerenciamento de dependências)

---

## ⚙️ Como Executar Localmente

### Pré-requisitos
* **Java JDK 21** instalado
* **Git** instalado

### Passo a passo

1. Clone o repositório:
```bash
git clone https://github.com/EdisonFMoreira
```

2. Acesse a pasta do projeto:
```bash
cd condoaccess-api
```

3. Execute a aplicação via Maven Wrapper:
```bash
./mvnw spring-boot:run
```

4. Acesse o console do banco de dados **H2** no navegador:
* **URL:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:condoaccessdb`
* **User Name:** `sa`
* **Password:** *(deixe em branco)*
