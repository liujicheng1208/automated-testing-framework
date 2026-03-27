FROM openjdk:11

WORKDIR /app

COPY pom.xml .
COPY src/ src/

RUN apt-get update && apt-get install -y wget unzip curl
RUN wget -q https://dl.google.com/linux/direct/google-chrome-stable_current_amd64.deb
RUN dpkg -i google-chrome-stable_current_amd64.deb || apt-get -fy install
RUN wget -q https://chromedriver.storage.googleapis.com/114.0.5735.90/chromedriver_linux64.zip
RUN unzip chromedriver_linux64.zip
RUN mv chromedriver /usr/local/bin/
RUN chmod +x /usr/local/bin/chromedriver

RUN mvn dependency:go-offline

CMD ["mvn", "test"]
