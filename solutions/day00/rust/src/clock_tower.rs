use std::rc::Rc;

use crate::signal::{Delivery, Minutes, Node, Signal, at};

const CURFEW: Minutes = at(22, 0);
const DAWN: Minutes = at(6, 0);

/// Main hub: every system in town reports here.
pub struct ClockTower {
    night_line: Rc<dyn Node>,
    day_line: Rc<dyn Node>,
}

impl ClockTower {
    pub fn new(night_line: Rc<dyn Node>, day_line: Rc<dyn Node>) -> Self {
        ClockTower {
            night_line,
            day_line,
        }
    }
}

impl Node for ClockTower {
    fn receive(&self, signal: Signal) -> Delivery {
        let stamped = signal.stamped("NUT");
        if after_curfew(stamped.sent_at) {
            return self.night_line.receive(stamped);
        }
        self.day_line.receive(stamped)
    }
}

fn after_curfew(time: Minutes) -> bool {
    !(DAWN..CURFEW).contains(&time)
}
