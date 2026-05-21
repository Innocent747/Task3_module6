package com.example.task3module6.presentation.viewmodel;

import com.example.task3module6.domain.usecase.GetTokenFlowUseCase;
import com.example.task3module6.domain.usecase.LoginUseCase;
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
public final class LoginViewModel_Factory implements Factory<LoginViewModel> {
  private final Provider<LoginUseCase> loginUseCaseProvider;

  private final Provider<GetTokenFlowUseCase> getTokenFlowUseCaseProvider;

  public LoginViewModel_Factory(Provider<LoginUseCase> loginUseCaseProvider,
      Provider<GetTokenFlowUseCase> getTokenFlowUseCaseProvider) {
    this.loginUseCaseProvider = loginUseCaseProvider;
    this.getTokenFlowUseCaseProvider = getTokenFlowUseCaseProvider;
  }

  @Override
  public LoginViewModel get() {
    return newInstance(loginUseCaseProvider.get(), getTokenFlowUseCaseProvider.get());
  }

  public static LoginViewModel_Factory create(
      javax.inject.Provider<LoginUseCase> loginUseCaseProvider,
      javax.inject.Provider<GetTokenFlowUseCase> getTokenFlowUseCaseProvider) {
    return new LoginViewModel_Factory(Providers.asDaggerProvider(loginUseCaseProvider), Providers.asDaggerProvider(getTokenFlowUseCaseProvider));
  }

  public static LoginViewModel_Factory create(Provider<LoginUseCase> loginUseCaseProvider,
      Provider<GetTokenFlowUseCase> getTokenFlowUseCaseProvider) {
    return new LoginViewModel_Factory(loginUseCaseProvider, getTokenFlowUseCaseProvider);
  }

  public static LoginViewModel newInstance(LoginUseCase loginUseCase,
      GetTokenFlowUseCase getTokenFlowUseCase) {
    return new LoginViewModel(loginUseCase, getTokenFlowUseCase);
  }
}
