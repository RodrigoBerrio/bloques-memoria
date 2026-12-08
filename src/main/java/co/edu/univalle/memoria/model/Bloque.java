package co.edu.univalle.memoria.model;

import java.io.Serializable;



    //El bloque (o ficha) pertenece a Partida , en cada juego debemos guardar, osea le concepto de persistencia

    public class Bloque implements Serializable{

       //Atributos de la clase
        private final String simbolo;
        private boolean emparejado;

        //Constructor de la clase Bloque
        public Bloque (String simbolo){
        this.simbolo = simbolo;
        this.emparejado =  false;
    }
    //Vamos con los getters


        public String getSimbolo() {
            return simbolo;
        }

        public boolean isEmparejado() {
            return emparejado;
        }

        //Método para cambiar el estado de emparejado
        public void marcarEmparejado(){
            this.emparejado = true;
        }

        //método de la coincidencia con otro bloque
        public boolean coincideCon(Bloque otro){
            return this.simbolo.equals(otro.simbolo);
        }
    }


