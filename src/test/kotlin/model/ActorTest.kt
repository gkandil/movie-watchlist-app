package model

import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNotEquals
import org.junit.jupiter.api.Test

class ActorTest {
    @Test
    fun `uses default values and exposes properties through components`() {
        val actor = Actor()

        assertEquals(0, actor.id)
        assertEquals("", actor.name)
        assertEquals("", actor.dateOfBirth)
        assertEquals(0, actor.component1())
        assertEquals("", actor.component2())
        assertEquals("", actor.component3())
    }

    @Test
    fun `renders actor details`() {
        val actor = Actor(1, "Amy Adams", "20-08-1974")

        assertEquals(
            """
            ------------------------------
            | Actor ID: 1
            | Name: Amy Adams
            | Date of Birth: 20-08-1974
            ------------------------------
            """.trimIndent(),
            actor.toString(),
        )
    }

    @Test
    fun `data class copy equality and hash code use all properties`() {
        val actor = Actor(1, "Amy Adams", "20-08-1974")
        val copy = actor.copy()

        assertEquals(actor, copy)
        assertEquals(actor.hashCode(), copy.hashCode())
        assertNotEquals(actor, actor.copy(id = 2))
        assertNotEquals(actor, actor.copy(name = "Tom Cruise"))
        assertNotEquals(actor, actor.copy(dateOfBirth = "01-01-2000"))
        assertEquals(Actor(2, "Tom Cruise", "20-08-1974"), actor.copy(id = 2, name = "Tom Cruise"))
    }
}
