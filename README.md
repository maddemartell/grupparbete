Java-version: 25 Spring Boot 4.2.0 Databasnamn: items Testdatabasnamn: items_test

# CAR

### Viggo Öfors

### Collection namn: cars

### Klass namn: Car

- id : String
- make : String (obligatorisk)
- model : String
- price : double
- getters

## Validation

```gson
{
  $jsonSchema: {
    required: [
      'make',
      'model',
      'price'
    ],
    properties: {
      make: {
        bsonType: 'string'
      },
      model: {
        bsonType: 'string'
      },
      price: {
        bsonType: 'double'
      }
    }
  }
}
```

# MOVIE

### Madeleine Hjelminge

### Collection namn: movies

### Klass namn: Movie

- id : String
- title : String (obligatorisk)
- directors : List<Director>
- actors : List<Actor>
- genres : List<String>
- hours : Double
- getters
- toString ()

### Klass namn: Director (inbäddade dokument)

- name : String
- age : Integer
- getters, setters
- toString ()

### Klass namn: Actor (inbäddade dokument)

- name : String
- age : Integer
- getters, setters
- toString ()

## Validation

```gson
{
$jsonSchema: {
required: [
'title'
],
properties: {
title: {
bsonType: 'string'
}
}
}
}
```

# Book

### Noah Kilian

### Collection namn: books

### Klass namn: Book

- id: String
- title : String (obligatorisk)
- author : String
- getters

## Validation

```gson
{
$jsonSchema: {
required: [
'title'
],
properties: {
title: {
bsonType: 'string'
}
}
}
}
```




