# Etape 1 : compilation des sources Java avec javac
FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY src ./src
RUN mkdir classes && javac -encoding UTF-8 -d classes src/*.java

# Etape 2 : image d'execution (JRE seul)
FROM eclipse-temurin:21-jre
WORKDIR /app
RUN useradd --system --uid 10001 app
COPY --from=build /src/classes ./classes
USER app
# Lancement de la simulation en mode automatique (sans saisie)
ENTRYPOINT ["java", "-cp", "classes", "Main", "--auto"]
