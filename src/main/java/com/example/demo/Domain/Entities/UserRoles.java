package com.example.demo.Domain.Entities;

public enum UserRoles
{
    ADMIN("admin"),
    VENDEDOR("vendedor"),
    GERENTE("gerente"),
    ;

    private final String role;

    UserRoles(String role)
    {
        this.role = role;
    }

    public String getRole()
    {
        return role;
    }
}
