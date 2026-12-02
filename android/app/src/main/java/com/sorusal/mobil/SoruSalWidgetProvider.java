package com.sorusal.mobil;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.webkit.JavascriptInterface;
import android.widget.RemoteViews;

public class SoruSalWidgetProvider extends AppWidgetProvider {
    private static final String PREFS = "SoruSalWidgetPrefs";

    public static void updateAppWidget(Context context, AppWidgetManager manager, int widgetId) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        int progress = Math.max(0, Math.min(100, prefs.getInt("progress", 0)));
        int solved = Math.max(0, prefs.getInt("solved", 0));
        boolean showDetails = prefs.getBoolean("show_details", true);

        RemoteViews views = new RemoteViews(context.getPackageName(), R.layout.widget_2x2);
        views.setProgressBar(R.id.widget_ring_progress, 100, progress, false);
        views.setTextViewText(R.id.widget_pct_text, "%" + progress);
        views.setTextViewText(R.id.widget_solved_text, solved + " soru");
        views.setViewVisibility(R.id.widget_detail_box, showDetails ? android.view.View.VISIBLE : android.view.View.GONE);

        Intent intent = new Intent(context, MainActivity.class);
        PendingIntent pendingIntent = PendingIntent.getActivity(
            context, 0, intent, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
        );
        views.setOnClickPendingIntent(R.id.widget_root, pendingIntent);
        manager.updateAppWidget(widgetId, views);
    }

    private static void refreshAll(Context context) {
        AppWidgetManager manager = AppWidgetManager.getInstance(context);
        ComponentName component = new ComponentName(context, SoruSalWidgetProvider.class);
        int[] ids = manager.getAppWidgetIds(component);
        for (int id : ids) updateAppWidget(context, manager, id);
    }

    public static void pushWidget(Context context, int progress, int solved, boolean showDetails) {
        SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        prefs.edit()
            .putInt("progress", Math.max(0, Math.min(100, progress)))
            .putInt("solved", Math.max(0, solved))
            .putBoolean("show_details", showDetails)
            .apply();
        refreshAll(context);
    }

    @Override
    public void onUpdate(Context context, AppWidgetManager manager, int[] widgetIds) {
        for (int id : widgetIds) updateAppWidget(context, manager, id);
    }

    public static class Bridge {
        private final Context context;
        public Bridge(Context context) { this.context = context.getApplicationContext(); }

        @JavascriptInterface
        public void updateWidgetFull(int progress, int solved, boolean showDetails) {
            pushWidget(context, progress, solved, showDetails);
        }

        @JavascriptInterface
        public void updateWidgetProgress(int progress) {
            SharedPreferences prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
            pushWidget(context, progress, prefs.getInt("solved", 0), prefs.getBoolean("show_details", true));
        }
    }
}
