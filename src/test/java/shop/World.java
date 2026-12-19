package shop;

public class World {
    private Cart cart = new Cart();
    private Exception lastError;

    public Cart getCart() {
        return cart;
    }

    public void resetCart() {
        this.cart = new Cart();
        this.lastError = null;
    }

    public Exception getLastError() {
        return lastError;
    }

    public void setLastError(Exception lastError) {
        this.lastError = lastError;
    }
}