package cz.cvut.fit.tjv.CDJizdenky;

import cz.cvut.fit.tjv.CDJizdenky.business.CustomerService;
import cz.cvut.fit.tjv.CDJizdenky.business.TicketService;
import cz.cvut.fit.tjv.CDJizdenky.business.TrainService;
import cz.cvut.fit.tjv.CDJizdenky.dao.CustomerRepository;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.CustomerJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.dao.jpa.TicketJpaRepository;
import cz.cvut.fit.tjv.CDJizdenky.domain.Customer;
import cz.cvut.fit.tjv.CDJizdenky.domain.Ticket;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

import java.util.Date;

//@SpringBootApplication
//public class TestSNJavaBackend {
//    public static void main(final String[] args){
//        var c1 = new Customer(1L, "Jan", "Spurny", new Date(2001,2,10), false);
//        var c2 = new Customer(2L, "Jitka", "Franzova", new Date(2005,5,25), true);
//
//        var t1 = new Ticket(5L, 1, new Date(2022,12,20), 500, "Kolinany", "Praha", c1);
//
//        ApplicationContext ctx = new AnnotationConfigApplicationContext("cz.cvut.fit.tjv.CDJizdenky");
//        var custSvc = ctx.getBean("CustomerService", CustomerService.class);
//        var ticketSvc = ctx.getBean("TicketService", TicketService.class);
//        var trainSvc = ctx.getBean("TrainService", TrainService.class);
//
//        System.out.println("Inserting customer " + c1);
//        custSvc.create(c1);
//        System.out.println("Inserting user " + c2);
//        custSvc.create(c2);
//
//        System.out.println("Initial listing of");
//        System.out.println("Customers:");
//        System.out.println(custSvc.readAll());
//
//
//    }
//}
