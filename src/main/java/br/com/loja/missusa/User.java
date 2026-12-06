package br.com.loja.missusa;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Table("USERS")
public record User(
        @Id @Column("ID") Long id,
        @Column("USERNAME") String username,
        @Column("PASSWORD") String password,
        @Column("ROLE") String role) {
}