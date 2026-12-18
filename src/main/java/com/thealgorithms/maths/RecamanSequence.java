    package com.thealgorithms.maths;
    
    import java.util.ArrayList;
    import java.util.HashSet;
    import java.util.List;
    import java.util.Set;
    
    /**
     * Recaman's sequence is defined by a(0) = 0 and, for n &gt; 0, a(n) = a(n - 1) - n if that value
     * is positive and has not appeared before in the sequence, otherwise a(n) = a(n - 1) + n.
     *
     * <p>The first terms are 0, 1, 3, 6, 2, 7, 13, 20, 12, 21, 11, 22, 10, 23, 9, 24, 8, 25, 43, 62,
     * ...
     *
     * @see <a href="https://en.wikipedia.org/wiki/Recam%C3%A1n%27s_variant">Recaman's variant</a>
     */
    public final class RecamanSequence {
        
        private RecamanSequence() {
        }
    
        /**
         * Generates the first {@code terms} terms of Recaman's sequence.
         *
         * @param terms the number of terms to generate; must not be negative
         * @return the first {@code terms} terms, starting with a(0) = 0
         * @throws IllegalArgumentException if {@code terms} is negative
         */
            public static List<Integer> generate(final int terms) {
                if (terms < 0) {
                    throw new IllegalArgumentException("terms must not be negative");
                }
                final List<Integer> sequence = new ArrayList<>(terms);
                final Set<Integer> seen = new HashSet<>();
                    int current = 0;
                    for (int n = 0; n < terms; n++) {
                        if (n > 0) {
                            final int candidate = current - n;
                            current = candidate > 0 && !seen.contains(candidate) ? candidate : current + n;
                        }
                        sequence.add(current);
                        seen.add(current);
                    }
                    return sequence;
            }
        }
