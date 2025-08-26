Aggies do not lie, cheat, or steal.

Please understand that due to pathing complications, my project folder does not follow the same format as the in class documentation.
The lib folder was originally empty because I used the Java Project Manager extension to upload the .jar files into Referenced Libraries. This can be seen in settings.json.
The bin folder that is not inside lib is needed to be able to run the UI using the code runner extension.

Before compiling and running this project, be sure that your terminal is pathed corrective to this project folder, JavaFXProject.

To compile this project run this command in the terminal:
javac --module-path "C:/Java/javafx-sdk-24.0.1/lib" --add-modules javafx.controls,javafx.fxml src/*.java

After successfully compiling the .java files in this project, run this command to open the UI:
java --module-path "C:/Java/javafx-sdk-24.0.1/lib" --add-modules javafx.controls,javafx.fxml -cp src App 

Besides the required User GUI and Admin GUI included in this project, I have included 
    1. A "Bank" system where the admin can only restock items if he has enough money in the bank.
        - If there is not enough money in the bank, then no changes to the quantity of stock will be made.
    2. An assistant sitting on top of the truck which warns the admin and customer of any invalid inputs while restocking or ordering (He's more sassy towards the customer). 
        - The assistant will warn when the input is less than or equal to 0 or is non-numeric.
        - The assistant will let the admin know if they have exceeded the maximum amount of stock and prevents the admin from restocking over it.
        - The assistant will let the customer know if they do not have enough of an item in stock.
    3. Revenue tracking for individual items
        - The amount of revenue that is generated for each individual item is listed on the admin GUI.