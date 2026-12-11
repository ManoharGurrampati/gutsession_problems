package strings;

public class ValidPalindromeLevel2 {

	public static boolean isPalindrome(String str) {
		boolean status = true;
		if (str == null) {
			return false;
		}

		int i = 0, j = str.length() - 1;

		while (i <= j) {
			char firstChar = Character.toLowerCase(str.charAt(i));
			char lastChar = Character.toLowerCase(str.charAt(j));
			if (Character.isLetterOrDigit(firstChar)) {
				if (Character.isLetterOrDigit(lastChar)) {
					if (!(firstChar == lastChar)) {
						return false;
					} else {
						i++;
						j--;
					}
				} else {
					j--;
				}
			} else {
				i++;
			}
		}
		return status;
	}

	public static void main(String[] args) {
		String str = "";
		System.out.println(isPalindrome(str));
	}

}
