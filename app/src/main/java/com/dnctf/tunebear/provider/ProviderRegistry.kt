package com.dnctf.tunebear.provider

class ProviderRegistry {
    private val providers = linkedMapOf<String, MusicProvider>()

    @Synchronized
    fun register(provider: MusicProvider) {
        require(provider.id.isNotBlank()) { "Provider id must not be blank" }
        require(!providers.containsKey(provider.id)) { "Provider already registered: ${provider.id}" }
        providers[provider.id] = provider
    }

    @Synchronized
    fun get(providerId: String): MusicProvider? = providers[providerId]

    @Synchronized
    fun all(): List<MusicProvider> = providers.values.toList()

    @Synchronized
    fun remove(providerId: String): MusicProvider? = providers.remove(providerId)
}
