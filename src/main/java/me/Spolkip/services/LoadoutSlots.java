package me.Spolkip.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.IntPredicate;

record LoadoutSlots(int replacement, List<Integer> issued) {
    static Optional<LoadoutSlots> plan(
            int storageSize, int totalSize, IntPredicate isEmpty, IntPredicate isIssued
    ) {
        int replacement = -1;
        List<Integer> issued = new ArrayList<>();
        for (int slot = 0; slot < totalSize; slot++) {
            boolean previouslyIssued = isIssued.test(slot);
            if (previouslyIssued) {
                issued.add(slot);
            }
            if (slot < storageSize && replacement < 0 && (previouslyIssued || isEmpty.test(slot))) {
                replacement = slot;
            }
        }
        if (replacement < 0) {
            return Optional.empty();
        }
        return Optional.of(new LoadoutSlots(replacement, List.copyOf(issued)));
    }
}
