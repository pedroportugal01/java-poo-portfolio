
package collections;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class GerenciadorDeMatriculas {

    public static void main(String[] args) {

        Set<Aluno> estrutura = new HashSet<>();

        estrutura.add(new Aluno(10, "Selmini"));
        estrutura.add(new Aluno(20, "Patricia"));
        estrutura.add(new Aluno(30, "Agessandro"));

        Set<Aluno> banco = new HashSet<>();

        banco.add(new Aluno(50, "Israel"));
        banco.add(new Aluno(20, "Patricia"));
        banco.add(new Aluno(60, "Evelyn"));

        System.out.println("=== UNIAO DAS TURMAS ===");

        Set<Aluno> uniao = new HashSet<>(estrutura);
        uniao.addAll(banco);

        uniao.forEach(System.out::println);

        System.out.println("\n=== INTERSECAO DAS TURMAS ===");

        Set<Aluno> intersecao = new HashSet<>(estrutura);
        intersecao.retainAll(banco);

        intersecao.forEach(System.out::println);

        System.out.println("\n=== SOMENTE ESTRUTURA DE DADOS ===");

        Set<Aluno> somenteEstrutura = new HashSet<>(estrutura);
        somenteEstrutura.removeAll(banco);

        List<Aluno> lista = new ArrayList<>(somenteEstrutura);

        lista.sort(Comparator.comparing(Aluno::getNome));

        lista.forEach(System.out::println);
    }
}
