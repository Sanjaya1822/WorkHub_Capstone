
package test.java.service;

import exception.EmployeeNotFoundException;
import org.junit.jupiter.api.Test;
import service.EmployeeService;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {

    @Test
    void shouldThrowEmployeeNotFoundExceptionWithCorrectMessage() {

        EmployeeService service = new EmployeeService();

        int employeeId = 999999;

        EmployeeNotFoundException exception = assertThrows(
            EmployeeNotFoundException.class,
            () -> service.getEmployeeById(employeeId)
        );

        assertEquals(
            "Employee not found: " + employeeId,
            exception.getMessage()
        );
    }
}
