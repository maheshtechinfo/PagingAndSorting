package com.nt.runners;

import java.util.SortedMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.nt.entity.Actor;
import com.nt.service.IActorMgmtService;

@Component
public class PagingAnSortingTestRunner implements CommandLineRunner {

	@Autowired
	private IActorMgmtService actorService;

	@Override
	public void run(String... args) throws Exception {
		/*		try {
					// use actorService
					actorService.showAllActorsBySorting(false, "fee","name").forEach(System.out::println);
		
				} catch (Exception e) {
					e.printStackTrace();
				}*/
		
		/*try {
			Page<Actor> page = actorService.showActorsByPageNo(2, 3);
			page.forEach(System.out::println);
			System.out.println("Page No."+(page.getNumber()+1)+"/"+page.getTotalPages());
			System.out.println("is it first page :"+page.isFirst());
			System.out.println("is it last page :"+page.isLast());
			System.out.println("is current page has next page :"+page.hasNext());
			System.out.println("is current page has previous page :"+page.hasPrevious());
			System.out.println("Page Size:"+page.getSize());
			System.out.println("No of elements(records) in current page:"+page.getNumberOfElements());
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}*/
		/*	
			try {
				Page<Actor> page = actorService.showActorsByPageNoAndSrted(0, 5,true,"name");
				page.forEach(System.out::println);
				
				
			}catch(Exception e) {
				e.printStackTrace();
			}*/
		
		try {
			actorService.showActorsByPagination(2);
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
