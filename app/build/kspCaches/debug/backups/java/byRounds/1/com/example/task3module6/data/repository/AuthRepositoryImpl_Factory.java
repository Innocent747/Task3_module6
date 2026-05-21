package com.example.task3module6.data.repository;

import com.example.task3module6.data.local.TokenDataStore;
import com.example.task3module6.data.remote.api.DummyJsonApi;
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
public final class AuthRepositoryImpl_Factory implements Factory<AuthRepositoryImpl> {
  private final Provider<DummyJsonApi> apiProvider;

  private final Provider<TokenDataStore> tokenDataStoreProvider;

  public AuthRepositoryImpl_Factory(Provider<DummyJsonApi> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    this.apiProvider = apiProvider;
    this.tokenDataStoreProvider = tokenDataStoreProvider;
  }

  @Override
  public AuthRepositoryImpl get() {
    return newInstance(apiProvider.get(), tokenDataStoreProvider.get());
  }

  public static AuthRepositoryImpl_Factory create(javax.inject.Provider<DummyJsonApi> apiProvider,
      javax.inject.Provider<TokenDataStore> tokenDataStoreProvider) {
    return new AuthRepositoryImpl_Factory(Providers.asDaggerProvider(apiProvider), Providers.asDaggerProvider(tokenDataStoreProvider));
  }

  public static AuthRepositoryImpl_Factory create(Provider<DummyJsonApi> apiProvider,
      Provider<TokenDataStore> tokenDataStoreProvider) {
    return new AuthRepositoryImpl_Factory(apiProvider, tokenDataStoreProvider);
  }

  public static AuthRepositoryImpl newInstance(DummyJsonApi api, TokenDataStore tokenDataStore) {
    return new AuthRepositoryImpl(api, tokenDataStore);
  }
}
