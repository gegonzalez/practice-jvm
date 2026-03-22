import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PreOrderTreeTest {

    @Test
    public void testPreOrderTraversal() {
        Node root = null;
        root = PreOrderTree.insert(root, 3);
        root = PreOrderTree.insert(root, 5);
        root = PreOrderTree.insert(root, 2);
        root = PreOrderTree.insert(root, 1);
        root = PreOrderTree.insert(root, 4);
        root = PreOrderTree.insert(root, 6);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        try {
            PreOrderTree.preOrder(root);
            System.out.println(); // trailing newline like typical console solutions
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("3 2 1 5 4 6 \n", outContent.toString());
    }

    @Test
    void testInOrderTraversal_1_2_3_4_5_6() {
        Node root = null;
        root = PreOrderTree.insert(root, 1);
        root = PreOrderTree.insert(root, 2);
        root = PreOrderTree.insert(root, 5);
        root = PreOrderTree.insert(root, 3);
        root = PreOrderTree.insert(root, 6);
        root = PreOrderTree.insert(root, 4);

        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outContent));
        try {
            PreOrderTree.inOrder(root); // use in-order traversal here
        } finally {
            System.setOut(originalOut);
        }

        assertEquals("1 2 3 4 5 6 ", outContent.toString());
    }
}
