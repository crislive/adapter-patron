package Adapter;

public class Main {

    public static void main(String[] args) {

        //creamos los servicios de pago con sus interfaces
        CreditCard creditCard = new CreditCard("1234-5678-9012-3456","juan", "12/25", "123");
        Paypal paypal = new Paypal("ejemplo@gmail.com", "password123");
        Crypto crypto = new Crypto("1A2b3C4d5E6f7G8h9I0j", "Bitcoin");

        //creamos los adaptadores que unifican las interfaces
        ProcessPage creditCardAdapter = new CreditCardAdapter(creditCard);
        ProcessPage paypalAdapter = new PaypalAdapter(paypal);
        ProcessPage cryptoAdapter = new CryptoAdapter(crypto);

        creditCardAdapter.process(100.0, "Tienda A");
        paypalAdapter.process(200.0, "Tienda B");
        cryptoAdapter.process(300.0, "Tienda C");

        


        

}
