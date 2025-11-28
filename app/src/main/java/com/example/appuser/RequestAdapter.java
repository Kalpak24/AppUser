package com.example.appuser;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class RequestAdapter extends RecyclerView.Adapter<RequestAdapter.ViewHolderRequest> {

    private ArrayList<RequestModel> requestList;
    private Context context;

    public RequestAdapter(ArrayList<RequestModel> requestList, Context context) {
        this.requestList = requestList;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolderRequest onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.request_look, parent, false);
        return new ViewHolderRequest(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolderRequest holder, int position) {
        RequestModel requestModel = requestList.get(position);
        holder.noti.setText(requestModel.getAccept());
    }

    @Override
    public int getItemCount() {
        return requestList.size();
    }

    public static class ViewHolderRequest extends RecyclerView.ViewHolder {
        TextView noti;

        public ViewHolderRequest(@NonNull View itemView) {
            super(itemView);
            noti = itemView.findViewById(R.id.noti);
        }
    }
}
