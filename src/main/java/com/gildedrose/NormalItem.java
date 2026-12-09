package com.gildedrose;

class NormalItem extends ShelfItem {
    NormalItem(Item item) { super(item); }
    protected void updateQuality() { decreaseQuality(hasPassedSellByDate() ? 2 : 1); }
}