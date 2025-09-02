package com.nns.blog.repositories;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
public class UserRepositoryTests {

    @Autowired
    private UserRepository userRepo;

    @Test
    public void repoTest() {
        String className = this.userRepo.getClass().getName();
        String pkgName = this.userRepo.getClass().getPackageName();
        System.out.println(className);
        System.out.println(pkgName);
    }

}
