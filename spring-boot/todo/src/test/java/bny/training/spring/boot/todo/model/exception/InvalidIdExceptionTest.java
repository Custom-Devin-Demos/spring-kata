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

public class InvalidIdExceptionTest {

    @Test
    public void testConstructorWithValidStringId() {
        String testId = "abc";
        InvalidIdException exception = new InvalidIdException(TodoConstants.INVALID_ID_MESSAGE, testId);
        
        String expectedMessage = String.format(TodoConstants.INVALID_ID_MESSAGE, testId);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with the ID");
    }

    @Test
    public void testConstructorWithNullId() {
        InvalidIdException exception = new InvalidIdException(TodoConstants.INVALID_ID_MESSAGE, null);
        
        String expectedMessage = String.format(TodoConstants.INVALID_ID_MESSAGE, (Object) null);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with null ID");
    }

    @Test
    public void testMessageContainsIdValue() {
        String testId = "xyz123";
        InvalidIdException exception = new InvalidIdException(TodoConstants.INVALID_ID_MESSAGE, testId);
        
        assertTrue(exception.getMessage().contains(testId),
                "Exception message should contain the ID value passed in");
    }

    @Test
    public void testExceptionIsInstanceOfRuntimeException() {
        String testId = "test";
        InvalidIdException exception = new InvalidIdException(TodoConstants.INVALID_ID_MESSAGE, testId);
        
        assertTrue(exception instanceof RuntimeException,
                "InvalidIdException should be an instance of RuntimeException");
    }
}
