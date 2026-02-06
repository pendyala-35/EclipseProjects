package QuizQuestionFromChrome;

public class Quiz5 {
	public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("abcdef"); // 1. Initialize StringBuilder
        for (int i = 1; i < sb.length(); i += 2) {      // 2. Loop through odd indices
            sb.setCharAt(i, (char) (sb.charAt(i) - 1)); // 3. Decrement character at current odd index
        }
        System.out.println(sb);                         // 4. Print the modified StringBuilder
    }
	
}