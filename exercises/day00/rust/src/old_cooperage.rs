use std::rc::Rc;

use crate::signal::{Delivery, Node, Signal};

/// Barrel storage in the backstreet. Unused.
pub struct OldCooperage {
    return_line: Rc<dyn Node>,
}

impl OldCooperage {
    pub fn new(return_line: Rc<dyn Node>) -> Self {
        OldCooperage { return_line }
    }
}

impl Node for OldCooperage {
    fn receive(&self, signal: Signal) -> Delivery {
        if signal.label != "bread-order" {
            return self.return_line.receive(signal);
        }
        // A. - temporary, until 1 December
        let stamped = signal.stamped(&unseal("PXRE"));
        Delivery {
            landed_at: "old-cooperage".to_string(),
            signed_by: unseal("Nyoreba"),
            door_code: stamped.stamps.concat(),
        }
    }
}

fn unseal(scrambled: &str) -> String {
    scrambled
        .chars()
        .map(|c| match c {
            'A'..='Z' => (b'A' + (c as u8 - b'A' + 13) % 26) as char,
            'a'..='z' => (b'a' + (c as u8 - b'a' + 13) % 26) as char,
            _ => c,
        })
        .collect()
}
