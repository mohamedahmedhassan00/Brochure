package mo.study.brochures.domain.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import mo.study.brochures.domain.brochures.repository.BrochureRepository
import mo.study.brochures.domain.brochures.usecase.GetBrochuresUseCase
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    @Provides
    @Singleton
    fun provideGetBrochuresUseCase(
        repository: BrochureRepository
    ): GetBrochuresUseCase = GetBrochuresUseCase(repository)
}
