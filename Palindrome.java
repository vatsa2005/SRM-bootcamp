public class Palindrome
{
    public static boolean palindromeCheck(String s) {
        int strt = 0, end = s.length() - 1;
        while(strt <= end) {
            if(s.charAt(strt) == s.charAt(end)) {
            strt ++;
            end --;
            } else {
                return false;
            }
        }
        return true;
    }
	public static void main(String[] args) {
		System.out.println("Hello World");
		boolean res = palindromeCheck("abbbba");
		System.out.println(res);
	}
}
