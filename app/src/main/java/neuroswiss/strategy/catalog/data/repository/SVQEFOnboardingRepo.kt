package neuroswiss.strategy.catalog.data.repository

import neuroswiss.strategy.catalog.data.datastore.SVQEFOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class SVQEFOnboardingRepo(
    private val svqefOnboardingStoreManager: SVQEFOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return svqefOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            svqefOnboardingStoreManager.setOnboardedState(state)
        }
    }
}