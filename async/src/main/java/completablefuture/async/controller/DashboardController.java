package completablefuture.async.controller;

import completablefuture.async.entity.DashboardEntity;
import completablefuture.async.service.DashboardService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@AllArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/getinfo/{id}")
    public DashboardEntity getInfo(@PathVariable int id){
        return dashboardService.getInfo(id);
    }
}
