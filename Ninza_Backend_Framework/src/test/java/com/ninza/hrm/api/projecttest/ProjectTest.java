package com.ninza.hrm.api.projecttest;

import static io.restassured.RestAssured.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Random;

import org.hamcrest.Matchers;
import org.testng.Assert;
import org.testng.annotations.Test;

import com.mysql.cj.jdbc.Driver;
import com.ninza.hrm.api.pojoclasses.ProjectPojo;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ProjectTest {
	
	Random r = new Random();
	int random = r.nextInt(100);

	String ExpectedMsg = "Successfully Added";
	String projectName = "Ninja_HRM_Backend_Test" + random;
	ProjectPojo pObj;
	
	@Test
	public void AddSingleProjectWithCreatedTest() throws SQLException {
		
		// create project
	    pObj = new ProjectPojo(projectName, "Created", "Pavithra", 0);

		Response resp = given().contentType(ContentType.JSON)
				               .body(pObj).when()
				               .post("http://49.249.28.218:8091/addProject");

		// verify projectName,statuscode in API layer
		resp.then().assertThat().statusCode(201)
		           .assertThat().time(Matchers.lessThan(3000L))
		           .assertThat().contentType(ContentType.JSON)
		           .log().all();

		String actualMsg = resp.jsonPath().get("msg");
		Assert.assertEquals(actualMsg, ExpectedMsg);
		
		//verify the projectName in DB layer
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		Connection conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm","root@%","root");
		
		ResultSet result = conn.createStatement().executeQuery("Select * from project");
		
		boolean flag = false;
		while(result.next())
		{
			if(result.getString(4).equals(projectName))		
			{
				flag=true;
				break;
			}		
		}
				
		Assert.assertTrue(flag,"Project in DB is not verified");	
		System.out.println("DB is verified");
		conn.close();
	}
	
	
@Test(dependsOnMethods="jAddSingleProjectWithCreatedTest")
public void createDuplicateProjectTest() {
	
	given()
	 .contentType(ContentType.JSON)
	 .body(pObj)
	
	.when().post("http://49.249.28.218:8091/addProject")
	.then().assertThat().statusCode(409)
	.log().all();

	
	
	
}
	
	
	
}
