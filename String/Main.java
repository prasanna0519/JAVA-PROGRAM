package String;

public class Main {

	public static void main(String[] args) {
		String str="PRASANNA DEVI ";
		String str1="PRASANNA DEVI ";
		int len=str.length();//length 
		System.out.println(len);
		
		String up = str.toLowerCase();
		System.out.println(up);
		
		String sub=str.substring(9);
		System.out.println(sub);
		
		String replace=str.replace("E","e");
		System.out.println(replace);
		
		String trim=str.trim();
		System.out.println(trim);
		
		boolean start = str.startsWith("PR");
		System.out.println(start);
		
		boolean end = str.endsWith("VI ");
		System.out.println(end);
		
		char Single = str.charAt(1);
		System.out.println(Single);
		
		int Single1 = str.indexOf("R");
		System.out.println(Single1);
		
		boolean compare=str.equals(str1);
		System.out.println(compare);
		
		String result=str.concat(str1);
	    System.out.println(result);
		
		
		
		
		
	}

}
