package com.greenart7c3.nostrsigner.common

import com.vitorpamplona.quartz.nip01Core.relay.normalizer.NormalizedRelayUrl
import com.vitorpamplona.quartz.nip46RemoteSigner.NostrConnectURI
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class BunkerUriTest {
    private val pubKey = "a".repeat(64)

    @Test
    fun percentEncodesRelayUrlsAndSecretForStrictNip46Clients() {
        val relay1 = NormalizedRelayUrl("wss://relay.nsec.app/")
        val relay2 = NormalizedRelayUrl("ws://127.0.0.1:7777/")

        val uri = formatBunkerUri(pubKey, listOf(relay1, relay2, relay1), "sec+ret/1=2")

        assertEquals(
            "bunker://$pubKey?relay=wss%3A%2F%2Frelay.nsec.app%2F&relay=ws%3A%2F%2F127.0.0.1%3A7777%2F&secret=sec%2Bret%2F1%3D2",
            uri,
        )
        assertFalse(uri.contains("relay=wss://"))
        assertFalse(uri.contains("relay=ws://"))

        val parsed = NostrConnectURI.parseBunker(uri)
        assertNotNull(parsed)
        assertEquals(pubKey, parsed!!.remoteSignerPubKey)
        assertEquals(setOf(relay1, relay2), parsed.relays)
        assertEquals("sec+ret/1=2", parsed.secret)
    }

    @Test
    fun omitsSecretWhenNullOrEmpty() {
        val relay = NormalizedRelayUrl("wss://relay.damus.io/")

        val withoutSecret = formatBunkerUri(pubKey, listOf(relay), null)
        val withEmptySecret = formatBunkerUri(pubKey, listOf(relay), "")

        assertEquals("bunker://$pubKey?relay=wss%3A%2F%2Frelay.damus.io%2F", withoutSecret)
        assertEquals(withoutSecret, withEmptySecret)
        assertTrue(!withoutSecret.contains("secret="))
        assertNull(NostrConnectURI.parseBunker(withoutSecret)?.secret)
    }
}
