package tcs.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tcs.models.SoftwareDeveloper;

public interface SoftwareDeveloperRepo extends JpaRepository<SoftwareDeveloper, Integer> {


}
