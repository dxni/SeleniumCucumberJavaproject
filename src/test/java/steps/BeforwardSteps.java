package steps;

import io.cucumber.java.en.*;
import pages.BeforwardPage;
import org.testng.Assert;


public class BeforwardSteps {
    
    BeforwardPage beforward = new BeforwardPage();

    @Given("I navigate to the beforward Page")
    public void navigateToPage(){
        beforward.navigateToBeforwardPage();
    }

    @Then("I can verify that the number of car marcas is 138")
    public void returnAmountOfMarcas(){
        int expectedAmount= 138;
        int actualAmount = beforward.marcasDropdownSize();
        System.out.println("La cantidad de marcas de autos: "+actualAmount);
        Assert.assertEquals(actualAmount, expectedAmount);

    }

    @When("I select the car {string}")
    public void searchTheMakeList(String makeName){
        //System.out.println("esta es la Marca para buscar "+makeName);
        beforward.enterSearchCriteria(makeName);
        beforward.clickSearch();
    }

    @Then("I can see it has {string} records in the results")
    public void validateAmount(String expectedAmount){

        //System.out.println("sdfsd "+expectedAmount);
        String actualAmount = beforward.searchActualAmount();
        Assert.assertEquals(actualAmount, expectedAmount);
    }

}
