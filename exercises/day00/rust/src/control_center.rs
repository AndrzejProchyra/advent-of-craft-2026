use crate::signal::{Delivery, Node, Signal};

/// Santa's control center: the status board in the workshop barn.
pub struct ControlCenter;

impl Node for ControlCenter {
    fn receive(&self, signal: Signal) -> Delivery {
        let stamped = signal.stamped("MEG");
        Delivery {
            landed_at: "barn".to_string(),
            signed_by: "Santa's Workshop".to_string(),
            door_code: stamped.stamps.concat(),
        }
    }
}
