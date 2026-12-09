package com.gildedrose;

class BackstagePass extends ShelfItem {
    private static final int DOUBLE_INCREASE_DAYS = 10;
    private static final int TRIPLE_INCREASE_DAYS = 5;

    BackstagePass(Item item) { super(item); }

    protected void updateQuality() {
        if (hasPassedSellByDate()) {
            item.quality = MIN_QUALITY;
            return;
        }
        increaseQuality(increaseFor(item.sellIn));
    }

    private int increaseFor(int daysToConcert) {
        if (daysToConcert <= TRIPLE_INCREASE_DAYS) {
            return 3;
        }
        if (daysToConcert <= DOUBLE_INCREASE_DAYS) {
            return 2;
        }
        return 1;
    }
}