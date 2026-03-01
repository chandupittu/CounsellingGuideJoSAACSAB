package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.pcbscrs.counsellingguidejosaacsab.R;
import java.util.List;

public class EligibleBranchAdapter extends RecyclerView.Adapter<EligibleBranchAdapter.ViewHolder> {

    private final List<String> branchList;

    public EligibleBranchAdapter(List<String> branchList) {
        this.branchList = branchList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_eligible_branch, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.branchNameText.setText(branchList.get(position));
    }

    @Override
    public int getItemCount() {
        return branchList != null ? branchList.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView branchNameText;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            branchNameText = itemView.findViewById(R.id.branch_name_text);
        }
    }
}
