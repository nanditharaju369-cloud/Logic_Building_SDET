package Coding_2026;

public class Days_Streak_IBM {

	public static void main(String[] args) {
		String[] days=
			{"YYY",
			  "YYY",
			  "NNY",
			  "YYY",
			  "YYY",
			  "YYY"
			};
		
		
		int current_streak=0;
		int max_streak=0;
		
		for(String day:days) {
			
			if(!day.contains("N")) {
				current_streak++;
				max_streak=Math.max(current_streak, max_streak);
			}
			
			else {
				current_streak=0;
			}
		}
		System.out.println(max_streak);

	}

}
