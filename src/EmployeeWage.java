public class EmployeeWage {

    // Class variables (constants)
    public static final int IS_PART_TIME = 1;
    public static final int IS_FULL_TIME = 2;

    public static final int WAGE_PER_HOUR = 20;
    public static final int PART_TIME_HOURS = 4;
    public static final int FULL_TIME_HOURS = 8;

    public static final int MAX_WORKING_DAYS = 20;
    public static final int MAX_WORKING_HOURS = 100;

    // UC-7: Class Method to compute employee wage
    public static int computeEmployeeWage() {

        int totalEmpHours = 0;
        int totalWorkingDays = 0;

        while (totalEmpHours < MAX_WORKING_HOURS &&
                totalWorkingDays < MAX_WORKING_DAYS) {

            totalWorkingDays++;

            int empCheck = (int) (Math.random() * 3);
            int empHours = 0;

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
        }

        return totalEmpHours * WAGE_PER_HOUR;
    }


}
