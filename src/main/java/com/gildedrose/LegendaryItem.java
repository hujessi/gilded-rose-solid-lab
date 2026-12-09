package com.gildedrose;

class LegendaryItem extends ShelfItem {
    LegendaryItem(Item item) { super(item); }
    @Override void endOfDay() { }            // Sulfuras never changes, not even sellIn
    protected void updateQuality() { }
}