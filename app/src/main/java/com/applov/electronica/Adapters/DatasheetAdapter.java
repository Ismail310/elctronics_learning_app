package com.applov.electronica.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.applov.electronica.Models.DatasheetItem;
import com.applov.electronica.R;

import java.util.ArrayList;
import java.util.List;

public class DatasheetAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    private static final int VIEW_TYPE_HORIZONTAL = 0;
    private static final int VIEW_TYPE_VERTICAL = 1;

    private List<DatasheetItem> datasheetList;
    private OnDatasheetClickListener listener;
    private boolean isHorizontalLayout;

    public interface OnDatasheetClickListener {
        void onDatasheetClick(DatasheetItem datasheet);
    }

    public DatasheetAdapter(List<DatasheetItem> datasheetList, OnDatasheetClickListener listener) {
        this.datasheetList = datasheetList != null ? new ArrayList<>(datasheetList) : new ArrayList<>();
        this.listener = listener;
        this.isHorizontalLayout = false; // Default to vertical
    }

    public DatasheetAdapter(List<DatasheetItem> datasheetList, OnDatasheetClickListener listener, boolean isHorizontalLayout) {
        this.datasheetList = datasheetList != null ? new ArrayList<>(datasheetList) : new ArrayList<>();
        this.listener = listener;
        this.isHorizontalLayout = isHorizontalLayout;
    }

    public void updateItems(List<DatasheetItem> newItems) {
        this.datasheetList = newItems != null ? new ArrayList<>(newItems) : new ArrayList<>();
        notifyDataSetChanged(); // Consider DiffUtil for better performance with large lists/frequent updates
    }

    @Override
    public int getItemViewType(int position) {
        return isHorizontalLayout ? VIEW_TYPE_HORIZONTAL : VIEW_TYPE_VERTICAL;
    }

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        if (viewType == VIEW_TYPE_HORIZONTAL) {
            View view = inflater.inflate(R.layout.item_datasheet_horizontal, parent, false);
            return new HorizontalViewHolder(view);
        } else { // VIEW_TYPE_VERTICAL
            View view = inflater.inflate(R.layout.item_datasheet_vertical, parent, false);
            return new VerticalViewHolder(view);
        }
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        DatasheetItem datasheet = datasheetList.get(position);
        if (holder.getItemViewType() == VIEW_TYPE_HORIZONTAL) { // More robust check
            ((HorizontalViewHolder) holder).bind(datasheet, listener);
        } else if (holder.getItemViewType() == VIEW_TYPE_VERTICAL) { // More robust check
            ((VerticalViewHolder) holder).bind(datasheet, listener);
        }
    }

    @Override
    public int getItemCount() {
        return datasheetList != null ? datasheetList.size() : 0;
    }

    // --- ViewHolder for Horizontal Layout ---
    private static class HorizontalViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivIcon;
        private TextView tvName;

        public HorizontalViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_datasheet_icon); // Ensure this ID exists in item_datasheet_horizontal.xml
            tvName = itemView.findViewById(R.id.tv_datasheet_name);   // Ensure this ID exists
        }

        public void bind(final DatasheetItem datasheet, final OnDatasheetClickListener clickListener) {
            tvName.setText(datasheet.getName());
            // *** Use iconResId directly from the DatasheetItem ***
            if (datasheet.getIconResId() != 0) { // Check if a valid resource ID is set
                ivIcon.setImageResource(datasheet.getIconResId());
            } else {
                ivIcon.setImageResource(R.drawable.ic_datashhet); // Fallback icon
            }

            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onDatasheetClick(datasheet);
                }
            });
        }
    }

    // --- ViewHolder for Vertical Layout ---
    private static class VerticalViewHolder extends RecyclerView.ViewHolder {
        private ImageView ivIcon;
        private TextView tvName;
        private TextView tvDescription;

        public VerticalViewHolder(@NonNull View itemView) {
            super(itemView);
            ivIcon = itemView.findViewById(R.id.iv_datasheet_icon);         // Ensure this ID exists in item_datasheet_vertical.xml
            tvName = itemView.findViewById(R.id.tv_datasheet_name);           // Ensure this ID exists
            tvDescription = itemView.findViewById(R.id.tv_datasheet_description); // Ensure this ID exists
        }

        public void bind(final DatasheetItem datasheet, final OnDatasheetClickListener clickListener) {
            tvName.setText(datasheet.getName());
            tvDescription.setText(datasheet.getDescription());
            // *** Use iconResId directly from the DatasheetItem ***
            if (datasheet.getIconResId() != 0) { // Check if a valid resource ID is set
                ivIcon.setImageResource(datasheet.getIconResId());
            } else {
                ivIcon.setImageResource(R.drawable.ic_datashhet); // Fallback icon
            }

            itemView.setOnClickListener(v -> {
                if (clickListener != null) {
                    clickListener.onDatasheetClick(datasheet);
                }
            });
        }
    }

    // This method might no longer be needed if you use iconResId from the item directly.
    // If you keep it for some other purpose, make sure types are handled (e.g. toLowerCase())
    /*
    private static void setIcon(String type, ImageView imageView) {
        if (type == null) {
            imageView.setImageResource(R.drawable.ic_datashhet);
            return;
        }
        switch (type.toLowerCase()) {
            case "microcontroller":
                imageView.setImageResource(R.drawable.ic_component);
                break;
            case "regulator":
                imageView.setImageResource(R.drawable.ic_power_calc);
                break;
            case "timer":
                imageView.setImageResource(R.drawable.ic_frequency);
                break;
            case "sensor":
                imageView.setImageResource(R.drawable.ic_filter);
                break;
            default:
                imageView.setImageResource(R.drawable.ic_datashhet); // Default icon
                break;
        }
    }
    */
}


























//package com.applov.electronica.Adapters;
//
//import android.view.LayoutInflater;
//import android.view.View;
//import android.view.ViewGroup;
//import android.widget.ImageView;
//import android.widget.TextView;
//
//import androidx.annotation.NonNull;
//import androidx.recyclerview.widget.RecyclerView;
//
//import com.applov.electronica.Models.DatasheetItem;
//import com.applov.electronica.R;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class DatasheetAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
//
//    private static final int VIEW_TYPE_HORIZONTAL = 0;
//    private static final int VIEW_TYPE_VERTICAL = 1;
//
//    private List<DatasheetItem> datasheetList;
//    private OnDatasheetClickListener listener;
//    private boolean isHorizontalLayout;
//
//    public interface OnDatasheetClickListener {
//        void onDatasheetClick(DatasheetItem datasheet);
//    }
//
//    public DatasheetAdapter(List<DatasheetItem> datasheetList, OnDatasheetClickListener listener) {
//        this.datasheetList = datasheetList;
//        this.listener = listener;
//        this.isHorizontalLayout = false;
//    }
//
//    public DatasheetAdapter(List<DatasheetItem> datasheetList, OnDatasheetClickListener listener, boolean isHorizontalLayout) {
//        this.datasheetList = datasheetList;
//        this.listener = listener;
//        this.isHorizontalLayout = isHorizontalLayout;
//    }
//
//    public void updateItems(List<DatasheetItem> newItems) {
//        this.datasheetList = new ArrayList<>(newItems);
//        notifyDataSetChanged();
//    }
//
//    @Override
//    public int getItemViewType(int position) {
//        return isHorizontalLayout ? VIEW_TYPE_HORIZONTAL : VIEW_TYPE_VERTICAL;
//    }
//
//    @NonNull
//    @Override
//    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
//        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
//        if (viewType == VIEW_TYPE_HORIZONTAL) {
//            View view = inflater.inflate(R.layout.item_datasheet_horizontal, parent, false);
//            return new HorizontalViewHolder(view);
//        } else {
//            View view = inflater.inflate(R.layout.item_datasheet_vertical, parent, false);
//            return new VerticalViewHolder(view);
//        }
//    }
//
//    @Override
//    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
//        DatasheetItem datasheet = datasheetList.get(position);
//        if (holder instanceof HorizontalViewHolder) {
//            ((HorizontalViewHolder) holder).bind(datasheet, listener);
//        } else if (holder instanceof VerticalViewHolder) {
//            ((VerticalViewHolder) holder).bind(datasheet, listener);
//        }
//    }
//
//    @Override
//    public int getItemCount() {
//        return datasheetList.size();
//    }
//
//    private static class HorizontalViewHolder extends RecyclerView.ViewHolder {
//        private ImageView ivIcon;
//        private TextView tvName;
//
//        public HorizontalViewHolder(@NonNull View itemView) {
//            super(itemView);
//            ivIcon = itemView.findViewById(R.id.iv_datasheet_icon);
//            tvName = itemView.findViewById(R.id.tv_datasheet_name);
//        }
//
//        public void bind(DatasheetItem datasheet, OnDatasheetClickListener listener) {
//            tvName.setText(datasheet.getName());
//            setIcon(datasheet.getType(), ivIcon);
//
//            itemView.setOnClickListener(v -> {
//                if (listener != null) {
//                    listener.onDatasheetClick(datasheet);
//                }
//            });
//        }
//    }
//
//    private static class VerticalViewHolder extends RecyclerView.ViewHolder {
//        private ImageView ivIcon;
//        private TextView tvName;
//        private TextView tvDescription;
//
//        public VerticalViewHolder(@NonNull View itemView) {
//            super(itemView);
//            ivIcon = itemView.findViewById(R.id.iv_datasheet_icon);
//            tvName = itemView.findViewById(R.id.tv_datasheet_name);
//            tvDescription = itemView.findViewById(R.id.tv_datasheet_description);
//        }
//
//        public void bind(DatasheetItem datasheet, OnDatasheetClickListener listener) {
//            tvName.setText(datasheet.getName());
//            tvDescription.setText(datasheet.getDescription());
//            setIcon(datasheet.getType(), ivIcon);
//
//            itemView.setOnClickListener(v -> {
//                if (listener != null) {
//                    listener.onDatasheetClick(datasheet);
//                }
//            });
//        }
//    }
//
//    private static void setIcon(String type, ImageView imageView) {
//        switch (type) {
//            case "microcontroller":
//                imageView.setImageResource(R.drawable.ic_component);
//                break;
//            case "regulator":
//                imageView.setImageResource(R.drawable.ic_power_calc);
//                break;
//            case "timer":
//                imageView.setImageResource(R.drawable.ic_frequency);
//                break;
//            case "sensor":
//                imageView.setImageResource(R.drawable.ic_filter);
//                break;
//            default:
//                imageView.setImageResource(R.drawable.ic_datashhet);
//                break;
//        }
//    }
//}
