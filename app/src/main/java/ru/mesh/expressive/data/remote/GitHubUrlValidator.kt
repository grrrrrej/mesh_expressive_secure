package ru.mesh.expressive.data.remote

import okhttp3.HttpUrl.Companion.toHttpUrlOrNull

internal object GitHubUrlValidator {

    private val allowedHosts = setOf(
        "github.com",
        "api.github.com",
        "objects.githubusercontent.com",
        "release-assets.githubusercontent.com",
        "github-releases.githubusercontent.com"
    )

    fun isAllowed(url: String): Boolean {
        val parsed = url.toHttpUrlOrNull() ?: return false
        return parsed.scheme == "https" &&
            parsed.port == 443 &&
            parsed.username.isEmpty() &&
            parsed.password.isEmpty() &&
            parsed.host in allowedHosts
    }
}
