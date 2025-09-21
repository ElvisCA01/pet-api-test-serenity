@TestPetStore
Feature: Api test de PetStore
  Como usuario de PetStore
  Quiero obtener una lista de mascotas por su disponibilidad
  Para poder verificar el estado de cada mascota

  @CP_01 @GetPetsByStatus
  Scenario: Obtener todas las mascotas por su disponibilidad
    Given el usuario tiene el endpoint de la PetStore
    When el usuario realiza una consulta de las mascotas con estado "available"
    Then el codigo de respuesta deberia ser 200

  @CP_02 @PostPet
  Scenario Outline: Crear un registro de una mascota
    Given el usuario tiene el endpoint de la PetStore
    When el usuario crea una mascota con id <id>, categoria <categoryId>, nombreCategoria "<categoryName>", nombre "<name>", foto "<photoUrl>", tagId <tagId>, tagName "<tagName>", estado "<status>"
    Then el codigo de respuesta deberia ser 200

    Examples:
      | id | categoryId | categoryName | name | photoUrl                                                               | tagId | tagName | status    |
      | 1  | 0          | doggie       | Max  | https://cdn.britannica.com/16/234216-050-C66F8665/beagle-hound-dog.jpg | 1     | beagle  | available |

  @CP_03 @PutPet
  Scenario Outline: Actualizar un registro de una mascota
    Given el usuario tiene el endpoint de la PetStore
    When el usuario actualiza una mascota con id <id>, categoria <categoryId>, nombreCategoria "<categoryName>", nombre "<name>", foto "<photoUrl>", tagId <tagId>, tagName "<tagName>", estado "<status>"
    Then el codigo de respuesta deberia ser 200
    And la respuesta deberia contener el nombre "<name>"
    And el estado deberia ser "<status>"

    Examples:
      | id | categoryId | categoryName | name  | photoUrl                                                               | tagId | tagName | status |
      | 1  | 0          | doggie       | Pedro | https://cdn.britannica.com/16/234216-050-C66F8665/beagle-hound-dog.jpg | 1     | beagle  | sold   |