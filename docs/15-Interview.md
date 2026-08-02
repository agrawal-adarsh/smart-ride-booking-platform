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



