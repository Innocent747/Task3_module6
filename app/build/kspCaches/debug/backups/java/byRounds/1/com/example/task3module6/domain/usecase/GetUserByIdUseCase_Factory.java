package com.example.task3module6.domain.usecase;

import com.example.task3module6.domain.repository.AuthRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast",
    "deprecation",
    "nullness:initialization.field.uninitialized"
})
public final class GetUserByIdUseCase_Factory implements Factory<GetUserByIdUseCase> {
  private final Provider<AuthRepository> repoProvider;

  public GetUserByIdUseCase_Factory(Provider<AuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetUserByIdUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetUserByIdUseCase_Factory create(
      javax.inject.Provider<AuthRepository> repoProvider) {
    return new GetUserByIdUseCase_Factory(Providers.asDaggerProvider(repoProvider));
  }

  public static GetUserByIdUseCase_Factory create(Provider<AuthRepository> repoProvider) {
    return new GetUserByIdUseCase_Factory(repoProvider);
  }

  public static GetUserByIdUseCase newInstance(AuthRepository repo) {
    return new GetUserByIdUseCase(repo);
  }
}
