# CostaFlow 💸

Aplicativo de controle financeiro pessoal feito em **Java**, para rodar no terminal. Ele ajuda a saber quanto ainda posso gastar, para onde vai meu dinheiro e quanto já juntei de reserva.

Projeto de férias desenvolvido por Maria Gabriela Santos da Costa, **inteiramente pelo celular**.

## Funcionalidades

- Cadastro da renda do mês, com validação
- Cadastro de gastos (valor, categoria e data)
- Listagem dos gastos em formato de tabela
- Total gasto e saldo restante
- Total por categoria
- Limite por categoria, com aviso ao ultrapassar
- Aviso quando os gastos passam da renda
- Remoção e edição de gastos
- Meta de reserva, com quanto falta e porcentagem de progresso
- Tratamento de erros de entrada: o programa não quebra se digitar letra no lugar de número

## Como executar

1. Tenha o Java instalado.
2. Baixe o arquivo `Main.java`.
3. No terminal, rode `javac Main.java` e depois `java Main`.

Também roda em compiladores online, como o Programiz.

## Tecnologias e conceitos usados

Java, `Scanner`, `ArrayList`, classes, laços (`for`, `while`, `do while`), `switch`, `try/catch`.

## Limitações

Os dados ficam **só na memória**: ao fechar o programa, tudo é apagado.

## O que aprendi

No começo, eu achava que não ia conseguir fazer um programa em Java, e ficava nervosa toda vez que aparecia um erro. Com o projeto, entendi que errar faz parte do processo e que aprender com os erros me torna uma programadora melhor.

Entre as descobertas, as que mais marcaram foram:
- **`ArrayList`**, que guarda os gastos e cresce sozinho;
- como o Java **diferencia maiúsculas de minúsculas**, e como isso pode causar erros;
- **classes**, para organizar os dados do gasto e do limite;
- **`try/catch`**, que impede o programa de quebrar quando a pessoa digita letra no lugar de número. Foi o que eu mais gostei de usar.

Fiz tudo pelo celular, sem notebook. Apesar das limitações, fiz o que estava ao meu alcance, e isso me ensinou a persistir.

## Próximos passos

- Deixar o projeto mais bonito: já tenho o design das telas pronto no Figma.
- Organizar o layout para rodar de forma mais agradável no terminal.
- Salvar e carregar os dados em arquivo.
- Futuramente, com um notebook, melhorar a organização do código e, quem sabe, transformar o CostaFlow em um aplicativo próprio.
