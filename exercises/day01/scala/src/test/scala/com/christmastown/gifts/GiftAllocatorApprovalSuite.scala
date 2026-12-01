package com.christmastown.gifts

class GiftAllocatorApprovalSuite extends ApprovalSuite:

  test("allocation matches approved baseline") {
    val allocator = GiftAllocator()

    val report = "" // TODO: what must this show before you'd trust it with Christmas?

    verify(report)
  }
