FROM openjdk:21-slim

COPY target/contact-0.0.1-SNAPSHOT.jar contact.jar
EXPOSE 8080
CMD ["mkdir","msgs"]
ENTRYPOINT [ "java","-jar","contact.jar" ]