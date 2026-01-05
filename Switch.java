class Switch{
	public static void main(String args[])
	{
		System.out.println("Start");
		int choice=2;
		switch(choice){
			case 1:
				{
					System.out.println("Statement1");
					break;
				}

			case 2:
				{
					System.out.println("Statement2");
					break;
				}

			case 3:
				{
					System.out.println("Statement3");
					break;
				}

			default:
				{
					System.out.println("Invalid choice");
				}

		}
		System.out.println("The end");
	}
}