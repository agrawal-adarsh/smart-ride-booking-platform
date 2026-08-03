# 15 - Interview Preparation

# What is the difference between <dependencies> and <dependencyManagement>?

- dependencies actually adds the dependency to the current module's classpath. dependencyManagement only centralizes dependency versions and configuration. Child modules must still declare the dependency if they want to use it, but they can omit the version because it is inherited from the parent.

# Why Generic API Response class ApiResponse<T>? Why didn't you use Object?

- A generic response wrapper allows us to return different payload types while maintaining a consistent API response structure. It provides compile-time type safety, avoids unnecessary casting, and improves code reusability. Using Object removes type safety and requires casting. Generics allow the compiler to validate the response type at compile time, reducing runtime errors.

# Why separate ErrorResponse?

- To keep success and error responses independent and simplify global exception handling.

# Why custom exceptions?

- To provide meaningful business errors, centralized handling, custom error codes, and better maintainability.ui

# Why extend RuntimeException?

- Business exceptions represent programming or business rule violations that generally should not be forced into checked exception handling. Using RuntimeException keeps service-layer code cleaner while allowing centralized handling through @ControllerAdvice.

# Why use a constants class instead of hardcoded strings?

- To avoid duplication, maintain consistency, reduce typos, and simplify maintenance.

# Why private constructor for constants? Why final

- Because the class only contains static constants and should never be instantiated,  and final because no one can inherit.

# Why didn't you keep all error codes inside common-lib?

- We intentionally kept only truly shared constants in the common library. Business-specific error codes belong to their respective bounded contexts because each microservice should evolve independently. This avoids unnecessary coupling and prevents unrelated services from requiring dependency updates whenever a single service introduces a new business error.

# Why spring-data-jpa but not spring-boot-starter-data-jpa?

- common-lib executable Spring Boot application nahi hai. Hume Tomcat, Hibernate auto-config, DataSource nahi chahiye. Hume sirf annotations aur Spring Data infrastructure chahiye.


# @MappedSuperclass vs @Entity?

- Applied on a parent class.
- No table is created for the parent.
- Child @Entity inherits all mapped fields.

# @Version

- @Version enables optimistic locking.
- Hibernate includes the current version in the UPDATE statement.
- If another transaction has already modified the row, the version won't match and Hibernate throws OptimisticLockException.
- This prevents lost updates without locking the row.

# @EntityListeners

- listen auditing events 
Insert -> createdAt -> Update -> updatedAt

# Spring Data JPA dependency hai phir bhi jakarta.persistence-api alag kyu add ki?

- spring-data-jpa Spring Data abstraction provide karta hai (Repositories, Auditing, etc.). jakarta.persistence-api JPA specification ke annotations (@Entity, @Column, @Version, @MappedSuperclass) provide karta hai. Hum annotation classes directly use kar rahe hain, isliye dependency classpath me available honi chahiye.

# Why do we need Eureka?

Without Eureka:
- Services communicate using hardcoded host and port.
- Any port or instance change requires configuration updates.

With Eureka:
- Services register themselves with the registry.
- Other services discover them using the service name.

# What is BOM?

- A Bill of Materials (BOM) is a special Maven POM that centralizes dependency versions. By importing the BOM in dependencyManagement, child modules can declare Spring Boot and Spring Cloud dependencies without specifying versions, ensuring compatibility across the project.

## Why use Spring Boot BOM?

- Centralized dependency version management.
- Child modules don't specify versions.
- Prevents incompatible dependency combinations.

## What is a BOM?

- Bill Of Materials.
- Imported inside dependencyManagement.
- Provides compatible versions for a family of libraries.

# Difference between <dependencies> and <dependencyManagement>?

- <dependencies>: Adds libraries to the module's classpath.
- <dependencyManagement>: Centralizes versions and configuration. Child modules must still declare the dependency in <dependencies> to actually use it.

# Why pluginManagement?

- 

# What is @SpringBootApplication?

- @SpringBootApplication = @Configuration + @EnableAutoConfiguration + @ComponentScan

1. @Configuration - Ye class ko configuration class banata hai. Equivalent to XML configuration. Yahi bean definitions hold kar sakti hai.

2. @ComponentScan - Ye package scan karta hai. Example

com.smartride.discovery ke niche jitne bhi

@Component
@Service
@Repository
@Controller

milenge IOC Container bean bana dega.

3. @EnableAutoConfiguration - Ye Spring Boot ka magic hai. Classpath check karta hai. Example

Classpath me 
spring-web - Tomcat configure.
spring-data-jpa - Hibernate configure.
redis - Redis Auto Config

# SpringApplication.run()

- main() -> SpringApplication.run() -> ApplicationContext create -> Environment load -> application.yml read -> Auto Configuration -> Component Scan -> Beans create -> Embedded Server start -> Application Ready

# Maven me dependencyManagement aur pluginManagement me kya difference hai?

1. dependencyManagement
    - Dependency version manage karta hai.
    - Child ko dependency declare karni padti hai.
2. pluginManagement
    - Plugin version/configuration manage karta hai.
    - Child ko plugin declare karna padta hai.

# Why are you using <release> instead of <source> and <target>?

- Since JDK 9, the recommended approach is to use <release> because it configures the language level, generated bytecode version, and the corresponding JDK API together. It avoids inconsistencies that can occur with separate source and target settings.

