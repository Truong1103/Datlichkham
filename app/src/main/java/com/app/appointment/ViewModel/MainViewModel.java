package com.app.appointment.ViewModel;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.app.appointment.Domain.CategoryModel;
import com.app.appointment.Domain.DoctorsModel;
import com.app.appointment.Repository.MainRepository;

import java.util.List;

public class MainViewModel extends ViewModel {
    private final MainRepository repository;

    public MainViewModel(){

        this.repository = new MainRepository();
    }

    public LiveData<List<CategoryModel>> loadCategory(){
        return repository.loadCategory();
    }

    public LiveData<List<DoctorsModel>> loadDoctor(){
        return repository.loadDoctor();
    }
}
