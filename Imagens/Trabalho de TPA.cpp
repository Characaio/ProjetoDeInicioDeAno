#include <stdio.h>

void primeira(){
	int numero;
	printf("Digite um numero \n");
	scanf("%d",&numero);
	
	if (numero % 2 == 0){
		printf("O numero %d é par\n",numero);
	} else{
		printf("O numero %d é impar \n",numero);
	}
}

void segunda(){
	int horas;
	printf("Quantas horas você ficou estacionado? \n");
	scanf("%d", &horas);
	
	if (horas <= 3){
		printf("Você pagara R$ %d.00 \n", (horas*5));
	} else{
		printf("Você pagara R$ %d.00\n",(5*horas)+(3*(horas-3)));
	}
}

void terceira(){
	int escolha;
	printf("1-Lanche \n2-Refrigerante\n3-Churros\n");
	scanf("%d",&escolha);
	switch (escolha){
		case 1:
			printf("O valor é de R$ 5.00\n");
			break;
		case 2:
			printf("O valor é de R$ 1.00\n");
			break;
		case 3:
			printf("O valor é de R$ 20.00\n");
			break;
		default:
			printf("é idiota??? \n");
	}		

}

void quarta(){
	int idade;
	printf("Qual é sua idade\n");
	scanf("%d", &idade);
	if (idade >=16){
		printf("Você pode votar\n");
	} else{
		printf("VocÊ não pode votar\n");
	}
}

void quinta(){
	float saquedocaixa=1000.0,quantidadeDoSaque,quantidadeDoDeposito;
	int escolha;
	int ficar;
	while (0==0){
	
		printf("Oque você quer fazer? \n1-mostrar saldo\n2-Saque\n3-Deposito\n4-Sair\n");
		scanf("%d", &escolha);
		switch (escolha){
			case 1:
				printf("Você tem R$%.2f no banco\n",saquedocaixa);
				break;
			case 2:
				printf("sacar quanto? \n");
				scanf("%f", &quantidadeDoSaque);
				saquedocaixa -= quantidadeDoSaque;
				printf("Você tem R$%.2f \n", saquedocaixa);
				break;
			case 3:
				printf("Depositar quanto? \n");
				scanf("%f",&quantidadeDoDeposito);
				saquedocaixa += quantidadeDoDeposito;
				printf("Você tem R$%.2f \n", saquedocaixa);
				break;
			case 4:
				printf("Você ta saindo \n");
				return;
			default:
				printf("Escolha invalida \n");
				break;
		}
		printf("-------------------------------\n");
	}
	
}

void sexta(){
	int ultimo;
	printf("Qual é o ultimo numero da sua placa? \n");
	scanf("%d", &ultimo);
	
	if (ultimo == 1 or ultimo == 2){
		printf("Você pode rodar segunda-feira\n");
	}
	else if (ultimo == 3 or ultimo == 4){
		printf("Você pode rodar terça-feira\n");
	} else if (ultimo == 5 or ultimo == 6){
		printf("Você pode rodar quarta-feira\n");
	} else if (ultimo == 7 or ultimo == 8){
		printf("Você pode rodar quinta-feira\n");
	} else if (ultimo == 9 or ultimo == 0){
		printf("Você pode rodar sexta-feira\n");
	}
}

void setima(){
	float valor;
	printf("Qual é o valor do produto?\n");
	scanf("%f", &valor);
	float resultado = valor * 0.90;
	if (valor > 100){
		printf("Você recebeu 10 porcento de desconto e pagara %f \n", resultado );
	} else{
		printf("Você pagara %f\n", valor);
	}
}

void oitava(){
	int nota;
	printf("Qual é sua nota? \n");
	scanf("%d", &nota);
	if (nota < 5){
		printf("Reprovado\n");
	} else {
		printf("Aprovado\n");
	}
}

//frio = menor que 20
//agradavel entre 20 e 30
//quente depois de 30

void nona(){
	int temperatura;
	
	printf("Qual é a temperatura? \n");
	scanf("%d", &temperatura);
	
	if (temperatura <= 20){
		printf("Esta frio \n");
	} else if (temperatura <= 30){
		printf("Esta agradavel\n");
	} else{
		printf("Esta quente \n");
	}
}

void decima(){
	float numero1,numero2;
	int operacao;
	printf("escolha um numero \n");
	scanf("%f", &numero1);
	
	printf("escolha outro numero \n");
	scanf("%f", &numero2);
	
	printf("Escolha uma operação \n1-Somar\n2-Subtração\n3-Multiplicar\n4-Dividir\n");
	scanf("%d", &operacao);
	
	switch (operacao){
		case 1:
			printf("O resultado é %.2f", numero1+numero2);
			break;
		case 2:
			printf("O resultado é %.2f", numero1-numero2);
			break;
		case 3:
			printf("O resultado é %.2f", numero1*numero2);
			break;
		case 4:
			printf("O resultado é %.2f", numero1/numero2);
			break;
		default:
			printf("Erro");
			break;
		}
}


int main(){
	primeira();
	printf("-------------------------------\n");
	segunda();
	printf("-------------------------------\n");
	terceira();
	printf("-------------------------------\n");
	quarta();
	printf("-------------------------------\n");
	quinta();
	printf("-------------------------------\n");
	sexta();
	printf("-------------------------------\n");
	setima();
	printf("-------------------------------\n");
	oitava();
	printf("-------------------------------\n");
	nona();
	printf("-------------------------------\n");
	decima();
}
