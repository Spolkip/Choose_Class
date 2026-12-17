package me.Spolkip.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.Test;

class LoadoutSlotsTest {
    @Test
    void fullStorageWithNoIssuedSlotRejectsWithoutPlan() {
        assertTrue(LoadoutSlots.plan(3, 5, slot -> slot >= 3, slot -> slot == 4).isEmpty());
    }

    @Test
    void fullStorageCanReuseOwnedItemSlotAndClearOwnedOffHand() {
        var plan = LoadoutSlots.plan(3, 5, slot -> false, Set.of(1, 4)::contains).orElseThrow();
        assertEquals(1, plan.replacement());
        assertEquals(List.of(1, 4), plan.issued());
    }

    @Test
    void emptyStorageSlotLeavesUnmarkedSlotsAlone() {
        var plan = LoadoutSlots.plan(3, 5, slot -> slot == 2, slot -> false).orElseThrow();
        assertEquals(2, plan.replacement());
        assertTrue(plan.issued().isEmpty());
    }
}
