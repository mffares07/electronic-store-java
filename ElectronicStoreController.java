public class ElectronicStoreController {

    private ElectronicStore store;
    private Cart cart;
    private ElectronicStoreView view;

    private int selectedStockIndex;

    public ElectronicStoreController(ElectronicStore store, Cart cart, ElectronicStoreView view) {
        this.store = store;
        this.cart = cart;
        this.view = view;
        selectedStockIndex = 0;
    }

    public void start() {
        boolean running = true;

        while (running) {
            fixSelectedStockIndex();

            view.update(store, cart, selectedStockIndex);
            view.displayMenu();

            int choice = view.promptMenuChoice();

            switch (choice) {
                case 1:
                    break;

                case 2:
                    handleSelectProduct();
                    break;

                case 3:
                    handleAddSelectedProductToCart();
                    break;

                case 4:
                    handleRemoveProductFromCart();
                    break;

                case 5:
                    handleCompleteSale();
                    break;

                case 6:
                    handleResetStore();
                    break;

                case 7:
                    running = false;
                    break;
            }
        }
    }

    private void handleSelectProduct() {
        int visibleCount = store.getVisibleProductCount();

        if (visibleCount == 0) {
            view.showMessage("No products are currently in stock.");
            return;
        }

        selectedStockIndex = view.promptInt(
                "Enter product number to select (1-" + visibleCount + "): ",
                1,
                visibleCount
        ) - 1;
    }

    private void handleAddSelectedProductToCart() {
        Product selected = store.getVisibleProduct(selectedStockIndex);

        if (selected == null) {
            view.showMessage("No product is currently selected.");
            return;
        }

        if (!selected.removeOneFromStock()) {
            view.showMessage("That product is out of stock.");
            return;
        }

        cart.addProduct(selected);
        fixSelectedStockIndex();
    }

    private void handleRemoveProductFromCart() {
        if (cart.isEmpty()) {
            view.showMessage("Cart is already empty.");
            return;
        }

        int cartIndex = view.promptInt(
                "Enter cart item number to remove (1-" + cart.getItemCount() + "): ",
                1,
                cart.getItemCount()
        ) - 1;

        Product removed = cart.removeOneUnit(cartIndex);
        if (removed != null) {
            removed.addOneToStock();
        }

        fixSelectedStockIndex();
    }

    private void handleCompleteSale() {
        if (cart.isEmpty()) {
            view.showMessage("Cart is empty.");
            return;
        }

        store.completeSale(cart);
        fixSelectedStockIndex();
    }

    private void handleResetStore() {
        store = ElectronicStore.createStore();
        cart = new Cart();
        selectedStockIndex = 0;
        view.showMessage("Store has been reset.");
    }

    private void fixSelectedStockIndex() {
        int visibleCount = store.getVisibleProductCount();

        if (visibleCount == 0) {
            selectedStockIndex = 0;
            return;
        }

        if (selectedStockIndex < 0) {
            selectedStockIndex = 0;
        }

        if (selectedStockIndex >= visibleCount) {
            selectedStockIndex = visibleCount - 1;
        }
    }
}