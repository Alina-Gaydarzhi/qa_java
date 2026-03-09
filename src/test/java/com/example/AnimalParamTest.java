package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class AnimalParamTest {
    private final String animalKind;

    private final List<String> expectedFood;

    public AnimalParamTest(String animalKind, List<String> expectedFood) {
        this.animalKind = animalKind;
        this.expectedFood = expectedFood;
    }

@Parameterized.Parameters(name = "вид животного: {0}")
public static Collection<Object[]> data() {
    return Arrays.asList(new Object[][]{
            {"Травоядное", List.of("Трава", "Различные растения")},
            {"Хищник", List.of("Животные", "Птицы", "Рыба")}
    });
}

    @Test
    public void checksCorrectReturnFoodForValidKind() throws Exception {
        Animal animal = new Animal();

        List<String> actualFood = animal.getFood(animalKind);

        assertEquals(expectedFood, actualFood); //проверка, что фактический список еды, совпадаетс с ОР
    }
}