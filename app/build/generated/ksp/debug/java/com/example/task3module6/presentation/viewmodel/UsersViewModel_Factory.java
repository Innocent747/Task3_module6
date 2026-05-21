package com.example.task3module6.presentation.viewmodel;

import com.example.task3module6.domain.usecase.GetUsersUseCase;
import com.example.task3module6.domain.usecase.LogoutUseCase;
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
public final class UsersViewModel_Factory implements Factory<UsersViewModel> {
  private final Provider<GetUsersUseCase> getUsersUseCaseProvider;

  private final Provider<LogoutUseCase> logoutUseCaseProvider;

  public UsersViewModel_Factory(Provider<GetUsersUseCase> getUsersUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider) {
    this.getUsersUseCaseProvider = getUsersUseCaseProvider;
    this.logoutUseCaseProvider = logoutUseCaseProvider;
  }

  @Override
  public UsersViewModel get() {
    return newInstance(getUsersUseCaseProvider.get(), logoutUseCaseProvider.get());
  }

  public static UsersViewModel_Factory create(
      javax.inject.Provider<GetUsersUseCase> getUsersUseCaseProvider,
      javax.inject.Provider<LogoutUseCase> logoutUseCaseProvider) {
    return new UsersViewModel_Factory(Providers.asDaggerProvider(getUsersUseCaseProvider), Providers.asDaggerProvider(logoutUseCaseProvider));
  }

  public static UsersViewModel_Factory create(Provider<GetUsersUseCase> getUsersUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider) {
    return new UsersViewModel_Factory(getUsersUseCaseProvider, logoutUseCaseProvider);
  }

  public static UsersViewModel newInstance(GetUsersUseCase getUsersUseCase,
      LogoutUseCase logoutUseCase) {
    return new UsersViewModel(getUsersUseCase, logoutUseCase);
  }
}
