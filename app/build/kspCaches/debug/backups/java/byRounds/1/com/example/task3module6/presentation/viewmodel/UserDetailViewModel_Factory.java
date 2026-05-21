package com.example.task3module6.presentation.viewmodel;

import androidx.lifecycle.SavedStateHandle;
import com.example.task3module6.domain.usecase.GetUserByIdUseCase;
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
public final class UserDetailViewModel_Factory implements Factory<UserDetailViewModel> {
  private final Provider<GetUserByIdUseCase> getUserByIdUseCaseProvider;

  private final Provider<LogoutUseCase> logoutUseCaseProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public UserDetailViewModel_Factory(Provider<GetUserByIdUseCase> getUserByIdUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.getUserByIdUseCaseProvider = getUserByIdUseCaseProvider;
    this.logoutUseCaseProvider = logoutUseCaseProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public UserDetailViewModel get() {
    return newInstance(getUserByIdUseCaseProvider.get(), logoutUseCaseProvider.get(), savedStateHandleProvider.get());
  }

  public static UserDetailViewModel_Factory create(
      javax.inject.Provider<GetUserByIdUseCase> getUserByIdUseCaseProvider,
      javax.inject.Provider<LogoutUseCase> logoutUseCaseProvider,
      javax.inject.Provider<SavedStateHandle> savedStateHandleProvider) {
    return new UserDetailViewModel_Factory(Providers.asDaggerProvider(getUserByIdUseCaseProvider), Providers.asDaggerProvider(logoutUseCaseProvider), Providers.asDaggerProvider(savedStateHandleProvider));
  }

  public static UserDetailViewModel_Factory create(
      Provider<GetUserByIdUseCase> getUserByIdUseCaseProvider,
      Provider<LogoutUseCase> logoutUseCaseProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new UserDetailViewModel_Factory(getUserByIdUseCaseProvider, logoutUseCaseProvider, savedStateHandleProvider);
  }

  public static UserDetailViewModel newInstance(GetUserByIdUseCase getUserByIdUseCase,
      LogoutUseCase logoutUseCase, SavedStateHandle savedStateHandle) {
    return new UserDetailViewModel(getUserByIdUseCase, logoutUseCase, savedStateHandle);
  }
}
