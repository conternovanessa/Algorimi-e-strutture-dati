package priorityqueue;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class PriorityQueueTest {
    private PriorityQueue<Integer> queue;

    @Before
    public void setUp() {
        queue = new PriorityQueue<>((a, b) -> a - b); // Min heap
    }

    @Test
    public void testEmptyQueue() {
        assertTrue("Nuova coda dovrebbe essere vuota", queue.empty());
    }

    @Test
    public void testPushAndTop() {
        queue.push(5);
        queue.push(3);
        queue.push(7);
        assertEquals("L'elemento minimo dovrebbe essere in cima", Integer.valueOf(3), queue.top());
        assertFalse("La coda non dovrebbe essere vuota dopo push", queue.empty());
    }

    @Test
    public void testPushNull() {
        assertFalse("Push di null dovrebbe restituire false", queue.push(null));
    }

    @Test
    public void testPushMultipleElements() {
        assertTrue("Prima inserzione dovrebbe riuscire", queue.push(10));
        assertTrue("Seconda inserzione dovrebbe riuscire", queue.push(5));
        assertTrue("Terza inserzione dovrebbe riuscire", queue.push(15));
        assertFalse("La coda non dovrebbe essere vuota", queue.empty());
        assertEquals("L'elemento minimo dovrebbe essere in cima", Integer.valueOf(5), queue.top());
    }

    @Test
    public void testPushDuplicate() {
        assertTrue("Prima inserzione dovrebbe riuscire", queue.push(10));
        assertFalse("Inserimento duplicato dovrebbe fallire", queue.push(10));
    }

    @Test
    public void testPop() {
        queue.push(5);
        queue.push(3);
        queue.push(7);
        assertEquals("Top dovrebbe restituire l'elemento minimo", Integer.valueOf(3), queue.top());
        queue.pop();
        assertEquals("Dopo pop, il nuovo top dovrebbe essere il prossimo elemento minimo", Integer.valueOf(5),
                queue.top());
        queue.pop();
        assertEquals("Dopo secondo pop, il nuovo top dovrebbe essere l'ultimo elemento", Integer.valueOf(7),
                queue.top());
        queue.pop();
        assertTrue("La coda dovrebbe essere vuota dopo aver rimosso tutti gli elementi", queue.empty());
    }

    @Test
    public void testRemove() {
        queue.push(5);
        queue.push(3);
        queue.push(7);
        queue.push(1);

        assertTrue("Remove su elemento esistente dovrebbe restituire true", queue.remove(3));
        assertEquals("Dopo remove, il top dovrebbe rimanere l'elemento minimo", Integer.valueOf(1), queue.top());
        assertFalse("Contains non dovrebbe trovare l'elemento rimosso", queue.contains(3));

        assertTrue("Remove su elemento root dovrebbe restituire true", queue.remove(1));
        assertEquals("Dopo remove della radice, il nuovo top dovrebbe essere il prossimo elemento minimo",
                Integer.valueOf(5), queue.top());

        assertFalse("Remove su elemento non presente dovrebbe restituire false", queue.remove(10));
        assertFalse("Remove su elemento null dovrebbe restituire false", queue.remove(null));
    }

    @Test
    public void testRemoveLastElement() {
        queue.push(5);
        assertTrue("Remove su unico elemento dovrebbe restituire true", queue.remove(5));
        assertTrue("La coda dovrebbe essere vuota dopo aver rimosso l'unico elemento", queue.empty());
    }

    @Test
    public void testContains() {
        queue.push(5);
        queue.push(3);
        queue.push(7);

        assertTrue("Contains dovrebbe trovare elementi inseriti", queue.contains(5));
        assertTrue("Contains dovrebbe trovare elementi inseriti", queue.contains(3));
        assertTrue("Contains dovrebbe trovare elementi inseriti", queue.contains(7));
        assertFalse("Contains non dovrebbe trovare elementi non inseriti", queue.contains(10));
        assertFalse("Contains non dovrebbe trovare elemento null", queue.contains(null));
    }

    @Test
    public void testPopEmptyQueue() {
        queue.pop(); // Non dovrebbe lanciare eccezioni
        assertTrue("Pop su coda vuota dovrebbe mantenere la coda vuota", queue.empty());
    }

    @Test
    public void testTopEmptyQueue() {
        assertNull("Top su coda vuota dovrebbe restituire null", queue.top());
    }

    @Test
    public void testHeapOrder() {
        queue.push(8);
        queue.push(4);
        queue.push(12);
        queue.push(2);
        queue.push(6);

        assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(2), queue.top());
        queue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(4), queue.top());
        queue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(6), queue.top());
        queue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(8), queue.top());
        queue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(12), queue.top());
    }

    @Test
    public void testRemoveAndReinsert() {
        queue.push(5);
        queue.push(3);
        queue.push(7);

        assertTrue("Remove su elemento esistente dovrebbe restituire true", queue.remove(3));
        queue.push(3);
        assertEquals("Elemento reinserito dovrebbe rispettare l'ordine dello heap", Integer.valueOf(3), queue.top());
    }

    @Test
    public void testReverseOrder() {
        PriorityQueue<Integer> maxQueue = new PriorityQueue<>((a, b) -> b - a); // Max heap
        maxQueue.push(8);
        maxQueue.push(4);
        maxQueue.push(12);
        maxQueue.push(2);

        assertEquals("Con comparator inverso, l'elemento massimo dovrebbe essere in cima", Integer.valueOf(12),
                maxQueue.top());
        maxQueue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine decrescente", Integer.valueOf(8),
                maxQueue.top());
        maxQueue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine decrescente", Integer.valueOf(4),
                maxQueue.top());
        maxQueue.pop();
        assertEquals("Gli elementi dovrebbero essere estratti in ordine decrescente", Integer.valueOf(2),
                maxQueue.top());
    }

    @Test
    public void testCustomType() {
        class Person {
            String name;
            int age;

            Person(String name, int age) {
                this.name = name;
                this.age = age;
            }

            @Override
            public String toString() {
                return name + " (" + age + ")";
            }
        }

        PriorityQueue<Person> personQueue = new PriorityQueue<>(
                (p1, p2) -> p1.age - p2.age // Ordinamento per età
        );

        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Bob", 25);
        Person p3 = new Person("Charlie", 35);

        personQueue.push(p1);
        personQueue.push(p2);
        personQueue.push(p3);

        assertEquals("La persona più giovane dovrebbe essere in cima", p2, personQueue.top());
        personQueue.pop();
        assertEquals("La seconda persona più giovane dovrebbe essere in cima dopo", p1, personQueue.top());
        personQueue.pop();
        assertEquals("La persona più anziana dovrebbe essere l'ultima", p3, personQueue.top());
    }

    @Test
    public void testLargeNumberOfElements() {
        // Test con un numero elevato di elementi
        for (int i = 1000; i > 0; i--) {
            queue.push(i);
        }

        // Verifica che gli elementi vengano estratti in ordine crescente
        for (int i = 1; i <= 1000; i++) {
            assertEquals("Gli elementi dovrebbero essere estratti in ordine crescente", Integer.valueOf(i),
                    queue.top());
            queue.pop();
        }

        assertTrue("La coda dovrebbe essere vuota dopo aver estratto tutti gli elementi", queue.empty());
    }

    @Test
    public void testRemoveNonExistent() {
        queue.push(5);
        queue.push(10);
        assertFalse("Remove di elemento non esistente dovrebbe restituire false", queue.remove(7));
        assertEquals("La coda non dovrebbe essere alterata", Integer.valueOf(5), queue.top());
    }

    @Test
    public void testComplexRemoveAndHeapify() {
        // Creazione di una situazione più complessa che richiede un heapify
        queue.push(10);
        queue.push(5);
        queue.push(15);
        queue.push(2);
        queue.push(8);
        queue.push(12);

        // Rimozione di un elemento interno che richiede ribilanciamento
        assertTrue(queue.remove(5));

        // Verifica che l'heap sia ancora valido
        assertEquals(Integer.valueOf(2), queue.top());
        queue.pop();
        assertEquals(Integer.valueOf(8), queue.top());
        queue.pop();
        assertEquals(Integer.valueOf(10), queue.top());
        queue.pop();
        assertEquals(Integer.valueOf(12), queue.top());
        queue.pop();
        assertEquals(Integer.valueOf(15), queue.top());
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullComparator() {
        // Dovrebbe lanciare un'eccezione se il comparator è null
        new PriorityQueue<Integer>(null);
    }
}