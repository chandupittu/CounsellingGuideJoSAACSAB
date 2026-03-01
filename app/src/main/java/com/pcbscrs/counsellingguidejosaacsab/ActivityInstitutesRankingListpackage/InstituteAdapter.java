package com.pcbscrs.counsellingguidejosaacsab.ActivityInstitutesRankingListpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.pcbscrs.counsellingguidejosaacsab.R;
import java.util.List;

public class InstituteAdapter extends RecyclerView.Adapter<InstituteAdapter.InstituteViewHolder> {

    private List<Institute> instituteList;

    public InstituteAdapter(List<Institute> instituteList) {
        this.instituteList = instituteList;
    }

    @NonNull
    @Override
    public InstituteViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_institute_ranking, parent, false);
        return new InstituteViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull InstituteViewHolder holder, int position) {
        Institute institute = instituteList.get(position);
        holder.instituteName.setText(institute.getInstitute());
        holder.instituteDetails.setText(String.format("Rank: %d, City: %s, State: %s", institute.getRank(), institute.getCity(), institute.getState()));
    }

    @Override
    public int getItemCount() {
        return instituteList.size();
    }

    static class InstituteViewHolder extends RecyclerView.ViewHolder {
        TextView instituteName;
        TextView instituteDetails;

        public InstituteViewHolder(@NonNull View itemView) {
            super(itemView);
            instituteName = itemView.findViewById(R.id.institute_name);
            instituteDetails = itemView.findViewById(R.id.institute_details);
        }
    }
}
