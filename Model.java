import java.util.ArrayList;

class Model
{
	//ArrayList of Sprite now lets us stick mario in that same list or brick
	//and update themselves. This is called Polymorphism.
	ArrayList<Sprite> sprites;
	int scrollPos;
	Mario mario;
	
	//Model constructor
	Model()
	{
		//mario  = new Mario(this);//Now we have to pass in a model to the new mario object. 'this' is the model in this case
		sprites = new ArrayList<Sprite>(); //Initialized ArrayList of sprites in model constructor
		//sprites.add(mario);//Model update and view draw method can update mario without any problem
		load("map.json");//Load map.json to have bricks ready when running the program
	}
	
	void where_is_mario_currently()
	{
		mario.where_is_mario_currently();//Telling the model where mario is
	}
	
	public void update()
	{
		//This is going to update all the sprites using polymorphism.
		for(int i = 0; i < sprites.size(); i++)
		{
			Sprite s = sprites.get(i);
			//This is supposed to remove things from the map
			boolean clearThis = s.update();
			if(!clearThis)
			{
				sprites.remove(i);
				i--;//decrement by 1 to get coins and update the coins
			}
		}	
	}
	
	void addCoin(int x, int y)
	{
		Coin s = new Coin(x, y, this);
		sprites.add(s);
	}
	
	void addCoinBlock(int x, int y, int h, int w)
	{
		CoinBlock s = new CoinBlock(x, y, h, w, this);
		sprites.add(s);
	}
	
	void addBrick(int x, int y, int w, int h)
	{
		Brick s = new Brick(x, y, w, h, this);
		sprites.add(s);
	}
	
	void unmarshall(Json ob) //The Unmarshall method that will clear the ArrayList of bricks and unmarshall them from Json objects
	{
		sprites.clear();//Throw away any bricks that are already in it
		Json json_sprites = ob.get("sprites");//Getting the list of bricks out of the Json object
		for(int i = 0; i < json_sprites.size(); i++)
		{
			//Sprites s = null;
			Json j = json_sprites.get(i);//Get whatever represents brick
			String str = j.getString("type");//Tells you what type it is in the Json object
			if(str.equals("Mario"))
			{
				Mario m = new Mario(j, this);
				sprites.add(m);
				mario = m;//Assigning this mario to m which m the new mario?
			}
			if(str.equals("Bricks"))
			{
				Brick b = new Brick(j, this);
				sprites.add(b);
			}
			if(str.equals("CoinBlock"))
			{
				CoinBlock c = new CoinBlock(j, this);
				sprites.add(c);
			}
			if(str.equals("Coin"))
			{
				Coin C = new Coin(j, this);
				sprites.add(C);
			}
			
			//sprites.add(s);
		}
	}
	
	Json marshall()//The Marshall method that marshalls the Model class into a Json node
	{
		Json ob = Json.newObject();//New Json object
		Json json_sprites = Json.newList();//New list in Json format
		ob.add("sprites", json_sprites);//Added list to Json object, a list inside a Json object?
		for(int i = 0; i < sprites.size(); i++)// This is running through all the bricks
		{
			Sprite s = sprites.get(i);// Changing all the bricks into Json objects?
			Json j = s.marshall();//Use Json to find it?
			json_sprites.add(j);//Added all the bricks into Model object?
		}
		return ob;//This is suppose to return the master object
	}
	
	//For this method, it is suppose to save however many squares the user draws after S is pressed
	void save(String filename)
	{
		Json ob = marshall();//Marshall this whole model
		ob.save(filename);
	}
	
	//For this method, it is suppose to load the previous squares that were drawn and saved.
	//If the user tries to draw more squares after saving, then once the letter L is pressed,
	//the squares drawn after the save are removed
	void load(String filename)
	{
		Json ob = Json.load(filename);//Unmarshall this whole model
		unmarshall(ob);
		System.out.print("Loading successful\n");//Just to confirm the load method worked
	}
}