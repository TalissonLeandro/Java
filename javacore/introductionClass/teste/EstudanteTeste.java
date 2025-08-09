package javacore.introductionClass.teste;

import javacore.introductionClass.domain.Estudante;

public class EstudanteTeste {

    public static void main(String[] args) {
        Estudante estudante = new Estudante();
        estudante.nome = "Talisson";
        estudante.idade = 19;
        estudante.sexo = 'M';

        System.out.println("Nome do estudante: " + estudante.nome);
        System.out.println("Idade do estudante: " + estudante.idade);
        System.out.println("Sexo do estudante: " + estudante.sexo);

    }
}






