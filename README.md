Como rodar o projeto: `find . -name "*.class" -delete && javac *.java Program.java && java Program`

Comando encadeamento usa `&&`, ou seja, cada comando só executa se o anterior der certo. Por partes:

- `find . -name "*.class" -delete`  
  Procura, a partir do diretório atual (`.`), todos os arquivos com extensão `.class` (arquivos compilados do Java) e os remove. Isso garante que não haja arquivos antigos interferindo na nova compilação.

- `javac *.java Program.java`  
  Compila todos os arquivos `.java` do diretório atual (incluindo o `Program.java`, mesmo ele já estando no `*.java`). O compilador (`javac`) gera os arquivos `.class` correspondentes.

- `java Program`  
  Executa a classe `Program` já compilada. Aqui você não usa a extensão `.java`, pois o comando `java` roda o bytecode gerado (`Program.class`).

Resumindo: limpa arquivos compilados antigos → compila o código → executa a classe principal.
