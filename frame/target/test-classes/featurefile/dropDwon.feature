Feature: To validate the dropdown functions
  @Saticdropdown
  Scenario: Dropdown validations
    Given user able to launch the spicejet web
    When static dropdown validations
    And user can bale to select all the drop down list

  @Dynamicdropdown
  Scenario: Dropdown validations
    Given user able to launch the spicejet web
    When Dynamic dropdown validations
    And user can able to select dynamic dropdown