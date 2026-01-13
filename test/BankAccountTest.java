import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

public class BankAccountTest {
    @Test
    public void shouldNotBeBlockedWhenCreated() {
        BankAccount account = new BankAccount("a", "b");
        assertFalse(account.isBlocked());
    }

    @Test
    public void shouldReturnZeroAmountAfterActivation() {
        BankAccount account = new BankAccount("a", "b");
        account.activate("RUB");
        assertEquals(new Integer(0), account.getAmount());
        assertEquals("RUB", account.getCurrency());
    }

    @Test
    public void shouldBeBlockedAfterBlockIsCalled() {
        // Подготовка
        BankAccount account = new BankAccount("Иван", "Петров");

        // Действие
        account.block();

        // Проверка
        assertTrue(account.isBlocked(), "Счёт должен быть заблокирован после вызова метода block()");
    }

    @Test
    public void shouldReturnFirstNameThenSecondName() {
        // Подготовка
        String firstName = "Анна";
        String secondName = "Сидорова";
        BankAccount account = new BankAccount(firstName, secondName);

        // Действие
        String[] fullName = account.getFullName();

        // Проверка с использованием assertArrayEquals
        String[] expectedName = {firstName, secondName};
        assertArrayEquals(expectedName, fullName, "Массив должен содержать имя и фамилию в правильном порядке");
    }

    @Test
    public void shouldReturnNullAmountWhenNotActive() {
        // Подготовка
        BankAccount account = new BankAccount("Петр", "Иванов");

        // Проверка, что currency равен null для неактивного счёта
        assertNull(account.getCurrency(), "currency должен быть null для неактивного счёта");

        // Проверка, что при вызове getAmount() выбрасывается исключение
        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> account.getAmount(),
                "Должно быть выброшено IllegalStateException"
        );

        // Проверка текста сообщения исключения
        assertEquals("Счёт не активирован.", exception.getMessage(),
                "Сообщение исключения должно соответствовать ожидаемому");
    }
}