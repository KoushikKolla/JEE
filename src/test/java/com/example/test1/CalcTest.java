package com.example.test1;

import com.example.jee.Calc;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalcTest {
    @Test
    void testCalc(){
        Calc C= new Calc();
        int actualResult=C.divide(10,5);
        int expectedResult=2;
        assertEquals(expectedResult,actualResult);
    }
}
