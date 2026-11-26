package com.sekolah.cbt;

import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.AudioDeviceInfo;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.TextUtils;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.AbstractC0129f;
import java.util.ArrayList;
import java.util.Iterator;
import p059h2.AbstractC0907a0;
import p059h2.AbstractC0909b0;
import p059h2.AbstractC0932t;
import p059h2.AbstractC0933u;
import p059h2.AbstractC0934v;
import p059h2.AbstractC0935w;
import p059h2.AbstractC0936x;
import p059h2.AbstractC0937y;
import p059h2.AbstractC0938z;
import p126q.C1660g;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class AlarmService extends Service {
    public static final int $stable = 8;
    private AudioFocusRequest audioFocusRequest;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private volatile boolean isStopRequested;
    private MediaPlayer mediaPlayer;
    private Runnable volumeEnforcerRunnable;

    private final synchronized void playAlarm() {
        try {
            try {
                stopAlarmOnlyPlayer();
                MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, R.raw.alarm_sound, new AudioAttributes.Builder().setUsage(4).setContentType(4).build(), 0);
                if (mediaPlayerCreate != null) {
                    mediaPlayerCreate.setLooping(true);
                    routePlayerToSpeaker(mediaPlayerCreate);
                    mediaPlayerCreate.start();
                } else {
                    mediaPlayerCreate = null;
                }
                this.mediaPlayer = mediaPlayerCreate;
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [com.sekolah.cbt.b] */
    private final void requestAudioFocus() {
        Object systemService = getSystemService("audio");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
        AudioManager audioManager = (AudioManager) systemService;
        AudioAttributes audioAttributesBuild = new AudioAttributes.Builder().setUsage(4).setContentType(4).build();
        if (Build.VERSION.SDK_INT < 26) {
            audioManager.requestAudioFocus(null, 4, 4);
            return;
        }
        AudioFocusRequest audioFocusRequestBuild = AbstractC0129f.m397e().setAudioAttributes(audioAttributesBuild).setAcceptsDelayedFocusGain(false).setOnAudioFocusChangeListener(new AudioManager.OnAudioFocusChangeListener() { // from class: com.sekolah.cbt.b
            @Override // android.media.AudioManager.OnAudioFocusChangeListener
            public final void onAudioFocusChange(int i7) {
                AlarmService.requestAudioFocus$lambda$2(this.f4187a, i7);
            }
        }).build();
        this.audioFocusRequest = audioFocusRequestBuild;
        AbstractC2326h.m5096b(audioFocusRequestBuild);
        audioManager.requestAudioFocus(audioFocusRequestBuild);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAudioFocus$lambda$2(AlarmService alarmService, int i7) {
        AbstractC2326h.m5099e("this$0", alarmService);
        if (i7 == -2 || i7 == -1) {
            alarmService.handler.postDelayed(new RunnableC0631a(alarmService, 0), 300L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestAudioFocus$lambda$2$lambda$1(AlarmService alarmService) {
        AbstractC2326h.m5099e("this$0", alarmService);
        alarmService.requestAudioFocus();
    }

    private final void routePlayerToSpeaker(MediaPlayer mediaPlayer) {
        AudioDeviceInfo audioDeviceInfo;
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Object systemService = getSystemService("audio");
                AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
                AudioDeviceInfo[] devices = ((AudioManager) systemService).getDevices(2);
                AbstractC2326h.m5098d("getDevices(...)", devices);
                int length = devices.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        audioDeviceInfo = null;
                        break;
                    }
                    audioDeviceInfo = devices[i7];
                    if (audioDeviceInfo.getType() == 2) {
                        break;
                    } else {
                        i7++;
                    }
                }
                if (audioDeviceInfo != null) {
                    mediaPlayer.setPreferredDevice(audioDeviceInfo);
                }
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
    }

    private final void scheduleServiceRestart() {
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            return;
        }
        Intent intent = new Intent(getApplicationContext(), (Class<?>) AlarmRestarterReceiver.class);
        intent.setAction("com.sekolah.cbt.RESTART_ALARM");
        PendingIntent broadcast = PendingIntent.getBroadcast(getApplicationContext(), 1, intent, 1140850688);
        Object systemService = getSystemService("alarm");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.AlarmManager", systemService);
        ((AlarmManager) systemService).setAlarmClock(new AlarmManager.AlarmClockInfo(System.currentTimeMillis() + 100, PendingIntent.getActivity(getApplicationContext(), 0, new Intent(getApplicationContext(), (Class<?>) ExamActivity.class), 67108864)), broadcast);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [android.net.Uri, java.lang.CharSequence, java.lang.CharSequence[], java.lang.String, long[]] */
    /* JADX WARN: Type inference failed for: r4v30 */
    private final void startForegroundServiceNotification() {
        ?? r42;
        Bundle bundle;
        Object systemService = getSystemService("notification");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.NotificationManager", systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 26) {
            AbstractC0129f.m407o();
            NotificationChannel notificationChannelM394b = AbstractC0129f.m394b();
            notificationChannelM394b.setSound(null, null);
            notificationManager.createNotificationChannel(notificationChannelM394b);
        }
        Intent intent = new Intent(this, (Class<?>) ExamActivity.class);
        intent.setFlags(335544320);
        PendingIntent activity = PendingIntent.getActivity(this, 0, intent, 201326592);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Notification notification = new Notification();
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        ArrayList arrayList4 = new ArrayList();
        CharSequence charSequenceSubSequence = "PERINGATAN KECURANGAN CBT".length() > 5120 ? "PERINGATAN KECURANGAN CBT".subSequence(0, 5120) : "PERINGATAN KECURANGAN CBT";
        CharSequence charSequenceSubSequence2 = "Aplikasi dikunci! Masukkan password proktor untuk mematikan alarm.".length() > 5120 ? "Aplikasi dikunci! Masukkan password proktor untuk mematikan alarm.".subSequence(0, 5120) : "Aplikasi dikunci! Masukkan password proktor untuk mematikan alarm.";
        notification.icon = R.mipmap.ic_launcher;
        notification.flags |= 2;
        new ArrayList();
        Bundle bundle2 = new Bundle();
        Notification.Builder builderM2573a = i7 >= 26 ? AbstractC0907a0.m2573a(this, "CBT_ALARM_CHANNEL") : new Notification.Builder(this);
        builderM2573a.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS).setOngoing((notification.flags & 2) != 0).setOnlyAlertOnce((notification.flags & 8) != 0).setAutoCancel((notification.flags & 16) != 0).setDefaults(notification.defaults).setContentTitle(charSequenceSubSequence).setContentText(charSequenceSubSequence2).setContentInfo(null).setContentIntent(activity).setDeleteIntent(notification.deleteIntent).setFullScreenIntent(null, (notification.flags & 128) != 0).setNumber(0).setProgress(0, 0, false);
        AbstractC0937y.m2633b(builderM2573a, null);
        AbstractC0932t.m2611b(AbstractC0932t.m2613d(AbstractC0932t.m2612c(builderM2573a, null), false), 2);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        AbstractC0933u.m2614a(builderM2573a, true);
        AbstractC0935w.m2624i(builderM2573a, false);
        AbstractC0935w.m2622g(builderM2573a, null);
        AbstractC0935w.m2625j(builderM2573a, null);
        AbstractC0935w.m2623h(builderM2573a, false);
        AbstractC0936x.m2627b(builderM2573a, "alarm");
        AbstractC0936x.m2628c(builderM2573a, 0);
        AbstractC0936x.m2631f(builderM2573a, 0);
        AbstractC0936x.m2629d(builderM2573a, null);
        AbstractC0936x.m2630e(builderM2573a, notification.sound, notification.audioAttributes);
        if (i7 < 28) {
            ArrayList arrayList5 = new ArrayList(arrayList2.size());
            Iterator it2 = arrayList2.iterator();
            if (it2.hasNext()) {
                throw AbstractC0068h.m147g(it2);
            }
            C1660g c1660g = new C1660g(arrayList4.size() + arrayList5.size());
            c1660g.addAll(arrayList5);
            c1660g.addAll(arrayList4);
            arrayList4 = new ArrayList(c1660g);
        }
        if (!arrayList4.isEmpty()) {
            int size = arrayList4.size();
            int i8 = 0;
            while (i8 < size) {
                Object obj = arrayList4.get(i8);
                i8++;
                AbstractC0936x.m2626a(builderM2573a, (String) obj);
            }
        }
        if (arrayList3.size() > 0) {
            bundle = new Bundle();
            Bundle bundle3 = bundle.getBundle("android.car.EXTENSIONS");
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            Bundle bundle4 = new Bundle(bundle3);
            Bundle bundle5 = new Bundle();
            if (arrayList3.size() > 0) {
                Integer.toString(0);
                if (arrayList3.get(0) != null) {
                    throw new ClassCastException();
                }
                new Bundle();
                throw null;
            }
            bundle3.putBundle("invisible_actions", bundle5);
            bundle4.putBundle("invisible_actions", bundle5);
            bundle.putBundle("android.car.EXTENSIONS", bundle3);
            bundle2.putBundle("android.car.EXTENSIONS", bundle4);
            r42 = 0;
        } else {
            r42 = 0;
            bundle = null;
        }
        int i9 = Build.VERSION.SDK_INT;
        AbstractC0934v.m2615a(builderM2573a, bundle);
        AbstractC0938z.m2639e(builderM2573a, r42);
        if (i9 >= 26) {
            AbstractC0907a0.m2574b(builderM2573a, 0);
            AbstractC0907a0.m2577e(builderM2573a, r42);
            AbstractC0907a0.m2578f(builderM2573a, r42);
            AbstractC0907a0.m2579g(builderM2573a, 0L);
            AbstractC0907a0.m2576d(builderM2573a, 0);
            if (!TextUtils.isEmpty("CBT_ALARM_CHANNEL")) {
                builderM2573a.setSound(r42).setDefaults(0).setLights(0, 0, 0).setVibrate(r42);
            }
        }
        if (i9 >= 28) {
            Iterator it3 = arrayList2.iterator();
            if (it3.hasNext()) {
                throw AbstractC0068h.m147g(it3);
            }
        }
        if (i9 >= 29) {
            AbstractC0909b0.m2585a(builderM2573a, true);
            AbstractC0909b0.m2586b(builderM2573a, null);
        }
        Notification notificationM2610a = i9 >= 26 ? AbstractC0932t.m2610a(builderM2573a) : AbstractC0932t.m2610a(builderM2573a);
        AbstractC2326h.m5098d("build(...)", notificationM2610a);
        if (i9 >= 29) {
            startForeground(101, notificationM2610a, i9 >= 34 ? 1073741824 : 2);
        } else {
            startForeground(101, notificationM2610a);
        }
    }

    private final void startVolumeEnforcer() {
        Object systemService = getSystemService("audio");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
        final AudioManager audioManager = (AudioManager) systemService;
        try {
            audioManager.setRingerMode(2);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        Runnable runnable = this.volumeEnforcerRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = new Runnable() { // from class: com.sekolah.cbt.AlarmService.startVolumeEnforcer.2
            @Override // java.lang.Runnable
            public void run() {
                if (AlarmService.this.isStopRequested) {
                    return;
                }
                try {
                    int streamMaxVolume = audioManager.getStreamMaxVolume(3);
                    int streamMaxVolume2 = audioManager.getStreamMaxVolume(4);
                    audioManager.setStreamVolume(3, streamMaxVolume, 0);
                    audioManager.setStreamVolume(4, streamMaxVolume2, 0);
                } catch (Exception e8) {
                    e8.printStackTrace();
                }
                AlarmService.this.handler.postDelayed(this, 400L);
            }
        };
        this.volumeEnforcerRunnable = runnable2;
        this.handler.post(runnable2);
    }

    private final synchronized void stopAlarm() {
        try {
            Runnable runnable = this.volumeEnforcerRunnable;
            if (runnable != null) {
                this.handler.removeCallbacks(runnable);
            }
            stopAlarmOnlyPlayer();
            Object systemService = getSystemService("audio");
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
            AudioManager audioManager = (AudioManager) systemService;
            if (Build.VERSION.SDK_INT >= 26) {
                AudioFocusRequest audioFocusRequest = this.audioFocusRequest;
                if (audioFocusRequest != null) {
                    audioManager.abandonAudioFocusRequest(audioFocusRequest);
                }
            } else {
                audioManager.abandonAudioFocus(null);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private final void stopAlarmOnlyPlayer() throws IllegalStateException {
        try {
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.release();
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        this.mediaPlayer = null;
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onDestroy() {
        stopAlarm();
        if (!this.isStopRequested) {
            SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
            AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
            if (!sharedPreferences.getBoolean("is_exam_finished", false)) {
                scheduleServiceRestart();
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i7, int i8) {
        if (!AbstractC2326h.m5095a(intent != null ? intent.getAction() : null, "STOP_ALARM")) {
            this.isStopRequested = false;
            startForegroundServiceNotification();
            requestAudioFocus();
            playAlarm();
            startVolumeEnforcer();
            return 1;
        }
        this.isStopRequested = true;
        stopAlarm();
        try {
            stopForeground(1);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        stopSelf();
        return 2;
    }

    @Override // android.app.Service
    public void onTaskRemoved(Intent intent) {
        super.onTaskRemoved(intent);
        if (this.isStopRequested) {
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            return;
        }
        scheduleServiceRestart();
    }
}
