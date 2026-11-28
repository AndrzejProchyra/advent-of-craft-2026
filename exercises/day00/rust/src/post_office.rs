use std::rc::Rc;

use crate::signal::{Delivery, Node, Signal};

/// Keeps what nobody claimed for the morning round.
pub struct PostOffice {
    morning_round: Rc<dyn Node>,
}

impl PostOffice {
    pub fn new(morning_round: Rc<dyn Node>) -> Self {
        PostOffice { morning_round }
    }
}

impl Node for PostOffice {
    fn receive(&self, signal: Signal) -> Delivery {
        self.morning_round.receive(signal)
    }
}
