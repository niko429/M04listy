package com.napertyhryhorenko.m04listalekcja;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import com.napertyhryhorenko.m04listalekcja.data.ProductRepository;
import com.napertyhryhorenko.m04listalekcja.model.Product;
import com.napertyhryhorenko.m04listalekcja.ui.ProductAdapter;

public class MainActivity extends AppCompatActivity implements ProductAdapter.OnProductClickListener {

    private ProductRepository repository;
    private ProductAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = ProductRepository.getInstance();
        adapter = new ProductAdapter(this);

        RecyclerView recycler = findViewById(R.id.recycler_products);
        recycler.setAdapter(adapter);
        adapter.setProducts(repository.getAll());
    }

    @Override
    public void onProductClick(Product product) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(DetailActivity.EXTRA_PRODUCT_ID, product.getId());
        startActivity(intent);
    }

    @Override
    public void onProductLongClick(Product product) {
        // rozdział 9
    }
}