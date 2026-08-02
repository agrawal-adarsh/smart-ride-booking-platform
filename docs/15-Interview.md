# 15 - Interview Preparation

# What is the difference between <dependencies> and <dependencyManagement>?

- dependencies actually adds the dependency to the current module's classpath. dependencyManagement only centralizes dependency versions and configuration. Child modules must still declare the dependency if they want to use it, but they can omit the version because it is inherited from the parent.

