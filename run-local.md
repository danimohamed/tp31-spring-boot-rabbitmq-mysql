# Demarrage de l'infrastructure du TP 31 (RabbitMQ management + MySQL)
docker start tp31-rabbit
docker start tp31-mysql

# Verification
docker ps --filter name=tp31
# Interface RabbitMQ : http://localhost:15672 (guest / guest)
# MySQL              : localhost:3306 -> testdb (utilisateur tp31 / tp31pass)

# Lancement des 4 applications (jars deja construits avec mvn package)
#   Producer JSON  : java -jar producer-json/target/producer-json.jar        (port 8123)
#   Consumer JSON  : java -jar consumer-json/target/consumer-json.jar        (port 8223)
#   Producer MySQL : java -jar messaging-producer/target/messaging-producer.jar (port 8181)
#   Consumer MySQL : java -jar messaging-consumer/target/messaging-consumer.jar (port 8080)

# Attention : la variable d'environnement SPRING_DATASOURCE_PASSWORD de cette machine
# a priorite sur application.yml. Il faut donc l'ecraser explicitement :
java -jar messaging-consumer/target/messaging-consumer.jar \
  --spring.datasource.password=tp31pass \
  --spring.datasource.url="jdbc:mysql://127.0.0.1:3306/testdb?useSSL=false&allowPublicKeyRetrieval=true"
