# Demoblaze Test Automation

Simple UI tests for https://www.demoblaze.com using Java, Selenium, TestNG and Maven.

## What you need
- Java 17 or newer (`java -version`)
- Maven (`mvn -version`)
- Google Chrome
- Internet connection (Selenium downloads the Chrome driver by itself)

## How to run
    mvn test                          # all tests
    mvn test -Dheadless=true          # without opening a browser window

In IntelliJ: open this folder, wait for Maven to load, right-click `testng.xml`, choose Run.

The report is created in `target/surefire-reports/`.

## Folders
- `base`  : opens and closes the browser
- `pages` : how to use each page (buttons, text boxes)
- `tests` : what we check

## Test cases (25)
| Class | Test | What it checks |
|---|---|---|
| CartTest | userCanAddProductToCart | User can add product to cart |
| CartTest | userCanDeleteProductFromCart | User can delete product from cart |
| CartTest | totalIsCorrectForTwoProducts | Total is correct for two products |
| CartTest | cartKeepsProductAfterRefresh | Cart keeps product after refresh |
| ContactTest | userCanSendContactMessage | User can send contact message |
| LoginTest | userCanSignUp | User can sign up |
| LoginTest | userCanLogInAndLogOut | User can log in and log out |
| LoginTest | wrongPasswordShowsError | Wrong password shows error |
| LoginTest | existingUsernameIsRejected | Existing username is rejected |
| LoginTest | emptySignUpIsRejected | Empty sign up is rejected |
| LoginTest | emptyLoginIsRejected | Empty login is rejected |
| LoginTest | unknownUserCannotLogIn | Unknown user cannot log in |
| OrderTest | userCanPlaceOrder | User can place order |
| OrderTest | confirmationShowsOrderDetails | Confirmation shows order details |
| OrderTest | emptyOrderFormIsRejected | Empty order form is rejected |
| OrderTest | orderFormCanBeClosed | Order form can be closed |
| PageTest | homeLinkOpensHomePage | Home link opens home page |
| PageTest | aboutUsOpensAndCloses | About us opens and closes |
| PageTest | sliderNextChangesImage | Slider next changes image |
| PageTest | sliderPreviousChangesImage | Slider previous changes image |
| ProductTest | categoryShowsOnlyItsProducts | Category shows only its products |
| ProductTest | productPageShowsNameAndPrice | Product page shows name and price |
| ProductTest | phonesCategoryWorks | Phones category works |
| ProductTest | monitorsCategoryWorks | Monitors category works |
| ProductTest | nextAndPreviousButtonsChangeProducts | Next and previous buttons change products |

Failed tests save a screenshot in `target/screenshots/`.

## Note
Demoblaze is a public demo site. Its products and prices can change, which can make a test fail.
