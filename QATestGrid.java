/**
 * QA Test Execution Grid Analyser
 * Author: Poulomi Mukherjee
 * Date: 17.06.2026
 * Description: 
 * Analyses test execution results across multiple 
 * environments and provides release recommendation 
 * based on environment-wise failure threshold.
 * Business Context:
 * A QA team executes the same set of test cases 
 * across three environments (Dev, QA, Staging).
 * This program generates an execution report,
 * identifies failure patterns per environment and 
 * per test case, and recommends whether the build 
 * is ready for release.
 * Data:
 * 1 = Pass, 0 = Fail
 * 
 * Tasks:
 * 1. Print tabular test execution report
 * 2. Count failures per environment  
 * 3. Count failures per test case
 * 4. Provide release recommendation
 *    (if any environment has more than 2 failures
 *     → RELEASE BLOCKED, else → RELEASE APPROVED)
 */
package qaportfolio;

public class QATestGrid {
	public static final String TEST_STATUS = "Pass";
	public static final String FAILURE_STATUS = "Fail";

	public static void main(String[] args) {
//Required Data		
		String[] environments = {"Dev", "QA", "Staging"};
		String[] testCases = {"Login", "Register", 
                "Payment", "Logout", "Search"};
		int[][] results = {
			    {1, 1, 0},  // Login
			    {1, 0, 0},  // Register
			    {1, 1, 1},  // Payment
			    {0, 1, 1},  // Logout
			    {1, 1, 0}   // Search
			};
	   System.out.println("======= TEST EXECUTION REPORT =======");	
	   System.out.println();
       testExecutionResultAnalysis(environments, testCases, results);
	}
	
public static void testExecutionResultAnalysis(String[] environments, String[] testCases, int[][] results) {
		int envCount = 0;
		// Top border
	    System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------------------+");
	    // Heading row
	    System.out.printf("| %-20s |", "Test Case");	
		for (int i = 0; i < environments.length; i++) {
			System.out.printf(" %-20s |", environments[i]);
		}
		System.out.printf(" %-32s |%n","Count of failures per test case");
		// Heading separator
	    System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------------------+");
	 //Table Data
	    for (int j = 0; j < testCases.length; j++) {
			int failurePerTestCaseCount =0; 
			System.out.printf("| %-20s |", testCases[j]);
			for (int k = 0; k < results[j].length; k++) {
				if (results[j][k] == 0) {
					System.out.printf(" %-20s |", FAILURE_STATUS);
					failurePerTestCaseCount++;
				} else if (results[j][k] == 1) {
					System.out.printf(" %-20s |", TEST_STATUS);
				}	
				
			}
			System.out.printf(" %-32s |%n", failurePerTestCaseCount);
			}
	 // Bottom border before Environment TestCases Failure Count
	    System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------------------+");
	 // Environment TestCases Failure Count row   
		System.out.printf("| %-20s |", "EnV Failure Count");	
		for (int i = 0; i < results[0].length; i++) {
			int failuresPerEnvironmentCount = 0;
			for (int j = 0; j < results.length; j++) {
				if (results[j][i] == 0) {
					failuresPerEnvironmentCount++;
				}
			}
			if (failuresPerEnvironmentCount > 2) {
				envCount = failuresPerEnvironmentCount;
			}
			System.out.printf(" %-20s |", failuresPerEnvironmentCount);
		}
		System.out.printf(" %-32s |%n", "");		
		//Bottom border
	    System.out.println("+----------------------+----------------------+----------------------+----------------------+----------------------------------+");
		System.out.println("Release Status ::");
		if (envCount >2) {
			System.out.println("Release is blocked");
		} else {
			System.out.println("Release is approved");
		}
		}
	}
