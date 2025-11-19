package ek.osnb.demotdd.controller;

import ek.osnb.demotdd.model.SubnetInfo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subnet")
public class SubnetController {


    @GetMapping
    public ResponseEntity<SubnetInfo> getSubnetInfo(@RequestParam String cidr) {
        return ResponseEntity.ok(SubnetInfo.from(cidr));
    }
}
