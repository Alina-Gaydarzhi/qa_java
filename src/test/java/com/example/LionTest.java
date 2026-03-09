package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class LionTest {
    @Mock
    private Feline feline;

    @Test(expected = Exception.class)
    public void shouldThrowExceptionWhenSexIsInvalid() throws Exception {
        String invalidSex = "Неизвестный пол";
        new Lion(invalidSex, feline);
    }

    @Test
    public void shouldReturnKittensFromFeline() throws Exception {
        when(feline.getKittens()).thenReturn(3);
        Lion lion = new Lion("Самец", feline);

        int kittens = lion.getKittens();

        assertEquals(3, kittens);
        verify(feline).getKittens(); // проверка, что метод feline был вызван
    }

    @Test
    public void shouldReturnFoodWhenGetFoodCalled() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.getFood("Хищник")).thenReturn(expectedFood);
        Lion lion = new Lion("Самец", feline);

        List<String> actualFood = lion.getFood();
        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void shouldCallFelineGetFoodWhenGetFoodCalled() throws Exception {
        when(feline.getFood("Хищник")).thenReturn(List.of("Животные")); // можно любой список
        Lion lion = new Lion("Самец", feline);

        lion.getFood();
        verify(feline).getFood("Хищник");
    }
}