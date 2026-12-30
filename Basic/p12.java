class Demo{
	private static void main(String[] args){
		System.out.println("Print Hello");
		
		Codex chavi= new Codex();
		chavi.fun();
	}
}

class Codex{
	public static void main(String[] args){
		System.out.println("hello main from codex");
	
		Codex chavi= new Codex();
		chavi.fun();
	}

	void fun(){
		System.out.println("in codex fun");
	}
}