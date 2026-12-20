package de.fuersara.app;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class LoveReminderReceiver extends BroadcastReceiver {
    private static final String CHANNEL = "liebesgruss";

    @Override public void onReceive(Context context, Intent intent) {
        NotificationManager nm = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel(CHANNEL, "Liebesnachrichten", NotificationManager.IMPORTANCE_DEFAULT));
        }
        Intent open = new Intent(context, MainActivity.class);
        PendingIntent content = PendingIntent.getActivity(context, 1, open, PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        android.app.Notification.Builder builder = Build.VERSION.SDK_INT >= 26
                ? new android.app.Notification.Builder(context, CHANNEL)
                : new android.app.Notification.Builder(context);
        builder.setSmallIcon(android.R.drawable.btn_star_big_on)
                .setContentTitle("Für Sara ❤️")
                .setContentText("Dein Held denkt an dich ❤️")
                .setStyle(new android.app.Notification.BigTextStyle().bigText("Ich liebe dich und vermisse dich. Du bist immer in meinen Gedanken. 🥰"))
                .setContentIntent(content).setAutoCancel(true);
        try { nm.notify(1600, builder.build()); } catch (SecurityException ignored) { }
        ReminderScheduler.scheduleDaily(context);
    }
}
