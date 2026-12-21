
package collections;

import java.util.Objects;

public class Aluno {

    private int rm;
    private String nome;

    public Aluno(int rm, String nome) {
        this.rm = rm;
        this.nome = nome;
    }

    public int getRm() {
        return rm;
    }

    public String getNome() {
        return nome;
    }

    @Override
    public String toString() {
        return rm + " | " + nome;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof Aluno)) {
            return false;
        }

        Aluno aluno = (Aluno) objeto;
        return rm == aluno.rm;
    }

    @Override
    public int hashCode() {
        return Objects.hash(rm);
    }
}
