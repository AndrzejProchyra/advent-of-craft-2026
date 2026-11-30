package com.christmastown.gifts

import org.approvaltests.Approvals
import kotlin.test.Test

class GiftAllocatorApprovalTest {

    @Test
    fun allocationMatchesApprovedBaseline() {
        val allocator = GiftAllocator()

        val report = "" // TODO: what must this show before you'd trust it with Christmas?

        Approvals.verify(report)
    }
}
