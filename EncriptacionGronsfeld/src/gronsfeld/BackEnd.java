package gronsfeld;

import static gronsfeld.FrontEnd.Errores;

public class BackEnd {
    private String mensajeOriginal;
    private String clave;
    private String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    
    public BackEnd(String mensajeOriginal, String clave){
        this.mensajeOriginal = verificarMensajeOriginal(mensajeOriginal);
        this.clave = verificarClave(clave);
    }
    
    // region Validaciones
    private String verificarMensajeOriginal(String msg){
        String msgTemporal = msg.trim();
        if(msgTemporal.equals("")){
            Errores.add("La frase de entrada está vacía.");
            return null;
        }
        else return msg;
    }
    
    private String verificarClave(String clave){
        String claveTemporal = clave.trim();
        if(claveTemporal.equals("")){
            Errores.add("La clave de entrada está vacía.");
            return null;
        }
        for(int i=0; i<claveTemporal.length(); i++){
            if(!Character.isDigit(claveTemporal.charAt(i))){
                Errores.add("La clave solo debe contener números.");
                return null;
            }
        }
        return claveTemporal;
    }

    // region Proceso
    public String getEncode(boolean inverse){ // Cifrar: inverse=false; Descifrar: inverse=true
        if(this.clave==null || this.mensajeOriginal==null || this.alfabeto==null) return null;
        String resultado = "";
        int contadorLetras = 0;
        for(int i=0; i<mensajeOriginal.length(); i++){
            char caracterActual = mensajeOriginal.charAt(i);
            if(alfabeto.indexOf(Character.toUpperCase(caracterActual))!=-1){
                int digitoClave = Character.getNumericValue(clave.charAt(contadorLetras % clave.length()));
                int indiceNuevoCaracter;
                if(Character.isUpperCase(caracterActual)){
                    if(inverse){
                        indiceNuevoCaracter = alfabeto.indexOf(caracterActual)-digitoClave;
                        if(indiceNuevoCaracter<0) indiceNuevoCaracter += alfabeto.length();
                    }
                    else indiceNuevoCaracter = (alfabeto.indexOf(caracterActual)+digitoClave)%alfabeto.length();
                    resultado += alfabeto.charAt(indiceNuevoCaracter);
                }
                else{
                    if(inverse){
                        indiceNuevoCaracter = alfabeto.toLowerCase().indexOf(caracterActual)-digitoClave;
                        if(indiceNuevoCaracter<0) indiceNuevoCaracter += alfabeto.length();
                    }
                    else{
                        indiceNuevoCaracter = (alfabeto.toLowerCase().indexOf(caracterActual)+digitoClave)%alfabeto.length();
                    }
                    resultado += Character.toLowerCase(alfabeto.charAt(indiceNuevoCaracter));
                }
                contadorLetras++;
            }
            else{
                resultado += caracterActual;
            }
        }
        return resultado;
    }
}
