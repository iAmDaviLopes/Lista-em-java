package exercicioLista;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entities.Funcionario;

public class mainLista {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		List<Funcionario> list = new ArrayList<>();
	
		System.out.print("Quantos empregados deseja registrar? ");
		int n = sc.nextInt();
		
		for(int i = 0; i < n; i++) {
			System.out.println();
			System.out.printf("Funcionario #%d: %n", i + 1);
			System.out.print("Id: ");
			Integer id = sc.nextInt();
			while(hasId(list, id)) {
				System.out.println("Id já existente, digite novamente");
				id = sc.nextInt();
			}
			
			
			System.out.print("Name: ");
			sc.nextLine();
			String name = sc.nextLine();
			System.out.print("Salary: ");
			Double salary = sc.nextDouble();
			
			Funcionario func  = new Funcionario(id, name, salary);
			list.add(func);
		}
		
		System.out.println();
		System.out.println("Entre com o ID do funcionario que deseja aumentar o salário: ");
		int idsalary = sc.nextInt();
		
		
		//list.stream é uma forma especial de transformar a lista num stream, que aceita funções lambda
		//filter vai filtrar a lista só os elementos que atenderem o predicado x -> x.getId() == idsalary
		//x -> x.getId() == idsalary pega somente os funcionarios que tem o id == idsalary
		//findFirst pega o primeiro funcionario que corresponde esse id, se nao existir, retorna null
		Funcionario func = list.stream().filter(x -> x.getId() == idsalary).findFirst().orElse(null);
		
		//Integer pos = position(list, idsalary); //forma de fazer utilizando a função
		//para usar if com a função, usa pos == null, se usar com o list.stream, usa func
		if (func == null) {
			System.out.println("Este id não existe");
		}
		else {
			System.out.println("Adicione a porcentagem do aumento: ");
			double percent = sc.nextDouble();
			//fazer com a função:
			//list.get(pos).addSalary(percent);
			//fazer com o list.stream:
			func.addSalary(percent);
		}
		
		System.out.println();
		System.out.println("Lista de funcionarios:");
		for(Funcionario f : list) {
			System.out.println(f);
		}
		
		sc.close();
	}
	
	//função auxiliar para procurar um elemento na lista:
	//o public é opcional, pois estão na mesma classe
	public static Integer position(List<Funcionario> list, int id) {
		for(int i = 0; i < list.size(); i++) {
			if(list.get(i).getId() == id) {
				return i;	
			}
		}
		return null;
	}
	
	//função para verificar se o Id existe caso use o list.stream na função principal
	public static boolean hasId(List<Funcionario> list, int id) {
		Funcionario func = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
		return func != null;
	}
}
