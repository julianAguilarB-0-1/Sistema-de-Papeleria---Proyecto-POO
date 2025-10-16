package Inventario;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import java.util.Random;

public class EnviarSMS {

    //Método para generar el codigo de forma aleatoria
    public static String generarCodigo() {
        Random ra = new Random();
        int codigo = ra.nextInt(999999-100000+1)+100000;
        return String.valueOf(codigo);
    }
}
