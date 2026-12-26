package com.divank.wgputzplan.service;

import com.divank.wgputzplan.dto.PlanEntryDto;
import com.divank.wgputzplan.entity.Household;
import com.divank.wgputzplan.repository.HouseholdRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class PushSchedulerService {

    private final HouseholdRepository householdRepository;
    private final PlanService planService;
    private final PushService pushService;

    public PushSchedulerService(HouseholdRepository householdRepository,PlanService planService,PushService pushService){
        this.householdRepository=householdRepository;
        this.planService=planService;
        this.pushService=pushService;
    }

    @Scheduled(cron = "0 0 8 * * MON",zone = "Europe/Berlin")
    public void mondayNewChore(){
        LocalDate today=LocalDate.now(ZoneId.of("Europe/Berlin"));

        for(Household household:householdRepository.findAll()){
            try{
                List<PlanEntryDto> plan=planService.getPlan(today,household.getId(),true);

                for(PlanEntryDto entry:plan){
                    pushService.sendToFlatmate(entry.getFlatmateId(), "New week! Your chore: " +entry.getTaskName() + " 🧽");
                }
            }
            catch(Exception e){
                System.err.println("Monday push failed for houeshold " +household.getId() + ": " + e.getMessage());
            }
        }

    }

    @Scheduled(cron = "0 0 8 * * WED",zone = "Europe/Berlin")
    public void wednesdayCheck(){
        LocalDate today=LocalDate.now(ZoneId.of("Europe/Berlin"));

        for(Household household:householdRepository.findAll()){
            try{
                List<PlanEntryDto> plan=planService.getPlan(today,household.getId(),false);

                for(PlanEntryDto entry:plan){
                    String message;
                    if(entry.isDone()){
                        message = "Well done! " + entry.getTaskName() + " is finished 💪";
                    }
                    else{
                        message="Reminder: " + entry.getTaskName() + " is still open this week. ";
                    }
                    pushService.sendToFlatmate(entry.getFlatmateId(),message);
                }
            }
            catch(Exception e){
                System.err.println("Wednesday push failed for houeshold " +household.getId() + ": " + e.getMessage());
            }
        }

    }

    @Scheduled(cron = "0 0 10 * * SUN",zone = "Europe/Berlin")
    public void sundayLastReminder(){
        LocalDate today=LocalDate.now(ZoneId.of("Europe/Berlin"));

        for(Household household:householdRepository.findAll()){
            try {
                List<PlanEntryDto> plan = planService.getPlan(today, household.getId(), false);

                for (PlanEntryDto entry : plan) {
                    if (!entry.isDone()) {
                        pushService.sendToFlatmate(entry.getFlatmateId(), "Last Reminder: " + entry.getTaskName() + " is still open, the week ends today! ⏰");
                    }
                }
            }catch(Exception e){
                System.err.println("Sunday push failed for houeshold " +household.getId() + ": " + e.getMessage());
            }
        }

    }
    @Scheduled(cron = "0 0 19 * * SUN",zone = "Europe/Berlin")
    public void sundaySummary(){
        LocalDate today=LocalDate.now(ZoneId.of("Europe/Berlin"));

        for(Household household:householdRepository.findAll()){
            try {
                List<PlanEntryDto> plan = planService.getPlan(today, household.getId(), false);

                List<String> open=new ArrayList<>();
                Set<Long> flatmateIds= new HashSet<>();

                for(PlanEntryDto entry:plan){
                    flatmateIds.add(entry.getFlatmateId());
                    if(!entry.isDone()){
                        open.add(entry.getFlatmateName() + " (" + entry.getTaskName() + ")");
                    }
                }

                String message;
                if(open.isEmpty()){
                    message="Everyone did their chore this week 🎉";
                }
                else{
                    message="Still open this week: " +String.join(", ", open);

                }

                for(Long flatmateId:flatmateIds){
                    pushService.sendToFlatmate(flatmateId,message);
                }
            }catch(Exception e){
                System.err.println("Sunday summary push failed for houeshold " +household.getId() + ": " + e.getMessage());
            }
        }

    }
}
