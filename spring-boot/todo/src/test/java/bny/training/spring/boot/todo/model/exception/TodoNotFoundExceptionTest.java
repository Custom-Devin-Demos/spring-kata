/*
 * Copyright 2024 The Bank of New York Mellon.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package bny.training.spring.boot.todo.model.exception;

import bny.training.spring.boot.todo.TodoConstants;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TodoNotFoundExceptionTest {

    @Test
    public void testConstructorWithValidLongId() {
        Long testId = 7L;
        TodoNotFoundException exception = new TodoNotFoundException(
                TodoConstants.TODO_NOT_FOUND_EXCEPTION, testId);
        
        String expectedMessage = String.format(TodoConstants.TODO_NOT_FOUND_EXCEPTION, testId);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with the ID");
    }

    @Test
    public void testMessageContainsIdValue() {
        Long testId = 42L;
        TodoNotFoundException exception = new TodoNotFoundException(
                TodoConstants.TODO_NOT_FOUND_EXCEPTION, testId);
        
        assertTrue(exception.getMessage().contains(testId.toString()),
                "Exception message should contain the ID value");
    }

    @Test
    public void testExceptionIsInstanceOfRuntimeException() {
        Long testId = 1L;
        TodoNotFoundException exception = new TodoNotFoundException(
                TodoConstants.TODO_NOT_FOUND_EXCEPTION, testId);
        
        assertTrue(exception instanceof RuntimeException,
                "TodoNotFoundException should be an instance of RuntimeException");
    }
}
