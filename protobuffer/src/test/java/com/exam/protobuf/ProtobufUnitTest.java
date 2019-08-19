package com.exam.protobuf;


import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Random;

import com.google.protobuf.Int32Value;
import com.google.protobuf.StringValue;

import com.exam.protobuf.AddressBookProtos.Person;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;


public class ProtobufUnitTest {

  private final String filePath = "address_book";

  @AfterEach
  public void cleanup() throws IOException {
    Files.deleteIfExists(Paths.get(filePath));
  }

  @Test
  public void givenGeneratedProtobufClass_whenCreateClass_thenShouldCreateJavaInstance() {
    //when
    String email = "j@baeldung.com";
    int id = new Random().nextInt();
    String name = "Michael Program";
    String number = "01234567890";
    AddressBookProtos.Person person =
        Person.newBuilder()
            .setId(Int32Value.of(id))
            .setName(StringValue.of(name))
            .setEmail(StringValue.of(email))
            .addNumbers(StringValue.of(number))
            .build();
    //then
    Assertions.assertEquals(person.getEmail().getValue(), email);
    Assertions.assertEquals(person.getId().getValue(), id);
    Assertions.assertEquals(person.getName().getValue(), name);
    Assertions.assertEquals(person.getNumbers(0).getValue(), number);
  }


  @Test
  public void givenAddressBookWithOnePerson_whenSaveAsAFile_shouldLoadFromFileToJavaClass() throws IOException {
    //given
    String email = "j@baeldung.com";
    int id = new Random().nextInt();
    String name = "Michael Program";
    String number = "01234567890";
    AddressBookProtos.Person person =
        AddressBookProtos.Person.newBuilder()
            .setId(Int32Value.of(id))
            .setName(StringValue.of(name))
            .setEmail(StringValue.of(email))
            .addNumbers(StringValue.of(number))
            .build();

    //when
    AddressBookProtos.AddressBook addressBook = AddressBookProtos.AddressBook.newBuilder().addPeople(person).build();
    FileOutputStream fos = new FileOutputStream(filePath);
    addressBook.writeTo(fos);
    fos.close();

    //then
    FileInputStream fis = new FileInputStream(filePath);
    AddressBookProtos.AddressBook deserialized =
        AddressBookProtos.AddressBook.newBuilder().mergeFrom(fis).build();
    fis.close();
    Assertions.assertEquals(deserialized.getPeople(0).getEmail().getValue(), email);
    Assertions.assertEquals(deserialized.getPeople(0).getId().getValue(), id);
    Assertions.assertEquals(deserialized.getPeople(0).getName().getValue(), name);
    Assertions.assertEquals(deserialized.getPeople(0).getNumbers(0).getValue(), number);
  }
}
