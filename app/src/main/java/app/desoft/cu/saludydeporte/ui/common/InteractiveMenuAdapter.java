package app.desoft.cu.saludydeporte.ui.common;

import android.content.Context;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.core.content.ContextCompat;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

import app.desoft.cu.saludydeporte.R;

/**
 * Adaptador visual común para los menús temáticos.
 * Conserva el orden y el contenido de las opciones originales.
 */
public class InteractiveMenuAdapter extends BaseAdapter {

    private final Context context;
    private final List<String> items;

    public InteractiveMenuAdapter(Context context, List<String> items) {
        this.context = context;
        this.items = items;
    }

    @Override
    public int getCount() {
        return items == null ? 0 : items.size();
    }

    @Override
    public String getItem(int position) {
        return items.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        RowHolder holder;
        MaterialCardView card;

        if (convertView == null) {
            card = new MaterialCardView(context);
            card.setRadius(dp(14));
            card.setCardElevation(dp(2));
            card.setUseCompatPadding(true);
            card.setCardBackgroundColor(ContextCompat.getColor(context, R.color.white));
            card.setStrokeWidth(dp(1));
            card.setStrokeColor(ContextCompat.getColor(context, R.color.verdeaqua));
            card.setMinimumHeight(dp(62));

            TypedValue selectable = new TypedValue();
            if (context.getTheme().resolveAttribute(
                    android.R.attr.selectableItemBackground, selectable, true)
                    && selectable.resourceId != 0) {
                card.setForeground(ContextCompat.getDrawable(context, selectable.resourceId));
            }

            LinearLayout row = new LinearLayout(context);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setGravity(Gravity.CENTER_VERTICAL);
            row.setPadding(dp(15), dp(12), dp(12), dp(12));

            TextView title = new TextView(context);
            title.setTextColor(ContextCompat.getColor(context, R.color.azuloscuro));
            title.setTextSize(15);
            title.setGravity(Gravity.CENTER_VERTICAL);
            title.setLineSpacing(dp(2), 1.05f);
            title.setIncludeFontPadding(true);
            row.addView(title, new LinearLayout.LayoutParams(
                    0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

            TextView arrow = new TextView(context);
            arrow.setText("›");
            arrow.setTextColor(ContextCompat.getColor(context, R.color.verdeoscuro));
            arrow.setTextSize(27);
            arrow.setGravity(Gravity.CENTER);
            row.addView(arrow, new LinearLayout.LayoutParams(dp(28),
                    LinearLayout.LayoutParams.WRAP_CONTENT));

            card.addView(row);
            holder = new RowHolder(title, arrow);
            card.setTag(holder);
        } else {
            card = (MaterialCardView) convertView;
            holder = (RowHolder) card.getTag();
        }

        String label = getItem(position);
        holder.title.setText(label == null ? "" : label.trim());
        holder.title.setContentDescription(holder.title.getText());
        holder.arrow.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        card.setContentDescription(holder.title.getText() + ". Abrir sección.");
        card.setFocusable(false);
        card.setClickable(false);

        return card;
    }

    private int dp(int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    private static class RowHolder {
        final TextView title;
        final TextView arrow;

        RowHolder(TextView title, TextView arrow) {
            this.title = title;
            this.arrow = arrow;
        }
    }
}
