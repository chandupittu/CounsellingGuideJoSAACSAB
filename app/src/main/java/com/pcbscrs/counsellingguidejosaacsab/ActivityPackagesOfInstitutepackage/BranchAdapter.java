package com.pcbscrs.counsellingguidejosaacsab.ActivityPackagesOfInstitutepackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.pcbscrs.counsellingguidejosaacsab.R;

import java.util.List;

public class BranchAdapter extends RecyclerView.Adapter<BranchAdapter.BranchViewHolder> {

    private List<Branch> branchList;

    public BranchAdapter(List<Branch> branchList) {
        this.branchList = branchList;
    }

    @NonNull
    @Override
    public BranchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.list_item_branch, parent, false);
        return new BranchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BranchViewHolder holder, int position) {
        Branch branch = branchList.get(position);
        holder.branchName.setText(branch.getBranchName());
        holder.branchAverage.setText("Branch Average: " + branch.getBranchAverage());
        holder.placementRate.setText("Placement Rate: " + branch.getPlacementRate());
        holder.highestPackage.setText("Highest Package: " + branch.getHighestPackage());
        holder.lowestPackage.setText("Lowest Package: " + branch.getLowestPackage());
        holder.medianPackage.setText("Median Package: " + branch.getMedianPackage());

        boolean isExpanded = branchList.get(position).isExpanded();
        holder.hiddenView.setVisibility(isExpanded ? View.VISIBLE : View.GONE);
        holder.arrow.setImageResource(isExpanded ? R.drawable.ic_expand_less_black_24dp : R.drawable.ic_expand_more_black_24dp);

        holder.expandableLayout.setOnClickListener(v -> {
            branch.setExpanded(!branch.isExpanded());
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return branchList.size();
    }

    public static class BranchViewHolder extends RecyclerView.ViewHolder {
        TextView branchName, branchAverage, placementRate, highestPackage, lowestPackage, medianPackage;
        LinearLayout hiddenView;
        RelativeLayout expandableLayout;
        ImageView arrow;

        public BranchViewHolder(@NonNull View itemView) {
            super(itemView);
            branchName = itemView.findViewById(R.id.branch_name);
            branchAverage = itemView.findViewById(R.id.branch_average);
            placementRate = itemView.findViewById(R.id.placement_rate);
            highestPackage = itemView.findViewById(R.id.highest_package);
            lowestPackage = itemView.findViewById(R.id.lowest_package);
            medianPackage = itemView.findViewById(R.id.median_package);
            hiddenView = itemView.findViewById(R.id.hidden_view);
            expandableLayout = itemView.findViewById(R.id.expandable_layout);
            arrow = itemView.findViewById(R.id.arrow);
        }
    }
}
