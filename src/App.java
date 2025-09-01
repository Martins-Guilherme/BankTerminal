import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class App {

  static User person = new User();
  static ServiceAccount updatePerson = new ServiceAccount();

  static Scanner read = new Scanner(System.in);

  public static void main(String[] args) throws Exception {
    read.useDelimiter("\\n");
    var option = 0;
    do {
      separator();
      System.out.println("-------------------");
      System.out.println(" Terminal bancario");
      System.out.println("-------------------");

      System.out.println("1 - Criar conta");
      System.out.println("2 - Consultar saldo");
      System.out.println("3 - Consultar cheque especial");
      System.out.println("4 - Depositar");
      System.out.println("5 - Sacar");
      System.out.println("0 - Sair");

      option = read.nextInt();
      switch (option) {
        case 1 -> setAccount();
        case 2 -> showAccount();
        case 3 -> verifySpecialCheck();
        case 4 -> deposityAccount();
        case 5 -> withdrawAction();
        case 0 -> System.exit(0);
        default -> System.out.println("\nValor invalido.");
      }
    } while (true);
  }

  private static void separator() {
    System.out.println("\n");
  }

  private static void setAccount() {
    separator();
    if (person.getName() == null) {
      System.out.println("Informe seu nome: ");
      var name = read.next();
      person.setName(name);

      System.out.println("Informe sua idade: ");
      var age = read.nextInt();
      person.setAge(age);

      System.out.println("Informe o valor para o deposito:");
      var valor = read.next();
      BigDecimal deposity = new BigDecimal(valor);
      person.setBalance(deposity);

      person.setSpecialCheck(updatePerson.UserSpecialCheck(deposity));

      var valueCash = person.getBalance();
      var valueCheck = person.getSpecialCheck();
      BigDecimal newBalance = valueCash.add(valueCheck);

      person.setNewBalance(newBalance);
      updatePerson = new ServiceAccount(person);
    } else {
      System.out.println("Usuario já cadastrado: " + person.getName());
    }
  }

  private static void showAccount() {
    separator();
    System.out.println(
      "Olá " + person.getName() + ", muito bom ter você como cliente."
    );
    System.out.println(
      "Patrimonio aos " +
      person.getAge() +
      " anos: " +
      "R$" +
      person.getBalance().setScale(2, RoundingMode.HALF_UP)
    );
  }

  private static void deposityAccount() {
    separator();
    System.out.println("Informe o valor a ser depositado: R$");
    var deposity = read.next();
    person.setBalance(
      updatePerson.UserDeposity(
        new BigDecimal(deposity),
        person.getBalance().toString()
      )
    );
  }

  private static void withdrawAction() throws Exception {
    separator();
    System.out.println("Informe o valor a ser sacado: R$");
    var draw = read.next();
    BigDecimal withDraw = new BigDecimal(draw);
    updatePerson.UserWithDraw(withDraw);
  }

  private static void verifySpecialCheck() {
    separator();
    System.out.println("Saldo cheque especial: R$" + person.getSpecialCheck());
  }
}
