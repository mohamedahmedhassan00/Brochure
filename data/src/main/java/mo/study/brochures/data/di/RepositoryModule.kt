package mo.study.brochures.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mo.study.brochures.data.brochure.repository.DefaultBrochureRepository
import mo.study.brochures.domain.brochures.repository.BrochureRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindBrochureRepository(
        impl: DefaultBrochureRepository
    ): BrochureRepository
}
