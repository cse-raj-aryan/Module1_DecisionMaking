class IfElseIfTask{
	public static void main(String args[])
	{
		char signal='y';
		if(signal=='y'||signal=='Y')
		{
			System.out.println("Please Stop! Have some patience");
		}
		else if(signal=='R'||signal=='r')
		{
			System.out.println("please get set ready!");
		}
		else if(signal=='G'||signal=='g')
		{
			System.out.println("please get lost! have some ethics");
		}
		else{
			System.out.println("Do whatever you want to do");
		}
	}
}