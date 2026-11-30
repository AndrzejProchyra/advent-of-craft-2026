use std::rc::Rc;

use crate::bakery::Bakery;
use crate::clock_tower::ClockTower;
use crate::control_center::ControlCenter;
use crate::old_cooperage::OldCooperage;
use crate::post_office::PostOffice;
use crate::signal::{Delivery, Minutes, at};
use crate::water_pumps::WaterPumps;

fn wire() -> WaterPumps {
    let barn = Rc::new(ControlCenter);
    let post_office = Rc::new(PostOffice::new(barn.clone()));
    let cooperage = Rc::new(OldCooperage::new(barn.clone()));
    let bakery = Rc::new(Bakery::new(cooperage, post_office));
    let clock_tower = Rc::new(ClockTower::new(bakery, barn));
    WaterPumps::new(clock_tower)
}

fn parse(time: &str) -> Minutes {
    let parsed = time
        .split_once(':')
        .filter(|(h, m)| h.len() == 2 && m.len() == 2)
        .and_then(|(h, m)| Some((h.parse::<u16>().ok()?, m.parse::<u16>().ok()?)))
        .filter(|&(h, m)| h < 24 && m < 60);
    match parsed {
        Some((hours, minutes)) => at(hours, minutes),
        None => panic!("A signal needs a time like 14:00, got \"{time}\""),
    }
}

/// Sends a water level reading from the pumps at the given time ("HH:mm") and tells where it ended up.
pub fn send(time: &str) -> Delivery {
    wire().report(parse(time))
}
