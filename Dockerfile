# Imagem oficial com o JDK 17 (compilador javac + JVM)
FROM eclipse-temurin:17-jdk

WORKDIR /app

# Copia apenas o código-fonte; a compilação acontece dentro da imagem
COPY src ./src

RUN javac -d out $(find src -name "*.java")

# Aplicação de console: rode com "docker run -it" para ter entrada interativa
CMD ["java", "-cp", "out", "br.udesc.ceavi.ppr.rangoja.Main"]
