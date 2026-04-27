package org.example.it210_hw_day2704.Repository;

import org.example.it210_hw_day2704.model.Todo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<Todo,Long> {
}
