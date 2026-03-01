package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

// Import the correct Institute class
import com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage.Institute;
import com.pcbscrs.counsellingguidejosaacsab.R;

import java.util.List;

public class InstituteAdapter extends RecyclerView.Adapter<InstituteAdapter.InstituteViewHolder> {

    private List<Institute> instituteList;
    private OnItemClickListener listener;

    // Interface for click events
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public InstituteAdapter(List<Institute> instituteList) {
        this.instituteList = instituteList;
    }

    @NonNull
    @Override
    public InstituteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_institute, parent, false);
        return new InstituteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InstituteViewHolder holder, int position) {
        Institute institute = instituteList.get(position);
        // Use the correct method to get the institute name
        holder.instituteNameTextView.setText(institute.getInstitute());
    }

    @Override
    public int getItemCount() {
        return instituteList.size();
    }

    class InstituteViewHolder extends RecyclerView.ViewHolder {
        TextView instituteNameTextView;

        public InstituteViewHolder(@NonNull View itemView) {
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
