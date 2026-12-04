Feature: Planet and Moon Images Tests
  1. Planets/Moons should allow adding an associated image
  2. Planet/Moon images should not be required for the data to be added to the database
  3. JPEG & PNG should be supported for planet/moon images

  Background:
    Given the user is logged in and on the home page

  Scenario Outline: Adding a planet with an image file
    Given planet is selected in the dropdown
    When  a unique planet name and image file "<filename>" is added
    Then  the planet add status should be "<expected_outcome>"

    Examples:
      | filename           | expected_outcome |
      | valid_photo.jpeg   | success          |
      | valid_icon.png     | success          |
      | tiger.jpg          | success          |
      | animated.gif       | rejected         |
      | document.txt       | rejected         |
#      | fake_image.jpeg    | rejected         |

  Scenario Outline: Adding a moon with an image file
    Given moon is selected in the dropdown
    When  a unique moon name and valid orbited planet id and image file "<filename>" is added
    Then  the moon add status should be "<expected_outcome>"

    Examples:
      | filename           | expected_outcome |
      | valid_photo.jpeg   | success          |
      | valid_icon.png     | success          |
      | tiger.jpg          | success          |
      | animated.gif       | rejected         |
      | document.txt       | rejected         |
#      | fake_image.jpeg    | rejected         |

  Scenario: Adding a planet without an image file
    Given planet is selected in the dropdown
    When  a unique planet name is provided
    Then  the planet is successfully added and displayed on the home page

  Scenario: Adding a moon without an image file
    Given moon is selected in the dropdown
    When  a unique moon name and valid orbited planet id is provided
    Then  the moon is successfully added and displayed on the home page