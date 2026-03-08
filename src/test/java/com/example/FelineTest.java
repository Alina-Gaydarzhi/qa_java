package com.example;

import org.junit.Before;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;

public class FelineTest {
    private Feline feline;

    @Before
    public void setUp() {
        feline = new Feline();
    }

    @Test
    public void theListCorrespondingToPredatorReturned() throws Exception {
        List<String> food = feline.eatMeat();

        List<String> expected = List.of("Животные", "Птицы", "Рыба");
        assertEquals(expected, food);
    }

    @Test
    public void getFamilyShouldReturnFeline() {
        String family = feline.getFamily();
        assertEquals("Кошачьи", family);
    }

    @Test
    public void getKittensWithoutArgumentsShouldReturnOne() {
        int kittens = feline.getKittens();
        assertEquals(1, kittens);
    }
}