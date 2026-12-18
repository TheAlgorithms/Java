    package com.thealgorithms.maths;

    import static org.junit.jupiter.api.Assertions.assertEquals;
    import static org.junit.jupiter.api.Assertions.assertThrows;
    import static org.junit.jupiter.api.Assertions.assertTrue;

    import java.util.List;
    import org.junit.jupiter.api.Test;

    class RecamanSequenceTest {
    
            @Test
            void generatesNoTerms() {
                assertTrue(RecamanSequence.generate(0).isEmpty());
            }
    
            @Test
            void generatesFirstTerm() {
                assertEquals(List.of(0), RecamanSequence.generate(1));
            }
    
            @Test
            void generatesFirstFifteenTerms() {
                assertEquals(List.of(0, 1, 3, 6, 2, 7, 13, 20, 12, 21, 11, 22, 10, 23, 9), RecamanSequence.generate(15));
            }
    
            @Test
            void generatesTwentyTerms() {
                assertEquals(
                    List.of(0, 1, 3, 6, 2, 7, 13, 20, 12, 21, 11, 22, 10, 23, 9, 24, 8, 25, 43, 62),
                    RecamanSequence.generate(20));
            }
    
            @Test
            void rejectsNegativeTermCount() {
                assertThrows(IllegalArgumentException.class, () -> RecamanSequence.generate(-1));
            }
        }
