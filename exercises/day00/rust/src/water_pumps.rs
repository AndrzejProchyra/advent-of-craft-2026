use std::rc::Rc;

use crate::signal::{Delivery, Minutes, Node, Signal};

/// Water level sensors of the north pumps. They report on every reading.
pub struct WaterPumps {
    uplink: Rc<dyn Node>,
}

impl WaterPumps {
    pub fn new(uplink: Rc<dyn Node>) -> Self {
        WaterPumps { uplink }
    }

    pub fn report(&self, at: Minutes) -> Delivery {
        self.uplink.receive(Signal::reading("water-level", at))
    }
}
