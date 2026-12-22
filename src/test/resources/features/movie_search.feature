Feature: Search movies by title
  As a moviegoer
  So that I can find a movie I already have in mind without scrolling the whole list
  I want to search movies by title

  Background:
    Given a movie "Alien" rated "R" released in 1979 is in the catalog
    And a movie "Aliens" rated "R" released in 1986 is in the catalog
    And a movie "Aladdin" rated "G" released in 1992 is in the catalog

  Scenario: Happy path - every title that contains the text is shown
    When I search movies for "ALIEN"
    Then I should see "Alien"
    And I should see "Aliens"
    And I should not see "Aladdin"

  Scenario: Sad path - no title contains the text
    When I search movies for "xyz"
    Then I should see no movies
