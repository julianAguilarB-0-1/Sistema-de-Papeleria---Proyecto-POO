package Inventario;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import java.util.Random;

public class EnviarSMS {
    //Datos de la cuenta de la plataforma Twilio
    

    //Método para enviar mensaje
    public static void enviarCodigo(String telefonoDestino, String codigo) {
        Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
        //Mensaje que se enviara al numero
        String mensaje = "---PAPELERÍA ACA---\nTu código de recuperación es: " + codigo;

        Message message = Message.creator(
                new PhoneNumber("+52" + telefonoDestino),
                new PhoneNumber(TWILIO_NUMBER),
                mensaje
        ).create();

        // System.out.println("Código enviado");
    }

    //Método para generar el codigo de forma aleatoria
    public static String generarCodigo() {
        Random ra = new Random();
        int codigo = ra.nextInt(999999-100000+1)+100000;
        return String.valueOf(codigo);
    }
}
