package Com.Qspider.Spring_dependency;



import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import Com.Qspider.Spring_dependency.dto.CarDto;
import Com.Qspider.Spring_dependency.dto.DoctorDto;
import Com.Qspider.Spring_dependency.dto.EngineDto;
import Com.Qspider.Spring_dependency.dto.HosptialDto;
import Com.Qspider.Spring_dependency.dto.StoreDto;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext cont=new ClassPathXmlApplicationContext("META-INF/beans.xml");
        System.out.println("IOC container is created... \n");
        
        
        System.out.println(cont.getBean(CarDto.class));
        System.out.println(cont.getBean(EngineDto.class )+"\n");
        
        System.out.println(cont.getBean("hosptial1",HosptialDto.class));
        System.out.println(cont.getBean("doctor1",DoctorDto.class));
        System.out.println(cont.getBean("doctor2",DoctorDto.class)+" \n");
        
        
       System.out.println(cont.getBean("store1", StoreDto.class));
        
      
    }
}
