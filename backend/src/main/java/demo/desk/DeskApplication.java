package demo.desk;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.time.LocalDate;
@SpringBootApplication
public class DeskApplication {
 public static void main(String[] args) { SpringApplication.run(DeskApplication.class,args); }
 @Bean CommandLineRunner seed(DeskRepository repo) {
  return args -> { if (repo.all().isEmpty()) {
  repo.insert("1",new DeskRecord.Input("Annex packaging estimate","Energy reviewer west","Packaging line","Logged","AIR-17",LocalDate.now().plusDays(2),"The sample packaging estimate was eight litres per minute.",8,5));
  repo.insert("2",new DeskRecord.Input("South assembly recheck","Energy reviewer desk","Assembly line","Rechecking","AIR-18",LocalDate.now().plusDays(6),"The assembly sample was above the internal limit.",9,7));
  repo.insert("3",new DeskRecord.Input("Service bay baseline","Energy reviewer north","Service bay","Reviewed","AIR-19",LocalDate.now().plusDays(10),"The service bay baseline was three litres per minute.",3,5));
  repo.insert("4",new DeskRecord.Input("East packaging shift","Energy reviewer west","Packaging line","Logged","AIR-21",LocalDate.now().plusDays(14),"The evening line estimate was seven litres per minute.",7,5));
  repo.insert("5",new DeskRecord.Input("Civic workshop test line","Energy reviewer desk","Assembly line","Rechecking","AIR-22",LocalDate.now().plusDays(18),"The workshop test has ten litres per minute to review.",10,7));
  repo.insert("6",new DeskRecord.Input("College service bay review","Energy reviewer north","Service bay","Reviewed","AIR-23",LocalDate.now().plusDays(22),"The retest was within the internal limit.",4,6));
  }};
 }
}
