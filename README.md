# EasyBasket Payment Manager (Spring Boot)

A Spring Boot sample application demonstrating:
- @Primary (UPI as default payment implementation)
- @Qualifier (NetBanking implementation selection)
- @Autowired dependency injection
- @Service annotated beans
- @Value property injection from application.properties

## Project structure

- `src/main/java/com/codespace/EasyBasket`
  - `PaymentServices.java` (interface)
  - `UpiPayment.java` (@Primary, @Service("upiPayment"))
  - `NetBankingPayment.java` (@Service("netBanking"))
  - `CardPayment.java` (@Service("cardPayment"))
  - `PaymentManager.java` (@Component - default and qualified methods)
  - `EasyBasketApplication.java` (@SpringBootApplication)
- `src/main/resources/application.properties` (configuration values)
- `pom.xml` (Maven Spring Boot setup)

## application.properties

```properties
payment.upi.provider=PhonePe
payment.netbanking.bank=SBI
payment.card.type=VISA
```

## Run

1. Ensure Maven is installed (`mvn -v`).
2. In project root:
   - `mvn clean package`
   - `mvn spring-boot:run`

or run target jar:
- `java -jar target/EasyBasket-0.0.1-SNAPSHOT.jar`

## Expected output

```
Default Payment:
Processing UPI Payment via PhonePe

Net Banking Payment:
Processing Net Banking via SBI
```

## What this demonstrates

- Primary bean injection via `@Primary`
- Specific bean selection via `@Qualifier("netBanking")`
- Property binding via `@Value`
- Service and component usage in Spring Boot
