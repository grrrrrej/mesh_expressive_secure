package ru.mesh.expressive.data.remote

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GitHubUrlValidatorTest {

    @Test
    fun `allows HTTPS GitHub hosts`() {
        assertTrue(GitHubUrlValidator.isAllowed("https://github.com/user/repo"))
        assertTrue(GitHubUrlValidator.isAllowed("https://api.github.com/repos"))
        assertTrue(GitHubUrlValidator.isAllowed("https://objects.githubusercontent.com/file"))
    }

    @Test
    fun `rejects HTTP and unrelated hosts`() {
        assertFalse(GitHubUrlValidator.isAllowed("http://github.com/file"))
        assertFalse(GitHubUrlValidator.isAllowed("https://example.com/file"))
        assertFalse(GitHubUrlValidator.isAllowed("https://github.com.example.com/file"))
        assertFalse(GitHubUrlValidator.isAllowed("not-a-url"))
    }
}
