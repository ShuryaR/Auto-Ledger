package app.onebook.autoledger

import app.onebook.autoledger.core.AccountType
import app.onebook.autoledger.core.Direction
import app.onebook.autoledger.core.PendingTxn
import app.onebook.autoledger.core.TxnKind
import app.onebook.autoledger.inbox.InboxFilter
import app.onebook.autoledger.inbox.InboxFilters
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class InboxSinceFilterTest {
    private fun txn(id: String, on: String) = PendingTxn(
        id = id,
        kind = TxnKind.CARD_SPEND,
        direction = Direction.OUT,
        amountMinor = 10000L,
        currency = "INR",
        occurredOn = on,
        accountType = AccountType.CARD,
        accountLast4 = "3455",
        merchant = "Facebook",
        sender = "IDFCFB",
        receivedAt = 1L,
        rawHash = id,
    )

    private val items = listOf(txn("a", "2026-07-30"), txn("b", "2026-08-01"), txn("c", "2026-11-28"))

    @Test
    fun cutoffIsTodayMinusDays() {
        assertEquals("2026-08-01", InboxFilters.sinceCutoff(120, "2026-11-29"))
        assertNull(InboxFilters.sinceCutoff(null, "2026-11-29"))
    }

    @Test
    fun sinceDaysHidesOlderItems() {
        val shown = InboxFilters.filterPending(items, InboxFilter(sinceDays = 120), "2026-11-29")
        assertEquals(listOf("b", "c"), shown.map { it.id })
    }

    @Test
    fun noSinceDaysShowsEverythingAndIsNotCountedAsActive() {
        assertEquals(3, InboxFilters.filterPending(items, InboxFilter(), "2026-11-29").size)
        assertEquals(0, InboxFilters.activeInboxFilterCount(InboxFilter()))
        assertEquals(1, InboxFilters.activeInboxFilterCount(InboxFilter(sinceDays = 30)))
    }
}
