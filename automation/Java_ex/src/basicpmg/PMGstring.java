package basicpmg;

public class PMGstring {
	public static void main(String[]args) {
		String st = new String("Sowmya PoKURI");
		int length = st.length();	//Length
		System.out.println(length);
		System.out.println("Sowmya into Uppercase: " +st.toUpperCase());		//Upper case
		System.out.println(st.toLowerCase());		//Lower case
		System.out.println(st.charAt(3));		//character index value
		System.out.println(st.indexOf("Sowmya"));		//index of String 
		System.out.println(st.concat(" Snidha"));		//Concatination
		System.out.println(st.replace("PoKURI","SNIGDHA"));
	}

}
