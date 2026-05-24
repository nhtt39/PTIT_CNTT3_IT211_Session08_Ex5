package btvn.it211_ss8_ex5.exception;
public class MarketClosedException extends RuntimeException {
    public MarketClosedException(String message) { super(message); }
}