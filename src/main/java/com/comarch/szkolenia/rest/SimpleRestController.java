package com.comarch.szkolenia.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class SimpleRestController {

    @RequestMapping(path = "/test1", method = RequestMethod.GET)
    public void test1() {
        System.out.println("test1");
    }

    @RequestMapping(path = "/test2", method = RequestMethod.GET)
    public Client test2() {
        return new Client("Jan", "Kowalski", 30);
    }

    @PostMapping("/test3/{name}/{surname}")
    public Client test3(@RequestBody Client client,
                        @PathVariable("name") String name,
                        @PathVariable("surname") String surname,
                        @RequestParam("wiek") int age,
                        @RequestHeader("h1") String h1,
                        @RequestHeader("h2") String h2) {
        System.out.println(client);
        System.out.println(name);
        System.out.println(surname);
        System.out.println(age);
        System.out.println(h1);
        System.out.println(h2);

        return new Client("Anna", "Nowak", 25);
    }

    @GetMapping("/test4")
    public ResponseEntity<Client> test4() {
        return ResponseEntity.status(HttpStatus.CREATED)
                .header("h1", "v1")
                .header("h2", "v2")
                .body(new Client("Anna", "Nowak", 25));
    }
}
