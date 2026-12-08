# Clínica Pet

Uma clínica veterinária enfrenta dificuldades em sua rotina de atendimentos devido àausência de um sistema informatizado. O controle manual dos agendamentos e dosregistros de tutores e pets tem ocasionado perda de consultas, duplicidade deinformações e falhas no armazenamento de dados. Além disso, a ausência demecanismos adequados de proteção dos dados pessoais dos tutores, como o CPF,pode comprometer a segurança dessas informações e resultar no descumprimentodas disposições da Lei Geral de Proteção de Dados (LGPD).

Com base nessa problemática, será desenvolvido um sistema que permite o cadastro e gerenciamento de tutores, pets e agendamentos, com autenticação de usuários e controle seguro de dados seguindo as seguintes regras de negócio:

- O CPF dos tutores deve ser armazenado de forma criptografada no banco de dados.
- Ao cadastrar um novo pet, o usuário deve associá-lo a um tutor.
- Na funcionalidade de login, fazer validação em caso de falha na autenticação.
- A funcionalidade principal do sistema deve exibir: nome do usuário logado e umaforma de acessar os demais recursos, assim como uma maneira de sair dosistema.
- A funcionalidade de tutor deve conter: um recurso de busca para que o usuáriopossa inserir o termo, o qual, após inserção e confirmação, deverá exibir para ousuário a atualização da listagem dos valores da tabela com os registros quecorrespondem. A funcionalidade também deve permitir editar os dados de umtutor já cadastrado, salvando a alteração no banco de dados.
- A funcionalidade de agendamento deve exibir: Listagem dos agendamentoscadastrados ordenado por dia de agendamento, trazendo todos dados do tutor edo pet. A funcionalidade também deve permitir atualizar a data de umagendamento já cadastrado, salvando a alteração no banco de dados.

<!--
================================
application.properties
================================

# Nome da Aplicação
spring.application.name=airports

# Define cores no terminal
spring.output.ansi.enabled=always

# Define path raiz do endpoint
# http://localhost:8080/raiz_do_endpoint/algumacoisa
server.servlet.context-path=/raiz_do_endpoint

spring.profiles.active=${APP_ENVIRONMENT:test}
#spring.profiles.active=test
#spring.profiles.active=prod

# Definição de Porta
# Procura uma variavel de ambiente SERVER_PORT. Caso não exista utiliza
# a porta 8080 como default.
server.port=${SERVER_PORT:8080}


================================
application-test.properties
================================

# H2 Connection
spring.datasource.url=jdbc:h2:mem:testdb
spring.datasource.username=sa
spring.datasource.password=

# H2 Client
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# Show SQL
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.show_sql=true

================================
application-prod.properties
================================

# Configuração de Base de Dados
# Configuração de Base de Dados
spring.datasource.url=jdbc:mysql://${MYSQL_HOST:localhost}:3306/${MYSQL_DB:kge_estoque}?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=${MYSQL_USER:kge}
spring.datasource.password=${MYSQL_PASS:kgepassword}
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver

# Habilita criação de tabelas e import.sql
# import.sql is a Hibernate feature and will only be executed if 
# spring.jpa.hibernate.ddl-auto (or the underlying Hibernate hibernate.hbm2ddl.auto) 
# is set to create or create-drop. If it's set to update, 
# validate, or none, import.sql will not be run.
spring.jpa.hibernate.ddl-auto=create

spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:import.sql

# MONGODB (MongoProperties)
#spring.data.mongodb.uri=mongodb://172.16.0.30:27017/REDSappDB

# Show SQL
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.show_sql=false


================================
application-postgres.properties
================================

# ===================================================================
# CONFIGURAÇÃO DA BASE DE DADOS (PostgreSQL / Vercel-Neon)
# ===================================================================

# Leitura dinâmica das variáveis de ambiente com fallback para testes
#spring.datasource.url=jdbc:${POSTGRES_URL:localhost:8080}?channel_binding=require&sslmode=require
spring.datasource.url=jdbc:postgresql://${POSTGRES_HOST}/${POSTGRES_DB}?channel_binding=require&sslmode=${POSTGRES_SSL|disable}

spring.datasource.username=${POSTGRES_USER}
spring.datasource.password=${POSTGRES_PASSWORD}

spring.jpa.properties.hibernate.default_schema=public

# Driver e Dialeto ajustados para PostgreSQL
spring.datasource.driverClassName=org.postgresql.Driver
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect

# Otimização do Pool de Conexões (HikariCP) para a instância Free do Render
spring.datasource.hikari.maximum-pool-size=3
spring.datasource.hikari.minimum-idle=1
spring.datasource.hikari.idle-timeout=30000
spring.datasource.hikari.max-lifetime=600000

# ===================================================================
# CONFIGURAÇÕES DO HIBERNATE / JPA
# ===================================================================

# DDL Auto: em produção costuma-se usar 'update' ou 'validate' (ou 'none' se usar migrations)
spring.jpa.hibernate.ddl-auto=update

# Exibicao de SQL (desativado para economizar logs em producao)
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=false
spring.jpa.properties.hibernate.show_sql=false

## Configuração de Base de Dados
#spring.datasource.url=jdbc:mysql://172.16.0.30:3306/ldb_estoque?createDatabaseIfNotExist=true&serverTimezone=UTC
#spring.datasource.username=ldb
#spring.datasource.password=gmSenai
#spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver
##spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
#
## Habilita criação de tabelas e import.sql
## import.sql is a Hibernate feature and will only be executed if 
## spring.jpa.hibernate.ddl-auto (or the underlying Hibernate hibernate.hbm2ddl.auto) 
## is set to create or create-drop. If it's set to update, 
## validate, or none, import.sql will not be run.
#spring.jpa.hibernate.ddl-auto=update
#
#spring.sql.init.mode=never
#spring.sql.init.data-locations=classpath:import.sql
#
## MONGODB (MongoProperties)
##spring.data.mongodb.uri=mongodb://172.16.0.30:27017/REDSappDB
#
## Show SQL
#spring.jpa.show-sql=false
#spring.jpa.properties.hibernate.format_sql=true
#spring.jpa.properties.hibernate.show_sql=false






# Configuração de Base de Dados CORRETA para Produção
spring.datasource.url=jdbc:mysql://172.16.0.30:3306/ldb_estoque?createDatabaseIfNotExist=true&serverTimezone=UTC
spring.datasource.username=ldb
spring.datasource.password=gmSenai
spring.datasource.driverClassName=com.mysql.cj.jdbc.Driver

# Garante que o Hibernate não limpe seu banco e atualize as tabelas
spring.jpa.hibernate.ddl-auto=update
spring.sql.init.mode=never

# Ativa o log para vermos o select no console
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

-->
