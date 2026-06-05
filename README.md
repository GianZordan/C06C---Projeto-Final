Projeto final POO - Catraca Virtual

Nomes: Gian Zordan (GEC) e Laura Patrício (GEP)

🆘 Algumas ajudas solicitadas para IA: Modelo utilizado: GPT-5.3

Para indicar o horário que o funcionário entrou, não encontrei uma forma de indicar um horário plausível, sem número aleatórios, então, solicitando ao chat, ele me indicou o uso do LocalDateTime.now, onde consigo usar o horário atual para registrar o ponto.

<img width="456" height="82" alt="image" src="https://github.com/user-attachments/assets/e8961a60-d7e2-4eb5-b72e-43f9e9885274" />



E para a separação dos pacotes estava ocorrendo alguns problemas, pois como estamos usando o protected, tirar do mesmo pacote pode causar conflitos para algumas classes, para isso, chat me indicou a seguinte opção:

import CatracaVirtual.model.Funcionario;

Onde mesmo em outro pacote consigo utilizar as variáveis com protected da classe Funcionario.

