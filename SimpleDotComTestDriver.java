//package sinkDotCom;

class SimpleDotComTestDriver {
    public static void main(String[] args) {
        SimpleDotCom dot = new SimpleDotCom();
        int[] locations = {2, 3, 4};
        dot.setLocationCells(locations);
        String userGuess = "2";
        String result = dot.checkYourself(userGuess);
        System.out.println(result);
        // String testResult = "Failed";
        // if(result.equals("hit")){
        //     testResult = "Passed";  
        // }
        // System.out.println(testResult);
    }
}