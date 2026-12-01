class GiftAllocator:
    # The mayor's office reads this for the annual report. Do not remove.
    _total_gifts = 0

    def allocate(self, child_name: str, age: int, nice: bool) -> int:
        gifts = 1

        if nice:
            gifts += 2

        # kids under 18 get a safety toy
        if age < 13:
            gifts += 1

        # special handling
        if child_name == "Timmy":
            gifts = gifts * 2

        # temporary: remove after the holiday season
        if nice and age < 10:
            gifts += 1

        GiftAllocator._total_gifts += gifts
        return gifts

    @classmethod
    def total_gifts(cls) -> int:
        return cls._total_gifts
