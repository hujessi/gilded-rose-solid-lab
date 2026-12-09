package com.gildedrose;

abstract class ShelfItem {
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS = "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED = "Conjured";

    protected static final int MIN_QUALITY = 0;
    protected static final int MAX_QUALITY = 50;

    protected final Item item; // the goblin's Item, untouched, inside

    ShelfItem(Item item) {
        this.item = item;
    }

    // the only place that looks at the name to pick the class
    static ShelfItem of(Item item) {
        if (item.name.equals(SULFURAS)) {
            return new LegendaryItem(item);
        }
        if (item.name.equals(AGED_BRIE)) {
            return new AgedBrie(item);
        }
        if (item.name.equals(BACKSTAGE_PASS)) {
            return new BackstagePass(item);
        }
        if (item.name.startsWith(CONJURED)) {
            return new ConjuredItem(item);
        }
        return new NormalItem(item);
    }

    void endOfDay() {
        updateQuality();
        item.sellIn = item.sellIn - 1;
    }

    protected abstract void updateQuality(); // each kind of item fills this in

    protected boolean hasPassedSellByDate() {
        return item.sellIn <= 0;
    }

    protected void increaseQuality(int amount) {
        item.quality = Math.min(MAX_QUALITY, item.quality + amount);
    }

    protected void decreaseQuality(int amount) {
        item.quality = Math.max(MIN_QUALITY, item.quality - amount);
    }
}