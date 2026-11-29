package app.onebook.autoledger

import app.onebook.autoledger.core.ActionChoice
import app.onebook.autoledger.core.ActionType
import app.onebook.autoledger.core.PartialSuggestionChoice
import app.onebook.autoledger.inbox.InboxModelBuilder
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class QuickChoiceTest {
    @Test
    fun expenseSuggestionWithAccountIsReadyToApply() {
        val s = PartialSuggestionChoice(type = ActionType.EXPENSE, expenseAccount = "Marketing Expenses - ZP")
        assertEquals(ActionChoice.Expense("Marketing Expenses - ZP", null), InboxModelBuilder.quickChoiceOf(s))
    }

    @Test
    fun expenseSuggestionWithoutAccountNeedsManualChoice() {
        assertNull(InboxModelBuilder.quickChoiceOf(PartialSuggestionChoice(type = ActionType.EXPENSE)))
    }

    @Test
    fun personalAndIgnoreAreNeverOneTap() {
        assertNull(InboxModelBuilder.quickChoiceOf(PartialSuggestionChoice(type = ActionType.PERSONAL)))
        assertNull(InboxModelBuilder.quickChoiceOf(PartialSuggestionChoice(type = ActionType.IGNORE)))
    }
}
