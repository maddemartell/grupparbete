Java-version: 26? Spring Boot 4.2.0 Databasnamn: items

# CAR

### Viggo Öfors

### Collection namn: cars

### Klass namn: Car

- id : String
- make : String (obligatorisk)
- model : String
- price : double
- getters, setters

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
- genre : List<Genre>
- hours : Double
- getters, setters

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
- getters, setters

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




