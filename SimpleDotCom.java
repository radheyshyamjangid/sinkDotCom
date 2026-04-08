
public class SimpleDotCom {
    private int[] locationCell;
    private int numOfHits = 0;

   
    public String checkYourself(String userGuess){
        int guess = Integer.parseInt(userGuess);
        String result = "miss";
        for(int i : locationCell){
            if(guess == i){
                result = "hit";
                numOfHits++;
                break;
            }
        }
        if(numOfHits == locationCell.length) result = "kill";
                //else result = "hit";
            
        System.out.println(result  );
        return result;
    }

    public void setLocationCells(int[] locationCell) {
        this.locationCell = locationCell;
    }

}
