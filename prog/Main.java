public class Main
{
	public static void main(String[] args) {
		int[] deck= new int[52];
		int index=0;
		for(int i=0; i<52; i++){
		    deck[index++]=i;
		}
		/*for(int value:deck){
            System.out.printf("%s\n", card(value));
		}*/
		int[]random=new int[deck.length];
		System.arraycopy(deck, 0, random, 0, deck.length);
		for(int i=0; i<deck.length;i++){
		    int randomIndex=(int)(Math.random()*52), t;
		    t=random[randomIndex];
		    random[randomIndex]=deck[i];
		    random[i]=t;
		}
		for(int value:random){
            System.out.printf("%s\n", card(value));
		}
	}
	public static String card(int card){
	    int iSort=card%4;
	    String sSort="";
	    switch(iSort){
	        case 0: sSort=" of Clubs";break;
	        case 1: sSort=" of Hearts";break;
	        case 2: sSort=" of Spades";break;
	        case 3: sSort=" of Diamonds";break;
	    }
	    int iNumber=card/4;
	    String sNumber="";
	    switch(iNumber){
	        case 0: sNumber="Ace";break;
	        case 10: sNumber="Jack";break;
	        case 11: sNumber="Queen";break;
	        case 12: sNumber="King";break;
	        default: sNumber=""+(iNumber+1); break;
	    }
	    return (sNumber+sSort);
	}
}
