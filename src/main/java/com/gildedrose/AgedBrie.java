package com.gildedrose;

class AgedBrie extends ShelfItem {
    AgedBrie(Item item) { super(item); }
    protected void updateQuality() { increaseQuality(hasPassedSellByDate() ? 2 : 1); }
}
// in GildedRose, the brie branch becomes: new AgedBrie(item).updateQuality();
