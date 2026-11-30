/// A time of day, in minutes after midnight.
pub type Minutes = u16;

pub const fn at(hours: u16, minutes: u16) -> Minutes {
    hours * 60 + minutes
}

#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Signal {
    pub label: String,
    pub sent_at: Minutes,
    pub stamps: Vec<String>,
}

impl Signal {
    pub fn reading(label: &str, sent_at: Minutes) -> Self {
        Signal {
            label: label.to_string(),
            sent_at,
            stamps: Vec::new(),
        }
    }

    pub fn stamped(mut self, stamp: &str) -> Self {
        self.stamps.push(stamp.to_string());
        self
    }

    pub fn relabel(mut self, label: &str) -> Self {
        self.label = label.to_string();
        self
    }
}

#[derive(Debug, Clone, PartialEq, Eq)]
pub struct Delivery {
    pub landed_at: String,
    pub signed_by: String,
    pub door_code: String,
}

pub trait Node {
    fn receive(&self, signal: Signal) -> Delivery;
}
