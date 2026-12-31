import com.android.build.api.dsl.ApplicationProductFlavor
import com.android.build.api.dsl.DynamicFeatureProductFlavor
import com.android.build.api.dsl.LibraryProductFlavor
import org.gradle.api.NamedDomainObjectContainer

interface BuildProductFlavor {

    val name: String

    fun appCreate(namedDomainObjectContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor
    fun libraryCreate(namedDomainObjectContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor
    fun dynamicFeatureCreate(namedDomainObjectContainer: NamedDomainObjectContainer<DynamicFeatureProductFlavor>): DynamicFeatureProductFlavor
}

object ProductFlavorDevelop : BuildProductFlavor {

    override val name = "dev"

    override fun appCreate(namedDomainObjectContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor =
        namedDomainObjectContainer.create(name) {
            applicationIdSuffix = ".dev"
            versionNameSuffix = "-dev"
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun libraryCreate(namedDomainObjectContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun dynamicFeatureCreate(namedDomainObjectContainer: NamedDomainObjectContainer<DynamicFeatureProductFlavor>): DynamicFeatureProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }
}

object ProductFlavorQA : BuildProductFlavor {

    override val name = "qa"

    override fun appCreate(namedDomainObjectContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor =
        namedDomainObjectContainer.create(name) {
            applicationIdSuffix = ".qa"
            versionNameSuffix = "-qa"
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun libraryCreate(namedDomainObjectContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun dynamicFeatureCreate(namedDomainObjectContainer: NamedDomainObjectContainer<DynamicFeatureProductFlavor>): DynamicFeatureProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }
}

object ProductFlavorProduction : BuildProductFlavor {

    override val name = "prod"

    override fun appCreate(namedDomainObjectContainer: NamedDomainObjectContainer<ApplicationProductFlavor>): ApplicationProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun libraryCreate(namedDomainObjectContainer: NamedDomainObjectContainer<LibraryProductFlavor>): LibraryProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }

    override fun dynamicFeatureCreate(namedDomainObjectContainer: NamedDomainObjectContainer<DynamicFeatureProductFlavor>): DynamicFeatureProductFlavor =
        namedDomainObjectContainer.create(name) {
            dimension = BuildProductDimensions.ENVIRONMENT
        }
}
