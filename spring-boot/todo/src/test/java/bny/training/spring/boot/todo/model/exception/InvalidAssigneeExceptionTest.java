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

public class InvalidAssigneeExceptionTest {

    @Test
    public void testConstructorWithShortAssignee() {
        String shortAssignee = "ABC";
        InvalidAssigneeException exception = new InvalidAssigneeException(
                TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, shortAssignee);
        
        String expectedMessage = String.format(TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, shortAssignee);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with short assignee");
    }

    @Test
    public void testConstructorWithLongAssignee() {
        String longAssignee = "ABCDEFGHIJKL";
        InvalidAssigneeException exception = new InvalidAssigneeException(
                TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, longAssignee);
        
        String expectedMessage = String.format(TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, longAssignee);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with long assignee");
    }

    @Test
    public void testConstructorWithNullAssignee() {
        InvalidAssigneeException exception = new InvalidAssigneeException(
                TodoConstants.INVALID_NULL_ASSIGNEE_MESSAGE, null);
        
        String expectedMessage = String.format(TodoConstants.INVALID_NULL_ASSIGNEE_MESSAGE, (Object) null);
        assertEquals(expectedMessage, exception.getMessage(),
                "Exception message should be formatted correctly with null assignee");
    }

    @Test
    public void testMessageContainsAssigneeValue() {
        String testAssignee = "TEST123";
        InvalidAssigneeException exception = new InvalidAssigneeException(
                TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, testAssignee);
        
        assertTrue(exception.getMessage().contains(testAssignee),
                "Exception message should contain the assignee value");
    }

    @Test
    public void testExceptionIsInstanceOfRuntimeException() {
        String testAssignee = "XYZ";
        InvalidAssigneeException exception = new InvalidAssigneeException(
                TodoConstants.INVALID_ASSIGNEE_LENGTH_MESSAGE, testAssignee);
        
        assertTrue(exception instanceof RuntimeException,
                "InvalidAssigneeException should be an instance of RuntimeException");
    }
}
