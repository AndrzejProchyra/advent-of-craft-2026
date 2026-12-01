use gift_allocation::GiftAllocator;

#[test]
fn allocation_matches_approved_baseline() {
    let allocator = GiftAllocator::new();

    let report = ""; // TODO: what must this show before you'd trust it with Christmas?

    insta::assert_snapshot!(report);
}
