package br.unip.ecomapa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import java.util.List;

public class PontoAdapter extends RecyclerView.Adapter<PontoAdapter.PontoViewHolder> {

    private List<Ponto> listaPontos;

    // 1. Construtor
    public PontoAdapter(List<Ponto> listaPontos) {
        this.listaPontos = listaPontos;
    }

    // 2. Criar o ViewHolder
    @NonNull
    @Override
    public PontoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_ponto, parent, false);
        return new PontoViewHolder(view);
    }

    // 3. Vincular os dados ao Card e tratar o Clique
    @Override
    public void onBindViewHolder(@NonNull PontoViewHolder holder, int position) {
        Ponto ponto = listaPontos.get(position);

        holder.tvNome.setText(ponto.getNome());
        holder.tvDistancia.setText(ponto.getDistancia());

        // Clique no item da lista para abrir a janela de detalhes
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                exibirBottomSheet(v.getContext(), ponto);
            }
        });
    }

    // 4. Quantidade de itens
    @Override
    public int getItemCount() {
        return listaPontos.size();
    }

    // 5. Função que faz a janelinha (BottomSheet) subir
    private void exibirBottomSheet(Context context, Ponto ponto) {
        BottomSheetDialog bottomSheetDialog = new BottomSheetDialog(context);

        View bottomSheetView = LayoutInflater.from(context).inflate(R.layout.layout_bottom_sheet, null);
        bottomSheetDialog.setContentView(bottomSheetView);

        // Botão Fechar (X)
        TextView btnFechar = bottomSheetView.findViewById(R.id.bsBotaoFechar);
        btnFechar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                bottomSheetDialog.dismiss();
            }
        });

        bottomSheetDialog.show();
    }

    // 6. CLASSE INTERNA: ViewHolder (Segura os elementos do item_ponto.xml)
    public static class PontoViewHolder extends RecyclerView.ViewHolder {
        TextView tvNome, tvDistancia;

        public PontoViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNome = itemView.findViewById(R.id.tvNomePonto);
            tvDistancia = itemView.findViewById(R.id.tvDistancia);
        }
    }
}