
public class Main {

	public static void main(String[] args) {
		Juice J=new Juice();
		Juice juice2=new Juice();
		Tea T=new Tea();
		Coffee C=new Coffee();
		
		juice2.name="モンスターエナジー";
		juice2.price=230;
		
		System.out.println("商品名："+J.name+"/価格："+J.price+"円");
		System.out.println("商品名："+T.name+"/価格："+T.price+"円");
		System.out.println("商品名："+C.name+"/価格："+C.price+"円");
		System.out.println("商品名："+juice2.name+"/価格："+juice2.price+"円");
	}

}

class Juice{
	String name ="オレンジジュース";
	int price=160;
}
class Tea{
	String name="やかんの麦茶";
	int price=80;
}
class Coffee{
	String name="コーヒー";
	int price =120;
}