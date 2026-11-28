use std::rc::Rc;

use crate::signal::{Delivery, Minutes, Node, Signal, at};

const OVENS_LIT: Minutes = at(3, 0);
const FIRST_LOAVES: Minutes = at(6, 0);

/// Night relay. Improved last winter: the bakery's line is cheaper than the post office's.
pub struct Bakery {
    delivery: Rc<dyn Node>,
    fallback: Rc<dyn Node>,
}

impl Bakery {
    pub fn new(delivery: Rc<dyn Node>, fallback: Rc<dyn Node>) -> Self {
        Bakery { delivery, fallback }
    }
}

impl Node for Bakery {
    fn receive(&self, signal: Signal) -> Delivery {
        if (OVENS_LIT..FIRST_LOAVES).contains(&signal.sent_at) {
            return self
                .delivery
                .receive(signal.stamped("CRA").relabel("bread-order"));
        }
        self.fallback.receive(signal)
    }
}
