
import java.math.BigInteger;
import java.security.SecureRandom;

public class SimpleDiffieHellman {

    public static void main(String[] args) {
        // Общие параметры (большие простые числа)
        BigInteger prime = new BigInteger("994940966599536481"); // Простое число p
        BigInteger generator = new BigInteger("2"); // Первообразный корень g

        // Случайный генератор
        SecureRandom random = new SecureRandom();

        // Алиса: выбирает секретное число a
        BigInteger aliceSecret = new BigInteger(64, random);
        // Алиса: вычисляет A = g^a mod p
        BigInteger alicePublic = generator.modPow(aliceSecret, prime);

        // Боб: выбирает секретное число b
        BigInteger bobSecret = new BigInteger(64, random);
        // Боб: вычисляет B = g^b mod p
        BigInteger bobPublic = generator.modPow(bobSecret, prime);

        // Обмен публичными значениями...

        // Алиса вычисляет общий секрет: s = B^a mod p
        BigInteger aliceSharedSecret = bobPublic.modPow(aliceSecret, prime);

        // Боб вычисляет общий секрет: s = A^b mod p
        BigInteger bobSharedSecret = alicePublic.modPow(bobSecret, prime);

        System.out.println("Общие параметры:");
        System.out.println("Простое число (p): " + prime);
        System.out.println("Генератор (g): " + generator);
        System.out.println("\nСекретные ключи:");
        System.out.println("Секрет Алисы (a): " + aliceSecret);
        System.out.println("Секрет Боба (b): " + bobSecret);
        System.out.println("\nПубличные ключи:");
        System.out.println("Алиса отправляет (A): " + alicePublic);
        System.out.println("Боб отправляет (B): " + bobPublic);
        System.out.println("\nОбщий секрет:");
        System.out.println("Вычисленный Алисой: " + aliceSharedSecret);
        System.out.println("Вычисленный Бобом: " + bobSharedSecret);
        System.out.println("\nСекреты " +
                (aliceSharedSecret.equals(bobSharedSecret) ? "СОВПАДАЮТ!" : "не совпадают!"));
    }
}