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
public final class GetTokenFlowUseCase_Factory implements Factory<GetTokenFlowUseCase> {
  private final Provider<AuthRepository> repoProvider;

  public GetTokenFlowUseCase_Factory(Provider<AuthRepository> repoProvider) {
    this.repoProvider = repoProvider;
  }

  @Override
  public GetTokenFlowUseCase get() {
    return newInstance(repoProvider.get());
  }

  public static GetTokenFlowUseCase_Factory create(
      javax.inject.Provider<AuthRepository> repoProvider) {
    return new GetTokenFlowUseCase_Factory(Providers.asDaggerProvider(repoProvider));
  }

  public static GetTokenFlowUseCase_Factory create(Provider<AuthRepository> repoProvider) {
    return new GetTokenFlowUseCase_Factory(repoProvider);
  }

  public static GetTokenFlowUseCase newInstance(AuthRepository repo) {
    return new GetTokenFlowUseCase(repo);
  }
}
