package com.example.apkdesarrollodemodulos;

import android.content.Context;
import android.content.Intent; // IMPORTANTE
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageButton;
import android.widget.TextView;
import java.util.ArrayList;

public class ProductoAdapter extends ArrayAdapter<Producto> {

    public ProductoAdapter(Context context, ArrayList<Producto> productos) {
        super(context, 0, productos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Producto producto = getItem(position);

        if (convertView == null) {
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.item_producto, parent, false);
        }

        TextView nombre = convertView.findViewById(R.id.txtNombreProducto);
        TextView categoria = convertView.findViewById(R.id.txtCategoriaProducto);
        TextView stock = convertView.findViewById(R.id.txtStockProducto);
        ImageButton btnEliminar = convertView.findViewById(R.id.btnEliminar);
        ImageButton btnEditar = convertView.findViewById(R.id.btnEditar); // Conectar el lápiz

        nombre.setText(producto.getNombre());
        categoria.setText(producto.getCategoria());
        stock.setText("Stock actual: " + producto.getStockActual());

        // Acción de eliminar
        btnEliminar.setOnClickListener(v -> {
            InventarioData.getInstance().getListaProductos().remove(position);
            notifyDataSetChanged();
        });

        // Acción de editar (NUEVO)
        btnEditar.setOnClickListener(v -> {
            Intent intent = new Intent(getContext(), MainActivity.class);
            intent.putExtra("nombre", producto.getNombre());
            intent.putExtra("categoria", producto.getCategoria());
            intent.putExtra("stockActual", producto.getStockActual());
            intent.putExtra("stockMinimo", producto.getStockMinimo());
            intent.putExtra("posicion", position);
            intent.putExtra("esEdicion", true);
            getContext().startActivity(intent);
        });

        return convertView;
    }
}