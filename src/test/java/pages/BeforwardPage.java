package pages;



public class BeforwardPage extends BasePage{

    private String marcasDropdown = "//select[@name='make']";
    private String searchFiels ="//input[@id='header-search-keyword']";
    private String searchButton = "//i[@class='fa icon-search']";
    private String amountSearch ="//span[@class='search-count fn-available-criteria-count']";


    public BeforwardPage(){
        super(driver);
    }

    public void navigateToBeforwardPage(){
        navigateTo("https://www.beforward.jp/es/");
    }

    public int marcasDropdownSize(){
        return dropdownSize(marcasDropdown);
    }

    public void enterSearchCriteria(String makeName){
        
        System.out.println("Palabra clave  "+makeName);
        write(searchFiels, makeName);
    } 
    
    public void clickSearch(){
        clickElement(searchButton);

    }

    public String searchActualAmount(){
        
        return textFromElement(amountSearch);
    }

}
