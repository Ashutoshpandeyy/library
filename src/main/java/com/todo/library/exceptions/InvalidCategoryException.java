package com.todo.library.exceptions;

public class InvalidCategoryException extends RuntimeException {
  public InvalidCategoryException(String message) {
    super(message);
  }
}
