package Pattern01;

public class MaximumPointsYouCanObtainfromCards {
	public static void main(String[] args) {
		System.out.println(maxScore(new int[] {2,2,2}, 2));
		
	}

	// this is proper if the problem statement says take the cards only from the back 
	//where as the problem statement says we can take either from start or end 
	 public static int maxScore(int[] cardPoints, int k) {
	        int sum =0;
	        for(int i=cardPoints.length-1;i>=cardPoints.length - k;i--){
	        	System.out.println(cardPoints[i]);
	            sum = sum+ cardPoints[i];
	            System.out.println(sum);
	        }
	        return sum;
	    }
}
