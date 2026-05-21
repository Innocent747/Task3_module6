package com.example.task3module6.data.remote.api;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Provider;
import dagger.internal.Providers;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.ktor.client.HttpClient;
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
public final class DummyJsonApi_Factory implements Factory<DummyJsonApi> {
  private final Provider<HttpClient> clientProvider;

  public DummyJsonApi_Factory(Provider<HttpClient> clientProvider) {
    this.clientProvider = clientProvider;
  }

  @Override
  public DummyJsonApi get() {
    return newInstance(clientProvider.get());
  }

  public static DummyJsonApi_Factory create(javax.inject.Provider<HttpClient> clientProvider) {
    return new DummyJsonApi_Factory(Providers.asDaggerProvider(clientProvider));
  }

  public static DummyJsonApi_Factory create(Provider<HttpClient> clientProvider) {
    return new DummyJsonApi_Factory(clientProvider);
  }

  public static DummyJsonApi newInstance(HttpClient client) {
    return new DummyJsonApi(client);
  }
}
