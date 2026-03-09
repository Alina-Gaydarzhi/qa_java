package com.example;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class CatTest {
    @Mock
    private Feline feline;
    private Cat cat;

    @Before
    public void setUp() {
        //мок вместо Feline
        cat = new Cat(feline);
    }

    @Test
    public void shouldReturnMeowWhenGetSound() {
        String sound = cat.getSound();
        assertEquals("Мяу", sound);
    }

    @Test
    public void shouldReturnFoodWhenGetFood() throws Exception {
        List<String> expectedFood = List.of("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        List<String> actualFood = cat.getFood();
        assertEquals(expectedFood, actualFood);
    }

    @Test
    public void shouldCallEatMeatWhenGetFood() throws Exception {
        when(feline.eatMeat()).thenReturn(List.of("Животные")); // любое возвращаемое значение

        cat.getFood();
        Mockito.verify(feline).eatMeat();
    }

    @Test(expected = Exception.class)
    public void shouldThrowExceptionWhenEatMeatThrowsException() throws Exception {
        when(feline.eatMeat()).thenThrow(new Exception("Ошибка еды"));

        cat.getFood();
    }
}