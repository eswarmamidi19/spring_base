package tcs.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tcs.models.SoftwareDeveloper;
import tcs.services.SoftwareDeveloperService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devs")
public class SoftwareDeveloperController {


    private SoftwareDeveloperService
            softwareDeveloperService;

@Autowired
    public SoftwareDeveloperController(SoftwareDeveloperService softwareDeveloperService){
        this.softwareDeveloperService=softwareDeveloperService;
    }

    //String url = "postgresql://neondb_owner:npg_rTEiLzfF2o9W@ep-dawn-sunset-a1w01uhs-pooler.ap-southeast-1.aws.neon.tech/neondb?sslmode=require&channel_binding=require";
    @GetMapping
    public List<SoftwareDeveloper> getDevs(){
        List<SoftwareDeveloper> result = List.of(new SoftwareDeveloper(1 , "eswar" , List.of("java" , "tailwind")) , new SoftwareDeveloper(2 , "narasimham"  , List.of("react" , "spring-boot")));
        return result;
    }

    @GetMapping("/{id}")
    public SoftwareDeveloper getDevsById(@PathVariable int id){
        //List<SoftwareDeveloper> result = List.of(new SoftwareDeveloper(1 , "eswar" , List.of("java" , "tailwind")) , new SoftwareDeveloper(2 , "narasimham"  , List.of("react" , "spring-boot")));
        return new SoftwareDeveloper(1 , "eswar" , List.of("java" , "tailwind"));
    }

    @PostMapping
    public void createUser(SoftwareDeveloper softwareDeveloper){
          softwareDeveloperService.insertIntoSoftwareDeveloper(softwareDeveloper);
    }

}
