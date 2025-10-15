public class MainTask8 {
    public static void main(String[] args) {
        var totalHours = 640;
        var EmployeeWorks = 8;
        var totalEmployees = totalHours / EmployeeWorks;

        System.out.println("Всего работников в компании — " + totalEmployees + " человек");


        var additionalEmployees = 94;
        var newTotalEmployees = totalEmployees + additionalEmployees;
        var newTotalHours = newTotalEmployees * EmployeeWorks;

        System.out.println("Если в компании работает " + newTotalEmployees + " человек, то всего " + newTotalHours + " часов работы может быть поделено между сотрудниками");
    }

}
