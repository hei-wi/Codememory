import java.util.ArrayList;

class Ingredient{
	private String name;
	private int amount;
	
	
	
	public void setIngredient(String name,int amount) {
		this.name = name;
		this.amount =amount;
	
	}
	
	public Ingredient(String name,int amount) {
		this.name = name;
		this.amount = amount;
		
	}
	
	public Ingredient() {
		
	}
	
	
//	@Override
//	public String toString() {
//		return getClass().getName() + "@" + Integer.toHexString(hashCode());
//	}
	
	@Override
	public String toString() {

		return name + ":" + amount + "ml";
	}

	
}


public class Exp56_1 {
	public static void main(String[] args) {
		Ingredient recipe1 = new Ingredient();
		
		recipe1.setIngredient("砂糖", 100);
		
		Ingredient recipe2 = new Ingredient();
		recipe2.setIngredient("無糖バター",50);
		
		ArrayList<Ingredient>recipeList = new ArrayList<>();
		recipeList.add(recipe1);
		recipeList.add(recipe2);
		
		Ingredient recipe3 = new Ingredient("牛乳", 150); 
		Ingredient recipe4 = new Ingredient("はちみつ", 30); 
		
		recipeList.add(recipe3); 
		recipeList.add(recipe4); 
		
		recipeList.add(new Ingredient("牛乳", 150)); 
		recipeList.add(new Ingredient("にんにく",1000));
		recipeList.add(new Ingredient("ワイン",50000));
		
		
		System.out.println(recipeList);
		
		
	}
}
