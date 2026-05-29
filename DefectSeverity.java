package qaportfolio;
/**
 * Defect Severity Analyser
 * Author: Poulomi Mukherjee
 * Date: 29.05.2026
 * Description: Analyses defect severity distribution and provides release recommendation
 */
public class DefectSeverity {
	static final int blockThreshold  = 30;
	static final int reviewThreshold = 15;

	public static void main(String[] args) {
		System.out.println("=== Defect Severity Report ===");
//Severities data
		//String[] severities = {"Critical", "Major", "Critical", "Minor", "Major", "Critical", "Trivial", "Minor", "Major"};
		String[] severities = {"Major", "Major", "Major", "Critical", "Minor"};
        severityCount(severities);
        mostFrequentseverity(severities);
        float criticalCountPercent = criticalPercentageCalculation(severities);
        releaseRecommendation(criticalCountPercent);
	}
	
public static void severityCount(String[] severities) {
//Boolean array for storage of repetitive occurred data	
	boolean[] visit = new boolean[severities.length];
//Outer for loop -> All elements traversal	
	for (int i = 0; i < severities.length; i++) {
		if (visit[i]) continue; 
//Declaration of count variable with initializing 1 to it		
	int count=1;	
//Inner for loop -> Traversal to adjacent element and comparison 	
	for (int j = i+1; j < severities.length; j++) {
//If condition for duplicate check		
	if (severities[i].equals(severities[j]) ) {
		 count ++;
		 visit[j] = true; 
	}
	}		
	//Count result output
			System.out.println("Count of " + severities[i] + " : " + count );	
	}
}
	
	public static int mostFrequentseverity(String[] severities) {
		int maxCount = 0; String mostFrequentSeverity = severities[0];
		//Boolean array for storage of repetitive occurred data	
			boolean[] visit = new boolean[severities.length];
		//Outer for loop -> All elements traversal	
			for (int i = 0; i < severities.length; i++) {
				if (visit[i]) continue; 
		//Declaration of count variable with initializing 1 to it		
			int count=1;	
		//Inner for loop -> Traversal to adjacent element and comparison 	
			for (int j = i+1; j < severities.length; j++) {
		//If condition for duplicate check		
			if (severities[i].equals(severities[j]) ) {
				 count ++;
				 visit[j] = true; 
			}
			}
			if (count > maxCount) {
				maxCount = count;
				mostFrequentSeverity = severities[i];
			}
			
	}
			//Most frequent severity		
			System.out.println("Most frequent severity : " + mostFrequentSeverity + " . Count = " + maxCount);			
			return maxCount;
	}
	
public static float criticalPercentageCalculation(String[] severities) {
	int criticalCount = 0; String find = "Critical";
for (int i = 0; i < severities.length; i++) {
	
    if (severities[i].equalsIgnoreCase(find)) {
		
		criticalCount ++;
	}	
	
}		
	float criticalCountPercent = (float) (criticalCount) / severities.length * 100;
	System.out.println("Critical percentage = " + criticalCountPercent);
	return criticalCountPercent;
}	

public static void releaseRecommendation(float criticalCountPercent) {
	
	if (criticalCountPercent >= blockThreshold) {
		System.out.println("RELEASE BLOCKED");
	} else if (criticalCountPercent >= reviewThreshold) {
		System.out.println("REVIEW NEEDED");
	} else {
		System.out.println("RELEASE APPROVED");
	}
}
}

