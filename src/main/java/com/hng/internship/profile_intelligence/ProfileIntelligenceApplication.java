package com.hng.internship.profile_intelligence;

import com.hng.internship.profile_intelligence.model.Data;
import com.hng.internship.profile_intelligence.model.Profile;
import com.hng.internship.profile_intelligence.repository.ProfileRepository;
import org.apache.tomcat.util.http.fileupload.IOUtils;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.core.io.ClassPathResource;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@SpringBootApplication
public class ProfileIntelligenceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProfileIntelligenceApplication.class, args);
	}

	@Bean
	public CommandLineRunner databaseLoader(ProfileRepository profileRepository) throws IOException {
		return args -> {

				ClassPathResource configFile = new ClassPathResource("config.json");
				String json = configFile.getContentAsString(Charset.defaultCharset());
				ObjectMapper mapper = new ObjectMapper();
				Data[] datas = mapper.readValue(json, Data[].class);
				List<Profile> profileList = new ArrayList<>();
				for(Data data : datas)
				{
					Profile p = new Profile();
					p.setCreated_at();
					p.setAge(data.getAge());
					p.setAge_group(data.getAge_group());
					p.setName(data.getName());
					p.setGender(data.getGender());
					p.setCountry_id(data.getCountry_id());
					p.setCountry_probability(data.getCountry_probability());
					p.setProbability(data.getGender_probability());
					p.setCountry_name(data.getCountry_name());
					profileList.add(p);
				}

				profileRepository.saveAll(profileList);


		};
	}




}
