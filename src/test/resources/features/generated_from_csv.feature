Feature: Generated from manual_testcases.csv

  Scenario: Kiểm tra tìm kiếm trên trang Dantri
    Given I go to url "https://dantri.com.vn"
    When I click element with xpath "//input[@class='input-search-header']"
    When I enter "Tin tức" into element with xpath "//input[@class='input-search-header']"
    Then element with xpath "//input[@class='input-search-header']" should be visible

  Scenario: Kiểm tra truy cập trang chủ
    Given I go to url "https://dantri.com.vn"
    Then element with xpath "//body" should be visible

  Scenario: Kiểm tra click nút đăng nhập
    Given I go to url "https://dantri.com.vn"
    When I click element with xpath "//button[@id='login']"
    Then element with xpath "//form[@id='login-form']" should be visible
