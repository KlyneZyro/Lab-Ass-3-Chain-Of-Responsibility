class Peso20Dispenser implements DispenseChain {
    private DispenseChain chain;

    @Override
    public void setNextChain(DispenseChain nextChain) {
        this.chain = nextChain;
    }

    @Override
    public void dispense(Currency cur) {
        if (cur.getAmount() >= 20) {
            int num = cur.getAmount() / 20;
            int remainder = cur.getAmount() % 20;
            System.out.println("Dispensing " + num + " 20 bills");
            
            // FIX: Added null check and error message for the end of the chain
            if (remainder != 0) {
                if (this.chain != null) {
                    this.chain.dispense(new Currency(remainder));
                } else {
                    System.out.println("Error: Cannot dispense the remaining amount of " + remainder);
                }
            }
        } else {
            // FIX: Added null check and error message
            if (this.chain != null) {
                this.chain.dispense(cur);
            } else {
                System.out.println("Error: Cannot dispense the amount of " + cur.getAmount());
            }
        }
    }
}