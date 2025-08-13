package tcs.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tcs.models.SoftwareDeveloper;
import tcs.repository.SoftwareDeveloperRepo;

import java.util.List;

@Service
public class SoftwareDeveloperService {

    private SoftwareDeveloperRepo  softwareDeveloperRepo;
    @Autowired
    public SoftwareDeveloperService(SoftwareDeveloperRepo softwareDeveloperRepo){
        this.softwareDeveloperRepo = softwareDeveloperRepo;
    }


    public List<SoftwareDeveloper> getAll(){

        return softwareDeveloperRepo.findAll();

    }

    public void insertIntoSoftwareDeveloper(SoftwareDeveloper softwareDeveloper){
        softwareDeveloperRepo.save(softwareDeveloper);
        return;
    }




}
