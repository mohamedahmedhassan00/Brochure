package mo.study.brochures.data.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mo.study.brochures.data.repository.BrochureRepository
import mo.study.brochures.data.repository.DefaultBrochureRepository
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
