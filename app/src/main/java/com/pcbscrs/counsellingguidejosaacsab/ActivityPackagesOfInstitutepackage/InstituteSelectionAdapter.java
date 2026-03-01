package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.pcbscrs.counsellingguidejosaacsab.R;
import java.util.List;

public class InstituteSelectionAdapter extends RecyclerView.Adapter<InstituteSelectionAdapter.ViewHolder> {

    private List<Institute> instituteList;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public InstituteSelectionAdapter(List<Institute> instituteList) {
        this.instituteList = instituteList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_institute, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Institute institute = instituteList.get(position);
        holder.instituteNameTextView.setText(institute.getInstituteName());
    }

    @Override
    public int getItemCount() {
        return instituteList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView instituteNameTextView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            instituteNameTextView = itemView.findViewById(R.id.institute_name);
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemClick(position);
                    }
                }
            });
        }
    }
}
