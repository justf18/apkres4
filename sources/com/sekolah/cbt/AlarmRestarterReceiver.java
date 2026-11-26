package com.sekolah.cbt;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class AlarmRestarterReceiver extends BroadcastReceiver {
    public static final int $stable = 0;

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC2326h.m5099e("context", context);
        String action = intent != null ? intent.getAction() : null;
        if (AbstractC2326h.m5095a(action, "com.sekolah.cbt.RESTART_ALARM") || AbstractC2326h.m5095a(action, "android.intent.action.BOOT_COMPLETED")) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("CBT_EXAM_SESSION", 0);
            AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
            if (sharedPreferences.getBoolean("is_exam_finished", false)) {
                return;
            }
            boolean z6 = context.getSharedPreferences("CBT_EXAM_SESSION", 0).getBoolean("is_exam_active", false);
            ExamState examState = ExamState.INSTANCE;
            if (!examState.isExamActive() && z6) {
                examState.setExamActive(true);
            }
            if (examState.isExamActive() || z6) {
                Intent intent2 = new Intent(context, (Class<?>) AlarmService.class);
                intent2.setAction("START_ALARM");
                try {
                    if (Build.VERSION.SDK_INT >= 26) {
                        context.startForegroundService(intent2);
                    } else {
                        context.startService(intent2);
                    }
                } catch (Exception e7) {
                    e7.getMessage();
                    try {
                        Intent intent3 = new Intent(context, (Class<?>) ExamActivity.class);
                        intent3.setFlags(335544320);
                        context.startActivity(intent3);
                    } catch (Exception e8) {
                        e8.printStackTrace();
                    }
                }
            }
        }
    }
}
