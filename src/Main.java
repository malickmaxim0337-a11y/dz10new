//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Задача 1
    System.out.println("\n\tЗадача 1\n");
    String firstName = "Ivan";
    String middleName = "Ivanovich";
    String lastName = "Ivanov";
    String fullName = lastName + " " + firstName + " " + middleName;
    System.out.println("Ф. И. О. сотрудника — " + fullName);

    // Задача 2
    System.out.println("\n\tЗадача 2\n");
    String fullNameUpper = fullName.toUpperCase();
    System.out.println("Данные Ф. И. О. сотрудника для заполнения отчета — " + fullNameUpper);

    // Задача 3
    System.out.println("\n\tЗадача 3\n");
    String fullNameRussian = "Иванов Семён Семёнович";
    String correctedName = fullNameRussian.replace('ё', 'е');
    System.out.println("Данные Ф. И. О. сотрудника — " + correctedName);
}
