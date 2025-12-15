package Resources;

import StepDefinations.StepDefinition;
import pojoClasses.AddLocation;
import pojoClasses.LocationDetails;

import java.util.ArrayList;
import java.util.List;

public class Payloads {
    AddLocation location1;
    LocationDetails locationDetailsObj;
    public AddLocation  addLocationPayload(String name, String phoneNumber, String address){
        location1=new AddLocation();
        locationDetailsObj=new LocationDetails();
        locationDetailsObj.setLat(-38.383494);
        locationDetailsObj.setLng( 33.427362);
        location1.setLocation(locationDetailsObj);
        location1.setAccuracy(50);
        location1.setName(name);
        location1.setPhone_number(phoneNumber);
        location1.setAddress(address);

        List<String> types = new ArrayList<>();
        types.add("shoe park");
        types.add("shop");
        location1.setTypes(types);
        location1.setWebsite("http://google.com");
        location1.setLanguage( "French-IN");
        System.out.println(location1);


        return location1;

    }
}
