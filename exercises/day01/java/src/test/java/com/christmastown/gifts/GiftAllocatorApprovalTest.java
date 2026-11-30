package com.christmastown.gifts;

import org.approvaltests.Approvals;
import org.junit.jupiter.api.Test;

class GiftAllocatorApprovalTest {

    @Test
    void allocationMatchesApprovedBaseline() {
        GiftAllocator allocator = new GiftAllocator();

        String report = ""; // TODO: what must this show before you'd trust it with Christmas?

        Approvals.verify(report);
    }
}
