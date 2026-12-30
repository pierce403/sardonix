package com.greenart7c3.nostrsigner.ui

import com.greenart7c3.nostrsigner.data.AccountRepository
import com.greenart7c3.nostrsigner.data.RelayClient
import com.greenart7c3.nostrsigner.database.ApplicationDao
import com.greenart7c3.nostrsigner.database.ApplicationDaos
import com.greenart7c3.nostrsigner.database.ApplicationEntity
import com.greenart7c3.nostrsigner.database.ApplicationWithPermissions
import com.greenart7c3.nostrsigner.models.Account
import com.vitorpamplona.quartz.nip01Core.relay.normalizer.NormalizedRelayUrl
import com.vitorpamplona.quartz.nip46RemoteSigner.NostrConnectURI
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

class NewBunkerViewModelTest {
    @Test
    fun prepareUriPercentEncodesRelaysWithQuartzBuildBunker() = runTest {
        val accountHex = "a".repeat(64)
        val accountNpub = "npub1test"
        val secret = "sec-123"
        val relays = listOf(
            NormalizedRelayUrl("wss://relay.nsec.app/"),
            NormalizedRelayUrl("wss://relay.damus.io/"),
        )
        val application = ApplicationEntity(
            key = secret,
            name = "White Noise",
            relays = relays,
            url = "",
            icon = "",
            description = "",
            pubKey = accountHex,
            isConnected = false,
            secret = secret,
            useSecret = true,
            signPolicy = 0,
            closeApplication = true,
            deleteAfter = 0L,
            lastUsed = 0L,
            localKey = "",
        )
        val applicationDao = mockk<ApplicationDao>()
        coEvery { applicationDao.getByKey(secret) } returns ApplicationWithPermissions(application, mutableListOf())
        val daos = mockk<ApplicationDaos>()
        every { daos.applicationDao } returns applicationDao
        val accountRepository = mockk<AccountRepository>()
        every { accountRepository.daos(accountNpub) } returns daos
        val relayClient = mockk<RelayClient>(relaxed = true)
        val account = mockk<Account>()
        every { account.npub } returns accountNpub
        every { account.hexKey } returns accountHex

        val viewModel = NewBunkerViewModel(accountRepository, relayClient)
        val uri = viewModel.prepareUri(account, secret)

        assertEquals(
            "bunker://$accountHex?relay=wss%3A%2F%2Frelay.nsec.app%2F&relay=wss%3A%2F%2Frelay.damus.io%2F&secret=$secret",
            uri,
        )
        assertFalse(uri.contains("relay=wss://"))
        val parsed = NostrConnectURI.parseBunker(uri)
        assertEquals(relays.toSet(), parsed?.relays)
        assertEquals(secret, parsed?.secret)
    }
}
