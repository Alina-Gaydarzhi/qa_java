package com.example;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AnimalTest {
    private Animal animal;
    //проверка исключения при вводе некорректного вида животного
    //проверка метода getFamily()
    @Before
    public void setUp() {
        animal = new Animal();
    }

    @Test(expected = Exception.class)
    public void shouldThrowExceptionWhenIncorrectAnimalKind() throws Exception {
        String incorrectKind = "Всеядное";
        animal.getFood(incorrectKind);
    }

    @Test
    public void checkReturnFamilyString() {
        String family = animal.getFamily();
        String expected = "Существует несколько семейств: заячьи, беличьи, мышиные, кошачьи, псовые, медвежьи, куньи";
        assertEquals(expected, family);
    }
}