import java.math.BigDecimal;
import java.math.RoundingMode;

public class ServiceAccount {

  private User user;

  public ServiceAccount() {}

  public ServiceAccount(User user) {
    this.user = user;
  }

  // Valor para deposito;
  public BigDecimal UserDeposity(BigDecimal balance, String caixa) {
    balance = balance.add(new BigDecimal(caixa));
    return balance;
  }

  // Cheque especial calculado apartir do valor depositado, estando acima de R$500, realizado 50% do valor como cheque especial e estando abaixo de 500 aplica o valor de $R50
  public BigDecimal UserSpecialCheck(BigDecimal caixa) {
    BigDecimal specialCheck = new BigDecimal("0");

    // Com o valor do depósito menor que 500 o valor do cheque especial sera de R$50.00
    BigDecimal valormenor500 = new BigDecimal("500");

    // Com o valor do deposito maior que 500 o cheque especial sera 50% do valor do deposito.
    BigDecimal valormaior500 = new BigDecimal("0.5");

    if (caixa.compareTo(valormenor500) >= 0) {
      specialCheck = caixa.multiply(valormaior500);
      System.out.println("Cheque especial aplicado: R$" + specialCheck);
      return specialCheck;
    } else {
      specialCheck = specialCheck.add(new BigDecimal("50"));
      System.out.println("Cheque especial aplicado: R$" + specialCheck);
      return specialCheck;
    }
  }

  // Operação para realizar saque do usuario.
  public void UserWithDraw(BigDecimal valueDraw) throws Exception {
    try {
      var valorBalance = user.getBalance();
      var valorSpecialCheck = user.getSpecialCheck();

      // Taxa de 20% sobre o valor sacado se utilizado o cheque especial.
      BigDecimal overflowBalance20 = new BigDecimal("0.2");

      if (valueDraw.compareTo(valorBalance) <= 0) {
        BigDecimal newBalance = valorBalance.subtract(valueDraw);
        System.out.println("Valor menor ou igual ao saldo.");
        user.setBalance(newBalance);
        System.out.println("VALOR SACADO: R$" + valueDraw);
      } else {
        // Aplica taxa de 20% sobre o valor sacado excedente
        BigDecimal excedente = valueDraw.subtract(valorBalance);
        BigDecimal taxa = excedente.multiply(overflowBalance20);
        BigDecimal totalSaque = valueDraw.add(taxa);

        // Verifica se o cheque especial cobre o excedente + taxa
        if (
          totalSaque.subtract(valorBalance).compareTo(valorSpecialCheck) <= 0
        ) {
          user.setBalance(BigDecimal.ZERO);
          user.setSpecialCheck(
            valorSpecialCheck.subtract(totalSaque.subtract(valorBalance))
          );
          System.out.println(
            "Você ultrapassou seu saldo, utilizando o cheque especial e aplicando 20% sobre o valor utilizado: " +
            user.getSpecialCheck()
          );
          System.out.println(
            "VALOR SACADO (com taxa de 20% sobre excedente): R$" +
            totalSaque.setScale(2, RoundingMode.HALF_UP)
          );
        } else {
          System.out.println("Saldo insuficiente, incluindo cheque especial.");
        }
      }
    } catch (Exception error) {
      System.out.println("Erro... " + error);
    }
  }
}
