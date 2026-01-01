public  static void main(String[] args)
{
    // main method only calls the class method

    System.out.println("Welcome to Employee Wage Computation Program");

    int totalWage = EmployeeWage.computeEmployeeWage();
    System.out.println("Total Employee Monthly Wage: " + totalWage);

}
