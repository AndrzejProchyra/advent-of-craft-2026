import { verify } from "approvals/lib/Providers/Jest/JestApprovals";
import { GiftAllocator } from "../src/giftAllocator.ts";

test("allocation matches approved baseline", () => {
  const allocator = new GiftAllocator();

  const report = ""; // TODO: what must this show before you'd trust it with Christmas?

  verify(report);
});
