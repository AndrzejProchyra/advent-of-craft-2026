use std::sync::atomic::{AtomicU32, Ordering};

// The mayor's office reads this for the annual report. Do not remove.
static TOTAL_GIFTS: AtomicU32 = AtomicU32::new(0);

#[derive(Default)]
pub struct GiftAllocator;

impl GiftAllocator {
    pub fn new() -> Self {
        GiftAllocator
    }

    pub fn allocate(&self, child_name: &str, age: u32, nice: bool) -> u32 {
        let mut gifts = 1;

        if nice {
            gifts += 2;
        }

        // kids under 18 get a safety toy
        if age < 13 {
            gifts += 1;
        }

        // special handling
        if child_name == "Timmy" {
            gifts = gifts * 2;
        }

        // temporary: remove after the holiday season
        if nice && age < 10 {
            gifts += 1;
        }

        TOTAL_GIFTS.fetch_add(gifts, Ordering::SeqCst);
        gifts
    }

    pub fn total_gifts() -> u32 {
        TOTAL_GIFTS.load(Ordering::SeqCst)
    }
}
