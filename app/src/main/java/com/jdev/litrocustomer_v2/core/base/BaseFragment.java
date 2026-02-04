package com.jdev.litrocustomer_v2.core.base;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.viewbinding.ViewBinding;

public abstract class BaseFragment<VB extends ViewBinding, VM extends BaseViewModel> extends Fragment {

    protected VB binding;
    protected VM viewModel;

    protected abstract VB getViewBinding(LayoutInflater inflater, ViewGroup container);
    protected abstract VM getViewModel();
    protected abstract void setupObservers();
    protected abstract void setupUI();

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             ViewGroup container, Bundle savedInstanceState) {
        binding = getViewBinding(inflater, container);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = getViewModel();
        setupUI();
        setupObservers();
        observeBaseStates();
    }

    private void observeBaseStates() {
        viewModel.isLoading.observe(getViewLifecycleOwner(), this::handleLoading);
        viewModel.errorMessage.observe(getViewLifecycleOwner(), this::showError);
    }

    protected void handleLoading(boolean isLoading) {
        // Override in child to show/hide loading
    }

    protected void showError(String message) {
        if (message != null && !message.isEmpty()) {
            Toast.makeText(requireContext(), message, Toast.LENGTH_LONG).show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}