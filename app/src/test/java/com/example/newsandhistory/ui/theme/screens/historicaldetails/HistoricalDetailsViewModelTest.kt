package com.example.newsandhistory.ui.theme.screens.historicaldetails

import app.cash.turbine.test
import com.example.newsandhistory.dataclasses.LocItem
import com.example.newsandhistory.repositories.HistoricalRepository
import com.example.newsandhistory.util.MainDispatcherRule
import com.google.common.truth.Truth.assertThat
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

class HistoricalDetailsViewModelTest {

    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val repository = mockk<HistoricalRepository>()

    @Test
    fun `init fetches item and updates state to Success when item exists`() = runTest {
        // Given
        val url = "https://example.com/item"
        val item = LocItem(
            itemUrl = url,
            id = "1",
            title = "Test Item",
            imageUrls = emptyList(),
            description = emptyList(),
            subjects = emptyList(),
            date = "2024"
        )
        coEvery { repository.getItemByUrl(url) } returns item

        // When
        val viewModel = HistoricalDetailsViewModel(url, repository)

        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(HistoricalDetailsState.Success::class.java)
            assertThat((state as HistoricalDetailsState.Success).item).isEqualTo(item)
            cancelAndIgnoreRemainingEvents()
        }
        assertThat(viewModel.historyItem).isEqualTo(item)
    }

    @Test
    fun `init updates state to Error when item does not exist`() = runTest {
        // Given
        val url = "https://example.com/item"
        coEvery { repository.getItemByUrl(url) } returns null

        // When
        val viewModel = HistoricalDetailsViewModel(url, repository)

        // Then
        viewModel.uiState.test {
            val state = awaitItem()
            assertThat(state).isInstanceOf(HistoricalDetailsState.Error::class.java)
            assertThat((state as HistoricalDetailsState.Error).error.message).isEqualTo("Item not found")
            cancelAndIgnoreRemainingEvents()
        }
        assertThat(viewModel.historyItem).isNull()
    }
}
