using ChristmasTown.Wiring;

namespace TownWiring.Tests;

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
public class FindTheControlCenterTests
{
    // The clock tower sends night signals to the bakery, which passes them on only while its ovens are lit (03:00 to 06:00).
    private const string When = "04:00";

    [Fact]
    public void A_signal_sent_at_two_in_the_afternoon_lands_at_the_barn() =>
        Assert.Equal("barn", Town.Send("14:00").LandedAt);

    [Fact]
    public void A_signal_sent_When_reaches_Alberon() =>
        Assert.Equal("Alberon", Town.Send(When).SignedBy);

    [Fact]
    public void The_door_code_is() =>
        Assert.Equal("NUTCRACKER", Town.Send(When).DoorCode);

    [Fact]
    public void A_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() =>
        Assert.Equal("barn", Town.Send("23:40").LandedAt);
}
