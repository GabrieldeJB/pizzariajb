package br.com.cursopizza.pizzariajb.pizza;

import org.springframework.data.jpa.repository.JpaRepository;


public interface PizzaRepository extends JpaRepository<Pizza, Long> {
}
