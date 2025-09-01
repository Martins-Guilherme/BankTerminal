import java.math.BigDecimal;

public class User {

  private String name;
  private int age;

  private BigDecimal balance;
  private BigDecimal newBalance;
  private BigDecimal specialCheck;

  User() {}

  public BigDecimal getNewBalance() {
    return newBalance;
  }

  public void setNewBalance(BigDecimal newBalance) {
    this.newBalance = newBalance;
  }

  public BigDecimal getSpecialCheck() {
    return specialCheck;
  }

  public void setSpecialCheck(BigDecimal specialCheck) {
    this.specialCheck = specialCheck;
  }

  public User(String name) {
    this.name = name;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public int getAge() {
    return age;
  }

  public void setAge(int age) {
    this.age = age;
  }

  public BigDecimal getBalance() {
    return balance;
  }

  public void setBalance(BigDecimal balance) {
    this.balance = balance;
  }
}
