import java.util.*;

/**
 * Java Programming Examples - Complete DSA Guide
 * 35 Topics with Runnable Code Examples
 * Including Multithreading & Streams
 */
public class JavaExamples {

    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("    ☕ JAVA PROGRAMMING EXAMPLES - COMPLETE DSA GUIDE");
        System.out.println("=".repeat(60));

        // Uncomment the section you want to test

        // BASICS (1-7)
        helloWorld();
        // variablesDemo();
        // conditionalDemo();
        // loopsDemo();
        // patternsDemo();
        // methodsDemo();
        // practiceProblems();

        // DATA STRUCTURES BASICS (8-11)
        // arraysDemo();
        // twoDArraysDemo();
        // stringsDemo();
        // stringBuilderDemo();

        // ALGORITHMS (12-16)
        // bitManipulationDemo();
        // sortingDemo();
        // advancedSortingDemo();
        // recursionDemo();
        // backtrackingDemo();

        // OOP & COLLECTIONS (17-20)
        // oopDemo();
        // arrayListDemo();
        // linkedListDemo();
        // stackDemo();

        // ADVANCED DSA (21-25)
        // queueDemo();
        // binaryTreeDemo();
        // hashDemo();
        // trieDemo();
        // graphDemo();

        // ADVANCED JAVA (34-35)
        // multithreadingDemo();
        // streamsDemo();
    }

    // ============================================================
    // 1. HELLO WORLD
    // ============================================================
    public static void helloWorld() {
        System.out.println("\n--- 1. Hello World ---");
        System.out.println("Hello World!");
        System.out.println("Welcome to Java Programming!");
    }

    // ============================================================
    // 2. VARIABLES & DATA TYPES
    // ============================================================
    public static void variablesDemo() {
        System.out.println("\n--- 2. Variables & Data Types ---");

        byte myByte = 100;
        short myShort = 1000;
        int myInt = 50000;
        long myLong = 999999999L;
        float myFloat = 3.14f;
        double myDouble = 3.14159265;
        char myChar = 'A';
        boolean myBool = true;

        System.out.println("byte: " + myByte);
        System.out.println("short: " + myShort);
        System.out.println("int: " + myInt);
        System.out.println("long: " + myLong);
        System.out.println("float: " + myFloat);
        System.out.println("double: " + myDouble);
        System.out.println("char: " + myChar);
        System.out.println("boolean: " + myBool);

        String name = "Aman";
        int[] marks = {97, 98, 95};
        System.out.println("\nString: " + name);
        System.out.println("Array: " + marks[0] + ", " + marks[1] + ", " + marks[2]);

        final float PI = 3.14F;
        System.out.println("\nConstant PI = " + PI);
    }

    // ============================================================
    // 3. CONDITIONAL STATEMENTS
    // ============================================================
    public static void conditionalDemo() {
        System.out.println("\n--- 3. Conditional Statements ---");

        int age = 20;
        if (age > 18) {
            System.out.println(age + " is an adult");
        } else {
            System.out.println(age + " is not an adult");
        }

        int day = 3;
        switch (day) {
            case 1: System.out.println("Monday"); break;
            case 2: System.out.println("Tuesday"); break;
            case 3: System.out.println("Wednesday"); break;
            default: System.out.println("Other day");
        }
    }

    // ============================================================
    // 4. LOOPS
    // ============================================================
    public static void loopsDemo() {
        System.out.println("\n--- 4. Loops ---");

        System.out.print("For Loop: ");
        for (int i = 1; i <= 5; i++) System.out.print(i + " ");
        System.out.println();

        System.out.print("While Loop: ");
        int j = 1;
        while (j <= 5) { System.out.print(j + " "); j++; }
        System.out.println();

        System.out.print("Do-While: ");
        int k = 1;
        do { System.out.print(k + " "); k++; } while (k <= 5);
        System.out.println();
    }

    // ============================================================
    // 5. PATTERNS
    // ============================================================
    public static void patternsDemo() {
        System.out.println("\n--- 5. Patterns ---");
        int n = 5;

        System.out.println("Half Pyramid:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("* ");
            System.out.println();
        }

        System.out.println("\nDiamond:");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) System.out.print(" ");
            for (int j = 1; j <= 2 * i - 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // 6. METHODS
    // ============================================================
    public static void methodsDemo() {
        System.out.println("\n--- 6. Methods ---");
        System.out.println("Sum of 10 + 20 = " + sum(10, 20));
        System.out.println("5! = " + factorial(5));
        System.out.println("Is 17 prime? " + isPrime(17));
    }

    public static int sum(int a, int b) { return a + b; }
    public static int factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++)
            if (n % i == 0) return false;
        return true;
    }

    // ============================================================
    // 7. PRACTICE PROBLEMS
    // ============================================================
    public static void practiceProblems() {
        System.out.println("\n--- 7. Practice Problems ---");
        System.out.println("Average of 10,20,30: " + (10 + 20 + 30) / 3);
        System.out.println("GCD of 48,18: " + gcd(48, 18));
        System.out.print("Fibonacci (10 terms): ");
        printFibonacci(10);
    }

    public static int gcd(int a, int b) {
        while (a != b) { if (a > b) a -= b; else b -= a; }
        return a;
    }

    public static void printFibonacci(int n) {
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int temp = b; b = a + b; a = temp;
        }
        System.out.println();
    }

    // ============================================================
    // 8. ARRAYS
    // ============================================================
    public static void arraysDemo() {
        System.out.println("\n--- 8. Arrays ---");
        int[] arr = {10, 20, 30, 40, 50};

        System.out.print("Array: ");
        for (int num : arr) System.out.print(num + " ");
        System.out.println();

        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        for (int num : arr) {
            if (num > max) max = num;
            if (num < min) min = num;
        }
        System.out.println("Max: " + max + ", Min: " + min);

        // Linear search
        int target = 30, index = -1;
        for (int i = 0; i < arr.length; i++)
            if (arr[i] == target) { index = i; break; }
        System.out.println("Index of " + target + ": " + index);
    }

    // ============================================================
    // 9. 2D ARRAYS
    // ============================================================
    public static void twoDArraysDemo() {
        System.out.println("\n--- 9. 2D Arrays ---");
        int[][] matrix = {{1,2,3}, {4,5,6}, {7,8,9}};

        System.out.println("Matrix:");
        for (int[] row : matrix) {
            for (int val : row) System.out.print(val + " ");
            System.out.println();
        }

        System.out.print("\nSpiral: ");
        printSpiral(matrix);
    }

    public static void printSpiral(int[][] m) {
        int rs = 0, re = m.length - 1, cs = 0, ce = m[0].length - 1;
        while (rs <= re && cs <= ce) {
            for (int j = cs; j <= ce; j++) System.out.print(m[rs][j] + " ");
            rs++;
            for (int i = rs; i <= re; i++) System.out.print(m[i][ce] + " ");
            ce--;
            if (rs <= re) { for (int j = ce; j >= cs; j--) System.out.print(m[re][j] + " "); re--; }
            if (cs <= ce) { for (int i = re; i >= rs; i--) System.out.print(m[i][cs] + " "); cs++; }
        }
        System.out.println();
    }

    // ============================================================
    // 10. STRINGS
    // ============================================================
    public static void stringsDemo() {
        System.out.println("\n--- 10. Strings ---");
        String s = "Hello World";
        System.out.println("String: " + s);
        System.out.println("Length: " + s.length());
        System.out.println("Char at 0: " + s.charAt(0));
        System.out.println("Substring(0,5): " + s.substring(0, 5));
        System.out.println("Equals 'Hello World': " + s.equals("Hello World"));
    }

    // ============================================================
    // 11. STRINGBUILDER
    // ============================================================
    public static void stringBuilderDemo() {
        System.out.println("\n--- 11. StringBuilder ---");
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");
        System.out.println("After append: " + sb);
        sb.insert(5, ",");
        System.out.println("After insert: " + sb);
        sb.delete(5, 6);
        System.out.println("After delete: " + sb);

        // Reverse
        StringBuilder rev = new StringBuilder("HelloWorld");
        for (int i = 0; i < rev.length() / 2; i++) {
            char temp = rev.charAt(i);
            rev.setCharAt(i, rev.charAt(rev.length() - 1 - i));
            rev.setCharAt(rev.length() - 1 - i, temp);
        }
        System.out.println("Reversed: " + rev);
    }

    // ============================================================
    // 12. BIT MANIPULATION
    // ============================================================
    public static void bitManipulationDemo() {
        System.out.println("\n--- 12. Bit Manipulation ---");
        int n = 5;
        System.out.println("n = " + n + " (binary: " + Integer.toBinaryString(n) + ")");

        // Get bit
        int pos = 2;
        System.out.println("Bit at pos " + pos + ": " + ((n & (1 << pos)) != 0 ? 1 : 0));

        // Set bit
        int setResult = n | (1 << 1);
        System.out.println("After setting bit 1: " + setResult);

        // Clear bit
        int clearResult = n & ~(1 << 2);
        System.out.println("After clearing bit 2: " + clearResult);

        System.out.println("Is 8 power of 2? " + ((8 & 7) == 0));
        System.out.println("Count 1s in 7: " + Integer.bitCount(7));
    }

    // ============================================================
    // 13. BASIC SORTING
    // ============================================================
    public static void sortingDemo() {
        System.out.println("\n--- 13. Basic Sorting ---");
        int[] arr = {64, 34, 25, 12, 22};
        System.out.print("Original: "); printArray(arr);

        // Bubble Sort
        int[] bubble = arr.clone();
        for (int i = 0; i < bubble.length - 1; i++)
            for (int j = 0; j < bubble.length - i - 1; j++)
                if (bubble[j] > bubble[j + 1])
                    { int t = bubble[j]; bubble[j] = bubble[j+1]; bubble[j+1] = t; }
        System.out.print("Bubble Sort: "); printArray(bubble);

        // Selection Sort
        int[] sel = arr.clone();
        for (int i = 0; i < sel.length - 1; i++) {
            int min = i;
            for (int j = i + 1; j < sel.length; j++)
                if (sel[j] < sel[min]) min = j;
            int t = sel[min]; sel[min] = sel[i]; sel[i] = t;
        }
        System.out.print("Selection Sort: "); printArray(sel);
    }

    public static void printArray(int[] a) {
        for (int x : a) System.out.print(x + " ");
        System.out.println();
    }

    // ============================================================
    // 14. ADVANCED SORTING
    // ============================================================
    public static void advancedSortingDemo() {
        System.out.println("\n--- 14. Advanced Sorting ---");
        int[] arr = {64, 34, 25, 12, 22, 11, 90};

        int[] mergeArr = arr.clone();
        mergeSort(mergeArr, 0, mergeArr.length - 1);
        System.out.print("Merge Sort: "); printArray(mergeArr);

        int[] quickArr = arr.clone();
        quickSort(quickArr, 0, quickArr.length - 1);
        System.out.print("Quick Sort: "); printArray(quickArr);
    }

    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int mid = (l + r) / 2;
            mergeSort(arr, l, mid);
            mergeSort(arr, mid + 1, r);
            merge(arr, l, mid, r);
        }
    }

    public static void merge(int[] arr, int l, int mid, int r) {
        int[] left = Arrays.copyOfRange(arr, l, mid + 1);
        int[] right = Arrays.copyOfRange(arr, mid + 1, r + 1);
        int i = 0, j = 0, k = l;
        while (i < left.length && j < right.length)
            arr[k++] = (left[i] <= right[j]) ? left[i++] : right[j++];
        while (i < left.length) arr[k++] = left[i++];
        while (j < right.length) arr[k++] = right[j++];
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high], i = low - 1;
        for (int j = low; j < high; j++)
            if (arr[j] < pivot) { i++; int t = arr[i]; arr[i] = arr[j]; arr[j] = t; }
        int t = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = t;
        return i + 1;
    }

    // ============================================================
    // 15. RECURSION
    // ============================================================
    public static void recursionDemo() {
        System.out.println("\n--- 15. Recursion ---");
        System.out.print("Print 5 to 1: "); printDesc(5); System.out.println();
        System.out.println("Sum 1 to 5: " + sumN(5));
        System.out.println("5! = " + factRec(5));
        System.out.println("2^10 = " + power(2, 10));
    }

    public static void printDesc(int n) {
        if (n == 0) return;
        System.out.print(n + " ");
        printDesc(n - 1);
    }

    public static int sumN(int n) {
        return (n == 0) ? 0 : n + sumN(n - 1);
    }

    public static int factRec(int n) {
        return (n <= 1) ? 1 : n * factRec(n - 1);
    }

    public static int power(int x, int n) {
        if (n == 0) return 1;
        int half = power(x, n / 2);
        return (n % 2 == 0) ? half * half : x * half * half;
    }

    // ============================================================
    // 16. BACKTRACKING
    // ============================================================
    public static void backtrackingDemo() {
        System.out.println("\n--- 16. Backtracking ---");

        System.out.println("Permutations of 'abc':");
        permutations("abc", "");

        System.out.println("\n4-Queens Solution:");
        solveNQueens(4);
    }

    public static void permutations(String str, String perm) {
        if (str.isEmpty()) { System.out.println(perm); return; }
        for (int i = 0; i < str.length(); i++) {
            String newStr = str.substring(0, i) + str.substring(i + 1);
            permutations(newStr, perm + str.charAt(i));
        }
    }

    public static void solveNQueens(int n) {
        char[][] board = new char[n][n];
        for (char[] row : board) Arrays.fill(row, '.');
        placeQueens(board, 0);
    }

    public static void placeQueens(char[][] board, int col) {
        if (col == board.length) { printBoard(board); return; }
        for (int row = 0; row < board.length; row++) {
            if (isSafeQueen(board, row, col)) {
                board[row][col] = 'Q';
                placeQueens(board, col + 1);
                board[row][col] = '.';
            }
        }
    }

    public static boolean isSafeQueen(char[][] board, int row, int col) {
        for (int j = 0; j < col; j++) if (board[row][j] == 'Q') return false;
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) if (board[i][j] == 'Q') return false;
        for (int i = row, j = col; i < board.length && j >= 0; i++, j--) if (board[i][j] == 'Q') return false;
        return true;
    }

    public static void printBoard(char[][] board) {
        for (char[] row : board) {
            for (char c : row) System.out.print(c + " ");
            System.out.println();
        }
        System.out.println();
    }

    // ============================================================
    // 17. OOP CONCEPTS
    // ============================================================
    public static void oopDemo() {
        System.out.println("\n--- 17. OOP Concepts ---");

        // Using inner class for demo
        Student s1 = new Student("Aman", 24);
        s1.getInfo();

        Student s2 = new Student("Shradha", 22);
        s2.getInfo();
    }

    static class Student {
        String name;
        int age;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        void getInfo() {
            System.out.println("Name: " + name + ", Age: " + age);
        }
    }

    // ============================================================
    // 18. ARRAYLIST
    // ============================================================
    public static void arrayListDemo() {
        System.out.println("\n--- 18. ArrayList ---");

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(5);
        System.out.println("After add: " + list);

        list.add(1, 2);
        System.out.println("After add(1, 2): " + list);

        list.set(0, 0);
        System.out.println("After set(0, 0): " + list);

        list.remove(0);
        System.out.println("After remove(0): " + list);

        System.out.println("Size: " + list.size());

        Collections.sort(list);
        System.out.println("After sort: " + list);

        System.out.print("Loop: ");
        for (int num : list) System.out.print(num + " ");
        System.out.println();
    }

    // ============================================================
    // 19. LINKED LIST
    // ============================================================
    public static void linkedListDemo() {
        System.out.println("\n--- 19. LinkedList ---");

        LinkedList<String> list = new LinkedList<>();
        list.addFirst("First");
        list.addLast("Last");
        list.add(1, "Middle");
        System.out.println("List: " + list);

        System.out.println("Get(0): " + list.get(0));
        System.out.println("Size: " + list.size());

        list.removeFirst();
        list.removeLast();
        System.out.println("After remove first/last: " + list);

        // Custom linked list demo
        System.out.println("\n-- Custom Linked List --");
        MyLinkedList myList = new MyLinkedList();
        myList.addFirst(3);
        myList.addFirst(2);
        myList.addFirst(1);
        myList.addLast(4);
        System.out.print("Custom List: ");
        myList.printList();

        myList.reverse();
        System.out.print("Reversed: ");
        myList.printList();
    }

    static class MyLinkedList {
        Node head;

        class Node {
            int data;
            Node next;
            Node(int d) { data = d; next = null; }
        }

        void addFirst(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        void addLast(int data) {
            Node newNode = new Node(data);
            if (head == null) { head = newNode; return; }
            Node curr = head;
            while (curr.next != null) curr = curr.next;
            curr.next = newNode;
        }

        void printList() {
            Node curr = head;
            while (curr != null) {
                System.out.print(curr.data + " -> ");
                curr = curr.next;
            }
            System.out.println("null");
        }

        void reverse() {
            Node prev = null, curr = head;
            while (curr != null) {
                Node next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            head = prev;
        }
    }

    // ============================================================
    // 20. STACK
    // ============================================================
    public static void stackDemo() {
        System.out.println("\n--- 20. Stack ---");

        Stack<Integer> stack = new Stack<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        System.out.println("Stack: " + stack);

        System.out.println("Pop: " + stack.pop());
        System.out.println("Peek: " + stack.peek());
        System.out.println("Size: " + stack.size());
        System.out.println("Is Empty: " + stack.isEmpty());

        // Push at bottom
        Stack<Integer> s = new Stack<>();
        s.push(1); s.push(2); s.push(3);
        System.out.println("\nBefore pushAtBottom: " + s);
        pushAtBottom(s, 0);
        System.out.println("After pushAtBottom(0): " + s);

        // Reverse stack
        Stack<Integer> s2 = new Stack<>();
        s2.push(1); s2.push(2); s2.push(3);
        System.out.println("\nBefore reverse: " + s2);
        reverseStack(s2);
        System.out.println("After reverse: " + s2);
    }

    public static void pushAtBottom(Stack<Integer> s, int data) {
        if (s.isEmpty()) { s.push(data); return; }
        int top = s.pop();
        pushAtBottom(s, data);
        s.push(top);
    }

    public static void reverseStack(Stack<Integer> s) {
        if (s.isEmpty()) return;
        int top = s.pop();
        reverseStack(s);
        pushAtBottom(s, top);
    }

    // ============================================================
    // 21. QUEUE
    // ============================================================
    public static void queueDemo() {
        System.out.println("\n--- 21. Queue ---");

        Queue<Integer> q = new LinkedList<>();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println("Queue: " + q);

        System.out.println("Remove (dequeue): " + q.remove());
        System.out.println("Peek (front): " + q.peek());
        System.out.println("Is Empty: " + q.isEmpty());

        // Using ArrayDeque
        Queue<Integer> q2 = new ArrayDeque<>();
        q2.add(10);
        q2.add(20);
        q2.add(30);
        System.out.println("\nArrayDeque: " + q2);

        while (!q2.isEmpty()) {
            System.out.print(q2.remove() + " ");
        }
        System.out.println();
    }

    // ============================================================
    // 22. BINARY TREE
    // ============================================================
    public static void binaryTreeDemo() {
        System.out.println("\n--- 22. Binary Tree ---");

        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        root.left.right = new TreeNode(5);
        root.right.right = new TreeNode(6);

        System.out.print("Preorder: ");
        preorder(root);
        System.out.println();

        System.out.print("Inorder: ");
        inorder(root);
        System.out.println();

        System.out.print("Postorder: ");
        postorder(root);
        System.out.println();

        System.out.println("Height: " + treeHeight(root));
        System.out.println("Node Count: " + countNodes(root));
        System.out.println("Sum of Nodes: " + sumNodes(root));
    }

    static class TreeNode {
        int data;
        TreeNode left, right;
        TreeNode(int d) { data = d; left = right = null; }
    }

    public static void preorder(TreeNode root) {
        if (root == null) return;
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);
        System.out.print(root.data + " ");
        inorder(root.right);
    }

    public static void postorder(TreeNode root) {
        if (root == null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data + " ");
    }

    public static int treeHeight(TreeNode root) {
        if (root == null) return 0;
        return Math.max(treeHeight(root.left), treeHeight(root.right)) + 1;
    }

    public static int countNodes(TreeNode root) {
        if (root == null) return 0;
        return countNodes(root.left) + countNodes(root.right) + 1;
    }

    public static int sumNodes(TreeNode root) {
        if (root == null) return 0;
        return sumNodes(root.left) + sumNodes(root.right) + root.data;
    }

    // ============================================================
    // 23. HASHSET & HASHMAP
    // ============================================================
    public static void hashDemo() {
        System.out.println("\n--- 23. HashSet & HashMap ---");

        // HashSet
        HashSet<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(1); // Duplicate ignored
        System.out.println("HashSet: " + set);
        System.out.println("Contains 2: " + set.contains(2));
        set.remove(1);
        System.out.println("After remove(1): " + set);

        // HashMap
        HashMap<String, Integer> map = new HashMap<>();
        map.put("India", 190);
        map.put("China", 200);
        map.put("US", 50);
        System.out.println("\nHashMap: " + map);
        System.out.println("Get India: " + map.get("India"));
        System.out.println("Contains US: " + map.containsKey("US"));

        System.out.print("Keys: ");
        for (String key : map.keySet()) {
            System.out.print(key + " ");
        }
        System.out.println();
    }

    // ============================================================
    // 24. TRIE
    // ============================================================
    public static void trieDemo() {
        System.out.println("\n--- 24. Trie (Prefix Tree) ---");

        Trie trie = new Trie();
        String[] words = {"the", "a", "there", "their", "any", "thee"};

        for (String word : words) {
            trie.insert(word);
            System.out.println("Inserted: " + word);
        }

        System.out.println("\nSearch 'thee': " + trie.search("thee"));
        System.out.println("Search 'thor': " + trie.search("thor"));
        System.out.println("StartsWith 'the': " + trie.startsWith("the"));
        System.out.println("StartsWith 'thi': " + trie.startsWith("thi"));
    }

    static class Trie {
        TrieNode root = new TrieNode();

        class TrieNode {
            TrieNode[] children = new TrieNode[26];
            boolean endOfWord = false;
        }

        void insert(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null)
                    curr.children[idx] = new TrieNode();
                curr = curr.children[idx];
            }
            curr.endOfWord = true;
        }

        boolean search(String word) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return false;
                curr = curr.children[idx];
            }
            return curr.endOfWord;
        }

        boolean startsWith(String prefix) {
            TrieNode curr = root;
            for (char c : prefix.toCharArray()) {
                int idx = c - 'a';
                if (curr.children[idx] == null) return false;
                curr = curr.children[idx];
            }
            return true;
        }
    }

    // ============================================================
    // 25. GRAPH (BFS & DFS)
    // ============================================================
    public static void graphDemo() {
        System.out.println("\n--- 25. Graph (BFS & DFS) ---");

        int V = 7;
        ArrayList<ArrayList<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < V; i++) graph.add(new ArrayList<>());

        // Build graph
        addEdge(graph, 0, 1);
        addEdge(graph, 0, 2);
        addEdge(graph, 1, 3);
        addEdge(graph, 2, 4);
        addEdge(graph, 3, 4);
        addEdge(graph, 3, 5);
        addEdge(graph, 4, 5);
        addEdge(graph, 5, 6);

        System.out.print("BFS from 0: ");
        bfs(graph, V, 0);
        System.out.println();

        System.out.print("DFS from 0: ");
        dfs(graph, 0, new boolean[V]);
        System.out.println();
    }

    public static void addEdge(ArrayList<ArrayList<Integer>> graph, int u, int v) {
        graph.get(u).add(v);
        graph.get(v).add(u); // For undirected graph
    }

    public static void bfs(ArrayList<ArrayList<Integer>> graph, int V, int src) {
        boolean[] visited = new boolean[V];
        Queue<Integer> q = new LinkedList<>();
        q.add(src);

        while (!q.isEmpty()) {
            int curr = q.remove();
            if (!visited[curr]) {
                System.out.print(curr + " ");
                visited[curr] = true;
                for (int neighbor : graph.get(curr)) {
                    if (!visited[neighbor]) q.add(neighbor);
                }
            }
        }
    }

    public static void dfs(ArrayList<ArrayList<Integer>> graph, int curr, boolean[] visited) {
        if (visited[curr]) return;
        System.out.print(curr + " ");
        visited[curr] = true;
        for (int neighbor : graph.get(curr)) {
            dfs(graph, neighbor, visited);
        }
    }

    // ==================== MULTITHREADING ====================
    public static void multithreadingDemo() {
        System.out.println("\n📚 MULTITHREADING DEMO");
        System.out.println("=".repeat(40));

        // 1. Creating thread by extending Thread
        Thread t1 = new Thread() {
            @Override
            public void run() {
                for (int i = 1; i <= 3; i++) {
                    System.out.println("Thread 1: " + i);
                    try { Thread.sleep(100); } catch (Exception e) {}
                }
            }
        };

        // 2. Creating thread using Runnable (Lambda)
        Thread t2 = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                System.out.println("Thread 2: " + i);
                try { Thread.sleep(100); } catch (Exception e) {}
            }
        });

        System.out.println("Starting threads...");
        t1.start();
        t2.start();

        try {
            t1.join();  // Wait for t1 to finish
            t2.join();  // Wait for t2 to finish
        } catch (InterruptedException e) {}

        System.out.println("Both threads completed!");

        // 3. Synchronized counter
        Counter counter = new Counter();
        Thread[] threads = new Thread[5];
        for (int i = 0; i < 5; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.increment();
                }
            });
            threads[i].start();
        }

        try {
            for (Thread t : threads) t.join();
        } catch (InterruptedException e) {}

        System.out.println("Counter value (should be 5000): " + counter.getCount());
    }

    static class Counter {
        private int count = 0;

        public synchronized void increment() {
            count++;
        }

        public int getCount() {
            return count;
        }
    }

    // ==================== JAVA STREAMS ====================
    public static void streamsDemo() {
        System.out.println("\n🌊 JAVA STREAMS DEMO");
        System.out.println("=".repeat(40));

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 1. filter - keep even numbers
        System.out.print("Even numbers: ");
        numbers.stream()
            .filter(n -> n % 2 == 0)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 2. map - square each number
        System.out.print("Squared: ");
        numbers.stream()
            .map(n -> n * n)
            .forEach(n -> System.out.print(n + " "));
        System.out.println();

        // 3. reduce - sum all
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        // 4. collect to List
        List<Integer> evenSquares = numbers.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * n)
            .toList();
        System.out.println("Even squares: " + evenSquares);

        // 5. Working with Strings
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "David", "Anna");

        System.out.println("\nNames starting with 'A': " +
            names.stream()
                .filter(s -> s.startsWith("A"))
                .toList());

        System.out.println("Names in uppercase: " +
            names.stream()
                .map(String::toUpperCase)
                .toList());

        System.out.println("Names sorted by length: " +
            names.stream()
                .sorted(Comparator.comparingInt(String::length))
                .toList());

        // 6. Statistics
        IntSummaryStatistics stats = numbers.stream()
            .mapToInt(Integer::intValue)
            .summaryStatistics();
        System.out.println("\nStatistics:");
        System.out.println("  Min: " + stats.getMin());
        System.out.println("  Max: " + stats.getMax());
        System.out.println("  Avg: " + stats.getAverage());
        System.out.println("  Sum: " + stats.getSum());

        // 7. groupingBy
        Map<Integer, List<String>> byLength = names.stream()
            .collect(java.util.stream.Collectors.groupingBy(String::length));
        System.out.println("\nGrouped by length: " + byLength);

        // 8. anyMatch, allMatch
        boolean hasLongName = names.stream().anyMatch(s -> s.length() > 5);
        System.out.println("Any name > 5 chars? " + hasLongName);

        // 9. Optional
        Optional<String> first = names.stream()
            .filter(s -> s.startsWith("Z"))
            .findFirst();
        System.out.println("First name starting with Z: " + first.orElse("Not found"));

        // 10. Distinct
        List<Integer> withDupes = Arrays.asList(1, 2, 2, 3, 3, 3, 4);
        System.out.println("Distinct: " + withDupes.stream().distinct().toList());
    }
}
