package com.springbatch.beans;

import com.springbatch.record.Person;
import org.springframework.batch.item.ItemProcessor;

public class PersonItemProcessor implements ItemProcessor<Person, Person>  {
    @Override
    public Person process(Person person) throws Exception {
        //this is our Business Logic that we are performing on our data in batch operations
        //this is a changing class according to our business logic
        final String firstName = person.firstName().toUpperCase();
        final String lastName  =person.lastName().toUpperCase();

        final Person tranformedPerson = new Person(firstName,lastName);

        return tranformedPerson;
    }
}
