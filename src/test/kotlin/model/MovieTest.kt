package model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertFalse
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class MovieTest {
    @Test
    fun `uses default values and exposes properties through components`() {
        val movie = Movie()

        assertEquals(0, movie.id)
        assertEquals("", movie.title)
        assertEquals("", movie.genre)
        assertEquals(null, movie.releaseYear)
        assertEquals(0.0, movie.duration)
        assertFalse(movie.finished)
        assertEquals(0, movie.component1())
        assertEquals("", movie.component2())
        assertEquals("", movie.component3())
        assertEquals(null, movie.component4())
        assertEquals(0.0, movie.component5())
        assertFalse(movie.component6())
    }

    @Test
    fun `renders watched and to watch movies`() {
        val movie = Movie(1, "Arrival", "Sci-Fi", 2016, 1.5)

        assertEquals(
            """
            ------------------------------
            | Movie ID: 1
            | Title: Arrival
            | Genre: Sci-Fi
            | Release Year: 2016
            | Duration: 1.5 Hours
            | Status: To Watch
            ------------------------------
            """.trimIndent(),
            movie.toString(),
        )

        movie.finished = true
        assertTrue(movie.toString().contains("| Status: Watched"))
    }

    @Test
    fun `data class copy equality and hash code use all properties`() {
        val movie = Movie(1, "Arrival", "Sci-Fi", 2016, 1.5, true)
        val copy = movie.copy()

        assertEquals(movie, copy)
        assertEquals(movie.hashCode(), copy.hashCode())
        assertNotEquals(movie, movie.copy(id = 2))
        assertNotEquals(movie, movie.copy(title = "Dune"))
        assertNotEquals(movie, movie.copy(genre = "Drama"))
        assertNotEquals(movie, movie.copy(releaseYear = 2024))
        assertNotEquals(movie, movie.copy(duration = 2.0))
        assertNotEquals(movie, movie.copy(finished = false))
        assertEquals(
            Movie(2, "Dune", "Sci-Fi", 2016, 1.5, true),
            movie.copy(id = 2, title = "Dune"),
        )
    }
}
