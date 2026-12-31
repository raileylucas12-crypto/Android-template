/**
 * Build type definition
 */
interface BuildType {

    companion object {
        const val DEBUG = "debug"
        const val RELEASE = "release"
    }

    val enableMinify: Boolean
    val enableUnitTestCoverage: Boolean
    val enableAndroidTestCoverage: Boolean
}

object BuildTypeDebug : BuildType {

    const val APPLICATION_ID_SUFFIX = ".debug"
    const val VERSION_NAME_SUFFIX = "-DEBUG"

    override val enableMinify = false
    override val enableUnitTestCoverage = true
    override val enableAndroidTestCoverage = true
}

object BuildTypeRelease : BuildType {
    override val enableMinify = true
    override val enableUnitTestCoverage = false
    override val enableAndroidTestCoverage = false
}
