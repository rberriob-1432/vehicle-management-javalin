package com.rabb.vehicles.domain.exception;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InvalidCombustibleExceptionTest {

    @Test
    void shouldCreateExceptionWithCorrectMessage() {
        var exception = InvalidCombustibleException.becauseCombustibleIsInvalid();
        assertEquals("El tipo de combustible es inválido.", exception.getMessage());
    }

    @Test
    void shouldBeInstanceOfDomainException() {
        var exception = InvalidCombustibleException.becauseCombustibleIsInvalid();
        assertInstanceOf(DomainException.class, exception);
    }

    @Test
    void shouldCreateExceptionWithSameMessageEveryTime() {
        var first = InvalidCombustibleException.becauseCombustibleIsInvalid();
        var second = InvalidCombustibleException.becauseCombustibleIsInvalid();
        assertEquals(first.getMessage(), second.getMessage());
    }
}