Feature: Drag and Drop from source to destination

  @smoke
  Scenario: verify drag and drop in frames
    Given user has opened the page which is having frames
    When user is trying to drag and drop in frame
    Then source has been dragged and dropeed to destination from source