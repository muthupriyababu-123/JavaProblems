package HomeworkProblems;

public class LongestNonRepeatingString {

	public static void main(String[] args) {
		String s = "abcabcbb";
        String longest = "";
        for(int i=0; i<s.length(); i++) {
            String temp = "";
            for(int j=i; j<s.length(); j++) {
                char ch = s.charAt(j);
                if(temp.indexOf(ch) != -1) {
                    break;
                }
                temp = temp + ch;
                if(temp.length() > longest.length()) {
                    longest = temp;
                }
            }
        }

        System.out.println("Longest Substring: " + longest);
        System.out.println("Length: " + longest.length());

	}

}
