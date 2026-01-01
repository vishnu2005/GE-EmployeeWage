public class EmployeeWageComputation {

    // Constants
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    public static final int WAGE_PER_HOUR = 20;
    public static final int PART_TIME_HOURS = 4;
    public static final int FULL_TIME_HOURS = 8;

    public static final int MAX_WORKING_DAYS = 20;
    public static final int MAX_WORKING_HOURS = 100;

    public static void main(String[] args) {
        System.out.println("Welcome to Employee Wage Computation Program");

        int totalEmpHours = 0;
        int totalWorkingDays = 0;

        // UC-6: Calculate wages till condition reached
        while (totalEmpHours < MAX_WORKING_HOURS &&
                totalWorkingDays < MAX_WORKING_DAYS) {

            totalWorkingDays++;

            // UC-1: Check attendance
            int empCheck = (int) (Math.random() * 3);
            int empHours = 0;

            // UC-4: Switch case
            switch (empCheck) {
                case IS_FULL_TIME:
                    empHours = FULL_TIME_HOURS;
                    break;

                case IS_PART_TIME:
                    empHours = PART_TIME_HOURS;
                    break;

                default:
                    empHours = 0;
            }

            totalEmpHours += empHours;

            // UC-2 & UC-3: Daily wage
            int dailyWage = empHours * WAGE_PER_HOUR;
            System.out.println(
                    "Day " + totalWorkingDays +
                            " | Hours Worked: " + empHours +
                            " | Daily Wage: " + dailyWage
            );
        }

        // UC-5: Monthly wage
        int totalSalary = totalEmpHours * WAGE_PER_HOUR;

        System.out.println("\nTotal Working Days: " + totalWorkingDays);
        System.out.println("Total Working Hours: " + totalEmpHours);
        System.out.println("Total Monthly Wage: " + totalSalary);
    }
}
