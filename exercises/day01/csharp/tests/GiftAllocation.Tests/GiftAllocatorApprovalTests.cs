using ApprovalTests;
using ApprovalTests.Reporters;

namespace ChristmasTown.Gifts.Tests;

[UseReporter(typeof(DiffReporter))]
public class GiftAllocatorApprovalTests
{
    [Fact]
    public void AllocationMatchesApprovedBaseline()
    {
        var allocator = new GiftAllocator();

        var report = ""; // TODO: what must this show before you'd trust it with Christmas?

        Approvals.Verify(report);
    }
}
