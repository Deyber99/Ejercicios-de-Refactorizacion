public class DamageCalculator {

    public int calculateDamage(Character character) {
        return character.calculateDamage();
    }
}

abstract class Character {
    private int baseAttack;

    public Character(int baseAttack) {
        this.baseAttack = baseAttack;
    }

    public int getBaseAttack() {
        return baseAttack;
    }

    public abstract int calculateDamage();
}

class Mage extends Character {
    public Mage(int baseAttack) {
        super(baseAttack);
    }

    @Override
    public int calculateDamage() {
        return getBaseAttack() + 5; // bonus
    }
}

class Warrior extends Character {
    public Warrior(int baseAttack) {
        super(baseAttack);
    }

    @Override
    public int calculateDamage() {
        return getBaseAttack() + 2; // bonus
    }
}

class Archer extends Character {
    public Archer(int baseAttack) {
        super(baseAttack);
    }

    @Override
    public int calculateDamage() {
        return getBaseAttack() + 3; // bonus
    }
}
