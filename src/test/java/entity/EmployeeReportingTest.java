
package entity;

import exception.CircularReportingException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EmployeeReportingTest {

    @Test
    void shouldRejectEmployeeAsTheirOwnManager() {

        Manager manager = new Manager();
        manager.setEmployeeID(101);

        assertThrows(
            CircularReportingException.class,
            () -> manager.setManager(manager)
        );
    }

    @Test
    void shouldRejectCircularReportingRelationship() {

        Manager managerA = new Manager();
        managerA.setEmployeeID(101);

        Manager managerB = new Manager();
        managerB.setEmployeeID(102);

        // A reports to B.
        managerA.setManager(managerB);

        // B attempting to report to A creates a cycle.
        assertThrows(
            CircularReportingException.class,
            () -> managerB.setManager(managerA)
        );
    }

    @Test
    void shouldAcceptValidReportingRelationship() {

        Manager manager = new Manager();
        manager.setEmployeeID(101);

        Employee employee = new Employee();
        employee.setEmployeeID(102);

        assertDoesNotThrow(() -> employee.setManager(manager));

        assertEquals(manager, employee.getManager());
        assertTrue(manager.getDirectReports().contains(employee));
    }
}
