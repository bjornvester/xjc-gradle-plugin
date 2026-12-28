package com.github.bjornvester.xjc

import org.gradle.api.Project
import org.gradle.testfixtures.ProjectBuilder
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertNull
import org.junit.jupiter.api.Test

class MaxHeapSizeTest {
    private val project = ProjectBuilder.builder().build().also { it.plugins.apply(XjcPlugin::class.java) }
    private val extension = project.extensions.getByType(XjcExtension::class.java)

    @Test
    fun isNotSetByDefault() {
        assertNull(project.maxHeapSizeOf("xjc"))
    }

    @Test
    fun isPassedToTheDefaultTask() {
        extension.maxHeapSize.set("2g")

        assertEquals("2g", project.maxHeapSizeOf("xjc"))
    }

    @Test
    fun groupsInheritAndOverrideIt() {
        extension.maxHeapSize.set("2g")
        extension.groups.register("inherits")
        extension.groups.register("overrides") { maxHeapSize.set("3g") }

        assertEquals("2g", project.maxHeapSizeOf("xjcInherits"))
        assertEquals("3g", project.maxHeapSizeOf("xjcOverrides"))
    }

    private fun Project.maxHeapSizeOf(taskName: String) = (tasks.getByName(taskName) as XjcTask).maxHeapSize.orNull
}
