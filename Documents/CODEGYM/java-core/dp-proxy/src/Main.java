//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        Wizard wizard1 = new Wizard("Yamal");
        Wizard wizard2 = new Wizard("Olmo");
        Wizard wizard3 = new Wizard("Martinez");
        Wizard wizard4 = new Wizard("Garcia");
        Wizard wizard5 = new Wizard("Gavi");

        IWizardTower wizardTower = new IvoryTower();
        WizardTowerProxy wizardTowerProxy = new WizardTowerProxy(wizardTower);
        wizardTowerProxy.enter(wizard1);
        wizardTowerProxy.enter(wizard2);
        wizardTowerProxy.enter(wizard3);
        wizardTowerProxy.enter(wizard4);
        wizardTowerProxy.enter(wizard5);
    }
}