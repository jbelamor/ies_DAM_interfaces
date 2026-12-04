module ies.leonardo.intranet_segismundo {
    requires javafx.controls;
    requires javafx.fxml;

    opens ies.leonardo.intranet_segismundo to javafx.fxml;
    opens ies.leonardo.intranet_segismundo.controller to javafx.fxml;
    
    exports ies.leonardo.intranet_segismundo;
}
