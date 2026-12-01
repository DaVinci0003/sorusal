package com.sorusal.mobil;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.View;
import android.widget.RemoteViews;

public class SoruSalWidgetProvider extends AppWidgetProvider {

    public static void updateAppWidget(Context context, AppWidgetManager appWidgetManager, int appWidgetId) {
        SharedPreferences prefs = context.getSharedPreferences("SoruSalWidgetPrefs", Context.MODE_PRIVATE);
        int progress = prefs.getInt("progress", 0);
        int solved = prefs.getInt("solved", 0);
        boolean showDetails = prefs.getBoolean("show_details", true);

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_2x2);
        views.setProgressBar(R.id.widget_ring_progress, 100, Math.min(100, Math.max(0, progress)), false);
        views.setTextViewText(R.id.widget_pct_text, "%" + Math.max(0, progress));
        views.setTextViewText(R.id.widget_solved_text, solved + " soru");
        views.setViewVisibility(R.id.widget_detail_box, showDetails ? View.VISIBLE : View.GONE);

        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
                context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        views.setOnClickPendingIntent(R.id.widget_root, pendingIntent);

        appWidgetManager.updateAppWidget(appWidgetId, views);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        for (int appWidgetId : appWidgetIds) {
            updateAppWidget(context, appWidgetManager, appWidgetId);
        }
    }
}
