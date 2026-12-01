from approvaltests import verify

from gift_allocation.gift_allocator import GiftAllocator


def test_allocation_matches_approved_baseline():
    allocator = GiftAllocator()

    report = ""  # TODO: what must this show before you'd trust it with Christmas?

    verify(report)
