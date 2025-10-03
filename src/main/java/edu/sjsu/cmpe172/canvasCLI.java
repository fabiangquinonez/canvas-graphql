package edu.sjsu.cmpe172;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.graphql.client.HttpGraphQlClient;
import picocli.CommandLine.Command;
import picocli.CommandLine.Option;
import picocli.CommandLine.Parameters;
import java.io.*;
import java.nio.file.Files;

@SpringBootApplication
@Command(name = "canvas-cli", mixinStandardHelpOptions = true)
public class canvasCLI implements Runnable{

    @Option(names = "--token", required = true, description = "file path")
    private File tokenFile;

    public static void main(String[] args){
        SpringApplication.run(canvasCLI.class, args);
    }

    @Override
    public void run(){
        String token = "";
        try{
            token = Files.readString(tokenFile.toPath()).trim();
        }catch(IOException err){
            System.err.println("Error in reading token file: " + err.getMessage());
            System.exit(1);
        }
        HttpGraphQlClient client = HttpGraphQlClient.builder()
        .url("https://sjsu.instructure.com/api/graphql")
        .header("Authorization", "Bearer " + token)
        .build();

        System.out.println("Cient built.");
    }

}
