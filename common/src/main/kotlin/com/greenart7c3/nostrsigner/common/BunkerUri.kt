package com.greenart7c3.nostrsigner.common

import com.vitorpamplona.quartz.nip01Core.relay.normalizer.NormalizedRelayUrl
import com.vitorpamplona.quartz.nip46RemoteSigner.NostrConnectURI

fun formatBunkerUri(
    signerPubKey: String,
    relays: Collection<NormalizedRelayUrl>,
    secret: String? = null,
): String = NostrConnectURI.buildBunker(
    remoteSignerPubKey = signerPubKey,
    relays = relays.distinct(),
    secret = secret?.takeIf { it.isNotEmpty() },
)
