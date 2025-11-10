// Le "Decorator" abstrait. Il EST aussi un Beverage.
public abstract class CondimentDecorator extends Beverage {

    // Référence à l'objet que l'on décore
    protected Beverage beverage;

    // Le décorateur doit redéfinir getDescription()
    public abstract String getDescription();
}