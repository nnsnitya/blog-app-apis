package com.nns.blog;

import com.nns.blog.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class BlogAppApisApplicationTests {

	@Test
	void contextLoads() {
	}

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
