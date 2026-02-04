package com.jdev.litrocustomer_v2.data.repository;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.jdev.litrocustomer_v2.core.utils.Resource;

/**
 * Generic class for network-bound resources with caching
 */
public abstract class NetworkBoundResource<ResultType, RequestType> {

    private final MediatorLiveData<Resource<ResultType>> result = new MediatorLiveData<>();

    public NetworkBoundResource() {
        result.setValue(Resource.loading());

        LiveData<ResultType> dbSource = loadFromDb();

        result.addSource(dbSource, data -> {
            result.removeSource(dbSource);

            if (shouldFetch(data)) {
                fetchFromNetwork(dbSource);
            } else {
                result.addSource(dbSource, newData ->
                        result.setValue(Resource.success(newData))
                );
            }
        });
    }

    private void fetchFromNetwork(LiveData<ResultType> dbSource) {
        result.addSource(dbSource, newData ->
                result.setValue(Resource.loading())
        );

        fetchFromNetwork(new ResultCallback<RequestType>() {
            @Override
            public void onSuccess(RequestType data) {
                result.removeSource(dbSource);
                saveCallResult(data);

                result.addSource(loadFromDb(), newData ->
                        result.setValue(Resource.success(newData))
                );
            }

            @Override
            public void onError(String errorMessage) {
                result.removeSource(dbSource);
                result.addSource(dbSource, newData ->
                        result.setValue(Resource.error(errorMessage))
                );
            }
        });
    }

    protected abstract LiveData<ResultType> loadFromDb();
    protected abstract boolean shouldFetch(ResultType data);
    protected abstract void fetchFromNetwork(ResultCallback<RequestType> callback);
    protected abstract void saveCallResult(RequestType data);

    public LiveData<Resource<ResultType>> asLiveData() {
        return result;
    }

    public interface ResultCallback<T> {
        void onSuccess(T data);
        void onError(String errorMessage);
    }
}