package gbcorp.c000.folioscout.pro.data.repository

import gbcorp.c000.folioscout.pro.data.datastore.FLSCTOnboardingPrefs
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext

class FLSCTOnboardingRepo(
    private val hjvllOnboardingStoreManager: FLSCTOnboardingPrefs,
    private val coroutineDispatcher: CoroutineDispatcher,
) {

    fun observeOnboardingState(): Flow<Boolean?> {
        return hjvllOnboardingStoreManager.onboardedStateFlow
    }

    suspend fun setOnboardingState(state: Boolean) {
        withContext(coroutineDispatcher) {
            hjvllOnboardingStoreManager.setOnboardedState(state)
        }
    }
}