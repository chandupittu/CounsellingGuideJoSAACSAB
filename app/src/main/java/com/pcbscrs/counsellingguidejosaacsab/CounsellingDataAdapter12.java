package com.pcbscrs.counsellingguidejosaacsab;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;

public class CounsellingDataAdapter12 extends ListAdapter<CounsellingData12, CounsellingDataAdapter12.ViewHolder> {

    public CounsellingDataAdapter12() {
        super(DIFF_CALLBACK);
    }

    private static final DiffUtil.ItemCallback<CounsellingData12> DIFF_CALLBACK = new DiffUtil.ItemCallback<CounsellingData12>() {
        @Override
        public boolean areItemsTheSame(@NonNull CounsellingData12 oldItem, @NonNull CounsellingData12 newItem) {
            // The unique identifier for each item is the combination of institute and program
            return oldItem.getInstitute().equals(newItem.getInstitute()) && oldItem.getProgram().equals(newItem.getProgram());
        }

        @Override
        public boolean areContentsTheSame(@NonNull CounsellingData12 oldItem, @NonNull CounsellingData12 newItem) {
            // Check if the contents have changed
            return oldItem.getOpening_rank() == newItem.getOpening_rank() && oldItem.getClosing_rank() == newItem.getClosing_rank();
        }
    };

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_counselling_12, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CounsellingData12 data = getItem(position);
        holder.instituteName.setText(data.getInstitute());
        holder.programName.setText(data.getProgram());
        holder.openingRank.setText(String.valueOf(data.getOpening_rank()));
        holder.closingRank.setText(String.valueOf(data.getClosing_rank()));
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView instituteName;
        TextView programName;
        TextView openingRank;
        TextView closingRank;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            instituteName = itemView.findViewById(R.id.institute_name);
            programName = itemView.findViewById(R.id.program_name);
            openingRank = itemView.findViewById(R.id.opening_rank);
            closingRank = itemView.findViewById(R.id.closing_rank);
        }
    }
}
