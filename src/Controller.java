
import java.util.ArrayList;
import java.util.List;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.scene.text.Text;

public class Controller {
    @FXML
    private GridPane orderGridPane;
    @FXML
    private Button orderButton;
    @FXML
    private TabPane adminConsole;
    @FXML 
    private Button adminButton;
    @FXML
    private AnchorPane speechPane;
    @FXML
    private TextField grilledCheeseBuyQty;
    @FXML
    private TextField spriteBuyQty;
    @FXML
    private TextField cokeBuyQty;
    @FXML
    private TextField waterBuyQty;
    @FXML
    private TextField rootBeerBuyQty;
    @FXML
    private TextField sweetTeaBuyQty;
    @FXML
    private Text grilledCheeseStockLabel;
    @FXML
    private Text cokeStockLabel;
    @FXML
    private Text waterStockLabel;
    @FXML
    private Text spriteStockLabel;
    @FXML
    private Text rootBeerStockLabel;
    @FXML
    private Text sweetTeaStockLabel;
    @FXML
    private TextField grilledCheeseRestockQty, cokeRestockQty, waterRestockQty, spriteRestockQty, rootBeerRestockQty, sweetTeaRestockQty;
    @FXML
    private Button grilledCheeseRestockButton, cokeRestockButton, spriteRestockButton, rootBeerRestockButton, sweetTeaRestockButton;
    @FXML
    private Text grilledCheeseRestockCost, cokeRestockCost, spriteRestockCost, waterRestockCost, rootBeerRestockCost, sweetTeaRestockCost;
    @FXML
    private Text grilledCheeseSold, cokeSold, waterSold, spriteSold, rootBeerSold, sweetTeaSold;
    @FXML
    private Text grilledCheeseRev, cokeRev, waterRev, spriteRev, rootBeerRev, sweetTeaRev, totalRev;
    @FXML
    private Text leastPopular, mostPopular;
    @FXML
    private AnchorPane cokePane1, cokePane2, waterPane1, waterPane2, spritePane1, spritePane2, rootBeerPane, sweetTeaPane;
    @FXML
    private Text bankAmt;
    @FXML
    private Text speechText;

    private double bankBalance = 0;
    private int grilledCheeseStock = 64; private int cokeStock = 32; private int waterStock = 32; private int spriteStock = 32; private int rootBeerStock = 16; private int sweetTeaStock = 16;
    private int totalCokeStock = 32; private int totalWaterStock = 32; private int totalSpriteStock = 32; private int totalRootBeerStock = 16; private int totalSweetTeaStock = 16;
    private int numGrilledCheese = 0; private int numCoke = 0; private int numWater = 0; private int numSprite = 0; private int numRootBeer = 0; private int numSweetTea = 0;
    private double grilledCheeseTotalRev = 0; private double cokeTotalRev = 0; private double waterTotalRev = 0; private double spriteTotalRev = 0; private double rootBeerTotalRev = 0; private double sweetTeaTotalRev = 0; private double totalRevenue = 0;
    private int cokeSlots = 2; private int waterSlots = 2; private int spriteSlots = 2; private int rootBeerSlots = 1; private int sweetTeaSlots = 1;
    private AnchorPane leastPopPane, mostPopPane;
    double totalCost = 0;
    
    @FXML
    public void initialize() {
        orderButton.setOnAction(event -> {
            boolean isVisible = orderGridPane.isVisible();
            boolean adminConsoleVisible = adminConsole.isVisible();

            if (adminConsoleVisible) {
                speechText.setText("Exit out of the admin console first!");
                speechPane.setVisible(true);
                return;
            }

            orderGridPane.setVisible(!isVisible);
            if (orderGridPane.isVisible()) {
                orderButton.setText("Exit");
                orderButton.setStyle("-fx-background-color: rgb(197, 26, 26); -fx-text-fill: white;");
            } else {
                orderButton.setText("Order Here");
                orderButton.setStyle("-fx-background-color: lightgray; -fx-text-fill: black;");
                speechPane.setVisible(false);
            }
        });

        adminButton.setOnAction(event -> {
            boolean isVisible = adminConsole.isVisible();
            boolean orderMenuVisible = orderGridPane.isVisible();

            if (orderMenuVisible) {
                speechText.setText("Exit out of the order menu first!");
                speechPane.setVisible(true);
                return;
            }

            adminConsole.setVisible(!isVisible);
            if (adminConsole.isVisible()) {
                adminButton.setText("Exit");
                adminButton.setStyle("-fx-background-color: rgb(197, 26, 26); -fx-text-fill: white;");
            } else {
                adminButton.setText("Admin Console");
                adminButton.setStyle("-fx-background-color: lightgray; -fx-text-fill: black;");
                speechPane.setVisible(false);
            }
        });

        grilledCheeseRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateGrilledCheeseRestockCost(newValue);
        });

        cokeRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateCokeRestockCost(newValue);
        });

        spriteRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateSpriteRestockCost(newValue);
        });

        waterRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateWaterRestockCost(newValue);
        });

        rootBeerRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateRootBeerRestockCost(newValue);
        });

        sweetTeaRestockQty.textProperty().addListener((observable, oldValue, newValue) -> {
            updateSweetTeaRestockCost(newValue);
        });
    }

    private void updateGrilledCheeseRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*2;
        grilledCheeseRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    private void updateCokeRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*1;
        cokeRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    private void updateWaterRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*0.5;
        waterRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    private void updateSpriteRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*1;
        spriteRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    private void updateRootBeerRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*1;
        rootBeerRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    private void updateSweetTeaRestockCost(String qtyText) {
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity < 0) {
                    quantity = 0;
                }
            } catch (NumberFormatException e) {
                quantity = 0;
            }
        }

        double totalCost = quantity*1;
        sweetTeaRestockCost.setText("$" + String.format("%.2f", totalCost));
    }

    @FXML
    private void updateLeastPopular() {
        List<Integer> sales = new ArrayList<>();

        if (cokeSlots > 0) {
            sales.add(numCoke);
        }
        if (waterSlots > 0) {
            sales.add(numWater);
        }
        if (spriteSlots > 0) {
            sales.add(numSprite);
        }
        if (rootBeerSlots > 0) {
            sales.add(numRootBeer);
        }
        if (sweetTeaSlots > 0) {
            sales.add(numSweetTea);
        }

        int least = sales.get(0);
        int most = sales.get(0);
    
        for (int i = 1; i < sales.size(); i++) {
            least = Math.min(least, sales.get(i));
            most = Math.max(most, sales.get(i));
        }
    
        if (least == numSweetTea && sweetTeaSlots > 0) {
            leastPopular.setText("Sweet Tea");
            leastPopPane = sweetTeaPane;
        } else if (least == numRootBeer && rootBeerSlots > 0) {
            leastPopular.setText("Root Beer");
            leastPopPane = rootBeerPane;
        } else if (least == numSprite && spriteSlots > 0) {
            leastPopular.setText("Sprite");
            if (spritePane1 != null && spritePane1.getParent() != null) {
                leastPopPane = spritePane1;
            } else if (spritePane2 != null && spritePane2.getParent() != null) {
                leastPopPane = spritePane2;
            } else {
                leastPopPane = null;
            }
        } else if (least == numWater && waterSlots > 0) {
            leastPopular.setText("Water");
            if (waterPane1 != null && waterPane1.getParent() != null) {
                leastPopPane = waterPane1;
            } else if (waterPane2 != null && waterPane2.getParent() != null) {
                leastPopPane = waterPane2;
            } else {
                leastPopPane = null;
            }
        } else if (least == numCoke && cokeSlots > 0) {
            leastPopular.setText("Coke");
            if (cokePane1 != null && cokePane1.getParent() != null) {
                leastPopPane = cokePane1;
            } else if (cokePane2 != null && cokePane2.getParent() != null) {
                leastPopPane = cokePane2;
            } else {
                leastPopPane = null;
            }
        } else {
            if (sweetTeaSlots > 0) {
                leastPopPane = sweetTeaPane;
                leastPopular.setText("Sweet Tea");
            } else if (rootBeerSlots > 0) {
                leastPopPane = rootBeerPane;
                leastPopular.setText("Root Beer");
            } else if (spriteSlots > 0) {
                if (spritePane1 != null && spritePane1.getParent() != null) {
                    leastPopPane = spritePane1;
                } else if (spritePane2 != null && spritePane2.getParent() != null) {
                    leastPopPane = spritePane2;
                } else {
                    leastPopPane = null;
                }
                leastPopular.setText("Sprite");
            } else if (waterSlots > 0 ) {
                if (waterPane1 != null && waterPane1.getParent() != null) {
                    leastPopPane = waterPane1;
                } else if (waterPane2 != null && waterPane2.getParent() != null) {
                    leastPopPane = waterPane2;
                } else {
                    leastPopPane = null;
                }
                leastPopular.setText("Water");
            } else {
                if (cokePane1 != null && cokePane1.getParent() != null) {
                    leastPopPane = cokePane1;
                } else if (cokePane2 != null && cokePane2.getParent() != null) {
                    leastPopPane = cokePane2;
                } else {
                    leastPopPane = null;
                }
                leastPopular.setText("Coke");
            }
        }

        if (most == numCoke && cokeSlots > 0) {
            mostPopular.setText("Coke");
            if (cokePane1 != null && cokePane1.getParent() != null) {
                mostPopPane = cokePane1;
            } else if (cokePane2 != null && cokePane2.getParent() != null) {
                mostPopPane = cokePane2;
            } else {
                mostPopPane = null;
            }
        } else if (most == numWater && waterSlots > 0) {
            mostPopular.setText("Water");
            if (waterPane1 != null && waterPane1.getParent() != null) {
                mostPopPane = waterPane1;
            } else if (waterPane2 != null && waterPane2.getParent() != null) {
                mostPopPane = waterPane2;
            } else {
                mostPopPane = null;
            }
        } else if (most == numSprite && spriteSlots > 0) {
            mostPopular.setText("Sprite");
            if (spritePane1 != null && spritePane1.getParent() != null) {
                mostPopPane = spritePane1;
            } else if (spritePane2 != null && spritePane2.getParent() != null) {
                mostPopPane = spritePane2;
            } else {
                mostPopPane = null;
            }
        } else if (most == numRootBeer && rootBeerSlots > 0) {
            mostPopular.setText("Root Beer");
            mostPopPane = rootBeerPane;
        } else if (most == numSweetTea && sweetTeaSlots > 0) {
            mostPopular.setText("Sweet Tea");
            mostPopPane = sweetTeaPane;
        }
    }    

    private AnchorPane createCopyPane(AnchorPane original) {
        AnchorPane copy = new AnchorPane();

        copy.setBackground(original.getBackground());
        copy.setPadding(original.getPadding());
        copy.setStyle(original.getStyle());
        copy.getStyleClass().addAll(original.getStyleClass());
        copy.setPrefWidth(original.getPrefWidth());
        copy.setPrefHeight(original.getPrefHeight());
    
        for (Node child : original.getChildren()) {
            Node childCopy = null;
    
            if (child instanceof Text text) {
                Text textCopy = new Text(text.getText());
                textCopy.setFont(text.getFont());
                textCopy.setStyle(text.getStyle());
                textCopy.setWrappingWidth(text.getWrappingWidth());
                textCopy.setTextAlignment(text.getTextAlignment());
                textCopy.setFill(text.getFill());
                childCopy = textCopy;
            }                      
            else if (child instanceof ImageView imageView) {
                ImageView imageViewCopy = new ImageView(imageView.getImage());
                imageViewCopy.setFitWidth(imageView.getFitWidth());
                imageViewCopy.setFitHeight(imageView.getFitHeight());
                imageViewCopy.setPreserveRatio(imageView.isPreserveRatio());
                childCopy = imageViewCopy;
            }
    
            if (childCopy != null) {
                AnchorPane.setTopAnchor(childCopy, AnchorPane.getTopAnchor(child));
                AnchorPane.setBottomAnchor(childCopy, AnchorPane.getBottomAnchor(child));
                AnchorPane.setLeftAnchor(childCopy, AnchorPane.getLeftAnchor(child));
                AnchorPane.setRightAnchor(childCopy, AnchorPane.getRightAnchor(child));

                childCopy.setLayoutX(child.getLayoutX());
                childCopy.setLayoutY(child.getLayoutY());
    
                copy.getChildren().add(childCopy);
            }
        }
    
        return copy;
    }    

    @FXML
    private void handleReassign() {
        if (leastPopular.getText().equals(mostPopular.getText())) {
            return;
        }

        updateLeastPopular();
        
        if (leastPopPane != null && mostPopPane != null) {
            GridPane parentGrid = (GridPane) leastPopPane.getParent();

            Integer row = GridPane.getRowIndex(leastPopPane);
            Integer col = GridPane.getColumnIndex(leastPopPane);

            if (row == null) row = 0;
            if (col == null) col = 0;

            AnchorPane copyPane = createCopyPane(mostPopPane);

            parentGrid.getChildren().remove(leastPopPane);

            parentGrid.add(copyPane, col, row);

            if (leastPopPane == sweetTeaPane) {
                sweetTeaSlots -= 1;
                totalSweetTeaStock = 16 * sweetTeaSlots;
            } else if (leastPopPane == rootBeerPane) {
                rootBeerSlots -= 1;
                totalRootBeerStock = 16 * rootBeerSlots;
            } else if (leastPopPane == spritePane1 || leastPopPane == spritePane2) {
                spriteSlots -= 1;
                totalSpriteStock = 16 * spriteSlots;
            } else if (leastPopPane == waterPane1 || leastPopPane == waterPane2) {
                waterSlots -= 1;
                totalWaterStock = 16 * waterSlots;
            } else {
                cokeSlots -= 1;
                totalCokeStock = 16 * cokeSlots;
            }

            if (mostPopPane == sweetTeaPane) {
                sweetTeaSlots += 1;
                totalSweetTeaStock = 16 * sweetTeaSlots;
            } else if (mostPopPane == rootBeerPane) {
                rootBeerSlots += 1;
                totalRootBeerStock = 16 * rootBeerSlots;
            } else if (mostPopPane == spritePane1 || mostPopPane == spritePane2) {
                spriteSlots += 1;
                totalSpriteStock = 16 * spriteSlots;
            } else if (mostPopPane == waterPane1 || mostPopPane == waterPane2) {
                waterSlots += 1;
                totalWaterStock = 16 * waterSlots;
            } else {
                cokeSlots += 1;
                totalCokeStock = 16 * cokeSlots;
            }

            updateLeastPopular();
        }
    }

    @FXML
    private void handleBuyGrilledCheese() {
        String qtyText = grilledCheeseBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (grilledCheeseStock >= quantity) {
            double totalCost = quantity * 5.99;
            bankBalance += totalCost;
            grilledCheeseStock -= quantity;
            grilledCheeseStockLabel.setText("Current Stock: " + grilledCheeseStock);
            numGrilledCheese += quantity;
            grilledCheeseSold.setText("Sold: " + numGrilledCheese);
            grilledCheeseTotalRev += totalCost;
            grilledCheeseRev.setText("$"+String.format("%.2f", grilledCheeseTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleBuyCoke() {
        String qtyText = cokeBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (cokeStock >= quantity) {
            double totalCost = quantity * 1.99;
            bankBalance += totalCost;
            cokeStock -= quantity;
            cokeStockLabel.setText("Current Stock: " + cokeStock);
            numCoke += quantity;
            cokeSold.setText("Sold: " + numCoke);
            cokeTotalRev += totalCost;
            cokeRev.setText("$"+String.format("%.2f", cokeTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleBuyWater() {
        String qtyText = waterBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (waterStock >= quantity) {
            double totalCost = quantity * 1.50;
            bankBalance += totalCost;
            waterStock -= quantity;
            waterStockLabel.setText("Current Stock: " + waterStock);
            numWater += quantity;
            waterSold.setText("Sold: " + numWater);
            waterTotalRev += totalCost;
            waterRev.setText("$"+String.format("%.2f", waterTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleBuySprite() {
        String qtyText = spriteBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (spriteStock >= quantity) {
            double totalCost = quantity * 1.99;
            bankBalance += totalCost;
            spriteStock -= quantity;
            spriteStockLabel.setText("Current Stock: " + spriteStock);
            numSprite += quantity;
            spriteSold.setText("Sold: " + numSprite);
            spriteTotalRev += totalCost;
            spriteRev.setText("$"+String.format("%.2f", spriteTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleBuyRootBeer() {
        String qtyText = rootBeerBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (rootBeerStock >= quantity) {
            double totalCost = quantity * 1.99;
            bankBalance += totalCost;
            rootBeerStock -= quantity;
            rootBeerStockLabel.setText("Current Stock: " + rootBeerStock);
            numRootBeer += quantity;
            rootBeerSold.setText("Sold: " + numRootBeer);
            rootBeerTotalRev += totalCost;
            rootBeerRev.setText("$"+String.format("%.2f", rootBeerTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleBuySweetTea() {
        String qtyText = sweetTeaBuyQty.getText().trim();

        int quantity = 1; // default quantity if blank

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if (sweetTeaStock >= quantity) {
            double totalCost = quantity * 1.99;
            bankBalance += totalCost;
            sweetTeaStock -= quantity;
            sweetTeaStockLabel.setText("Current Stock: " + sweetTeaStock);
            numSweetTea += quantity;
            sweetTeaSold.setText("Sold: " + numSweetTea);
            sweetTeaTotalRev += totalCost;
            sweetTeaRev.setText("$"+String.format("%.2f", sweetTeaTotalRev));
            bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
            totalRevenue += totalCost;
            totalRev.setText("$" + String.format("%.2f", totalRevenue));
            updateLeastPopular();
        } else {
            speechText.setText("We don't have enough of this item.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockGrilledCheese() {
        String qtyText = grilledCheeseRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (grilledCheeseStock+quantity <= 64) {
                grilledCheeseStock += quantity;
                bankBalance -= 2;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                grilledCheeseStockLabel.setText("Current Stock: " + grilledCheeseStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have 64 of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockCoke() {
        String qtyText = cokeRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (cokeStock+quantity <= totalCokeStock) {
                cokeStock += quantity;
                bankBalance -= 1;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                cokeStockLabel.setText("Current Stock: " + cokeStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have " + totalCokeStock + " of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockWater() {
        String qtyText = waterRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (waterStock+quantity <= totalWaterStock) {
                waterStock += quantity;
                bankBalance -= 1;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                waterStockLabel.setText("Current Stock: " + waterStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have " + totalWaterStock + " of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockSprite() {
        String qtyText = spriteRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (spriteStock+quantity <= totalSpriteStock) {
                spriteStock += quantity;
                bankBalance -= 1;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                spriteStockLabel.setText("Current Stock: " + spriteStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have " + totalSpriteStock + " of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockRootBeer() {
        String qtyText = rootBeerRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (rootBeerStock+quantity <= totalRootBeerStock) {
                rootBeerStock += quantity;
                bankBalance -= 1;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                rootBeerStockLabel.setText("Current Stock: " + rootBeerStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have " + totalRootBeerStock + " of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }

    @FXML
    private void handleRestockSweetTea() {
        String qtyText = sweetTeaRestockQty.getText().trim();
        int quantity = 0;

        if (!qtyText.isEmpty()) {
            try {
                quantity = Integer.parseInt(qtyText);
                if (quantity <= 0) {
                    quantity = 0;
                    speechText.setText("Haha. Real funny.");
                    speechPane.setVisible(true);
                } else {
                    speechPane.setVisible(false);
                }
            } catch (NumberFormatException e) {
                quantity = 0;
                speechText.setText("Haha. Real funny.");
                speechPane.setVisible(true);
            }
        } else {
            speechPane.setVisible(false);
        }

        if(quantity == 0) {
            speechText.setText("How many units am I buying?");
            speechPane.setVisible(true);
            return;
        }

        if (quantity > 0 && totalCost <= bankBalance) {
            if (sweetTeaStock+quantity <= totalSweetTeaStock) {
                sweetTeaStock += quantity;
                bankBalance -= 1;
                bankAmt.setText("Bank: $" + String.format("%.2f", bankBalance));
                sweetTeaStockLabel.setText("Current Stock: " + sweetTeaStock);
                speechPane.setVisible(false);
            } else {
                speechText.setText("We can only have " + totalSweetTeaStock + " of this item max.");
                speechPane.setVisible(true);
            }
        } else {
            speechText.setText("Not enough in bank to restock this.");
            speechPane.setVisible(true);
        }
    }
}
