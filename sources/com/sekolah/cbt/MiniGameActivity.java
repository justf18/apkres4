package com.sekolah.cbt;

import android.app.ActivityManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.AbstractC0078r;
import androidx.appcompat.app.AppCompatActivity;
import com.sekolah.cbt.MiniGameActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import p000a.AbstractC0000a;
import p022c6.AbstractC0564a;
import p022c6.AbstractC0567d;
import p025d0.C0683m;
import p040f.C0765d;
import p040f.C0771g;
import p040f.DialogC0773h;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p093l5.C1381d;
import p093l5.C1386i;
import p101m5.AbstractC1447m;
import p186y5.InterfaceC2208a;
import p186y5.InterfaceC2210c;
import p186y5.InterfaceC2212e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MiniGameActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private final Handler bgHandler;
    private final HandlerThread bgThread;
    private String exitPasswordAdmin = "adminsman120262027";
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final List<String> ignoredPrefixes;
    private boolean isBypassingForDialog;
    private boolean isBypassingForLockTask;
    private boolean isMonitoringReady;
    private boolean isPasswordUnlocked;
    private boolean isShowingDialog;
    private boolean isViolationActive;
    private FrameLayout mainContainer;
    private Runnable strictSecurityCheckRunnable;

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.MiniGameActivity$launchPongGameEngine$1 */
    public static final class C06221 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ Button $btnRestart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06221(Button button) {
            super(0);
            this.$btnRestart = button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Button button) {
            AbstractC2326h.m5099e("$btnRestart", button);
            button.setText("GAME OVER! MULAI ULANG");
            button.setBackgroundColor(Color.parseColor("#EF4444"));
            button.setVisibility(0);
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5116invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5116invoke() {
            MiniGameActivity.this.runOnUiThread(new RunnableC0669z(this.$btnRestart, 0));
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.MiniGameActivity$launchSnakeGameEngine$1 */
    public static final class C06231 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ Button $btnRestart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06231(Button button) {
            super(0);
            this.$btnRestart = button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Button button) {
            AbstractC2326h.m5099e("$btnRestart", button);
            button.setText("GAME OVER! MULAI ULANG");
            button.setBackgroundColor(Color.parseColor("#EF4444"));
            button.setVisibility(0);
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5117invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5117invoke() {
            MiniGameActivity.this.runOnUiThread(new RunnableC0669z(this.$btnRestart, 1));
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.MiniGameActivity$launchSudokuGameEngine$1 */
    public static final class C06251 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ Button $btnRestart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06251(Button button) {
            super(0);
            this.$btnRestart = button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Button button) {
            AbstractC2326h.m5099e("$btnRestart", button);
            button.setText("SELAMAT! MAIN LAGI");
            button.setBackgroundColor(Color.parseColor("#16A34A"));
            button.setVisibility(0);
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5118invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5118invoke() {
            MiniGameActivity.this.runOnUiThread(new RunnableC0669z(this.$btnRestart, 2));
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.MiniGameActivity$launchTetrisGameEngine$1 */
    public static final class C06261 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ Button $btnRestart;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06261(Button button) {
            super(0);
            this.$btnRestart = button;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(Button button) {
            AbstractC2326h.m5099e("$btnRestart", button);
            button.setText("GAME OVER! RESTART");
            button.setBackgroundColor(Color.parseColor("#EF4444"));
            button.setVisibility(0);
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5119invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5119invoke() {
            MiniGameActivity.this.runOnUiThread(new RunnableC0669z(this.$btnRestart, 3));
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.MiniGameActivity$startStrictSecurityMonitoring$1 */
    public static final class RunnableC06281 implements Runnable {
        public RunnableC06281() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void run$lambda$1(final MiniGameActivity miniGameActivity) throws PackageManager.NameNotFoundException {
            AbstractC2326h.m5099e("this$0", miniGameActivity);
            final boolean zDetectForeignForegroundApp = miniGameActivity.detectForeignForegroundApp();
            miniGameActivity.runOnUiThread(new Runnable() { // from class: com.sekolah.cbt.c0
                @Override // java.lang.Runnable
                public final void run() {
                    MiniGameActivity.RunnableC06281.run$lambda$1$lambda$0(miniGameActivity, zDetectForeignForegroundApp);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void run$lambda$1$lambda$0(MiniGameActivity miniGameActivity, boolean z6) {
            AbstractC2326h.m5099e("this$0", miniGameActivity);
            if (miniGameActivity.isPasswordUnlocked || miniGameActivity.isShowingDialog || miniGameActivity.isBypassingForDialog || miniGameActivity.isBypassingForLockTask) {
                return;
            }
            if (miniGameActivity.isAppInLockTaskMode() && miniGameActivity.hasWindowFocus() && !z6) {
                return;
            }
            miniGameActivity.handleViolationOccurred();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!MiniGameActivity.this.isPasswordUnlocked && !MiniGameActivity.this.isShowingDialog && !MiniGameActivity.this.isBypassingForDialog && !MiniGameActivity.this.isBypassingForLockTask) {
                MiniGameActivity.this.bgHandler.post(new RunnableC0666w(MiniGameActivity.this, 2));
            }
            MiniGameActivity.this.handler.postDelayed(this, 1000L);
        }
    }

    public MiniGameActivity() {
        HandlerThread handlerThread = new HandlerThread("cbt-monitor");
        handlerThread.start();
        this.bgThread = handlerThread;
        this.bgHandler = new Handler(handlerThread.getLooper());
        this.ignoredPrefixes = AbstractC1447m.m3544V("com.android.systemui", "com.android.launcher", "com.android.inputmethod", "com.google.android.inputmethod", "com.google.android.apps.nexuslauncher", "com.miui.home", "com.miui.securitycenter", "com.sec.android.app.launcher", "com.samsung.android.game", "android");
    }

    private final LinearLayout createGameCard(String str, String str2, InterfaceC2208a interfaceC2208a) {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(28, 24, 28, 24);
        linearLayout.setBackgroundColor(Color.parseColor("#1E293B"));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.bottomMargin = 14;
        linearLayout.setLayoutParams(layoutParams);
        linearLayout.setOnClickListener(new ViewOnClickListenerC0660t(3, interfaceC2208a));
        TextView textView = new TextView(linearLayout.getContext());
        textView.setText(str);
        textView.setTextSize(16.0f);
        textView.setTextColor(Color.parseColor(str2));
        linearLayout.addView(textView);
        return linearLayout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createGameCard$lambda$17$lambda$15(InterfaceC2208a interfaceC2208a, View view) {
        AbstractC2326h.m5099e("$onClick", interfaceC2208a);
        interfaceC2208a.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean detectForeignForegroundApp() throws PackageManager.NameNotFoundException {
        try {
            Object systemService = getSystemService("usagestats");
            UsageStatsManager usageStatsManager = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
            if (usageStatsManager != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jCurrentTimeMillis - 1000, jCurrentTimeMillis);
                UsageEvents.Event event = new UsageEvents.Event();
                String packageName = HttpUrl.FRAGMENT_ENCODE_SET;
                long timeStamp = 0;
                while (usageEventsQueryEvents.hasNextEvent()) {
                    usageEventsQueryEvents.getNextEvent(event);
                    if (event.getEventType() == 1 || event.getEventType() == 1) {
                        if (event.getTimeStamp() >= timeStamp) {
                            timeStamp = event.getTimeStamp();
                            packageName = event.getPackageName();
                            AbstractC2326h.m5098d("getPackageName(...)", packageName);
                        }
                    }
                }
                if (packageName.length() != 0 && !packageName.equals(getPackageName())) {
                    List<String> list = this.ignoredPrefixes;
                    if (list == null || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (AbstractC0978l.m2731t0(packageName, (String) it.next(), false)) {
                            }
                        }
                    }
                    try {
                        ApplicationInfo applicationInfo = getPackageManager().getApplicationInfo(packageName, 0);
                        AbstractC2326h.m5098d("getApplicationInfo(...)", applicationInfo);
                        getPackageManager().getApplicationLabel(applicationInfo).toString();
                    } catch (Exception unused) {
                    }
                    return true;
                }
            }
            return false;
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }

    private final void exitToLogin() {
        ExamState.INSTANCE.resetAll();
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().clear().commit();
        new UserSession(this).clearSession();
        Runnable runnable = this.strictSecurityCheckRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        stopAlarmService();
        try {
            stopLockTask();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        Intent intent = new Intent(this, (Class<?>) LoginActivity.class);
        intent.setFlags(335577088);
        startActivity(intent);
        finish();
    }

    private final void forceLockTask() {
        if (isAppInLockTaskMode() || this.isPasswordUnlocked) {
            return;
        }
        try {
            startLockTask();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private final String getSavedExitPassword() {
        String string = getSharedPreferences("CBT_APP_SETTINGS", 0).getString("admin_exit_password", HttpUrl.FRAGMENT_ENCODE_SET);
        ExamState examState = ExamState.INSTANCE;
        String exitPassword = examState.getExitPassword();
        return (exitPassword == null || exitPassword.length() == 0) ? (string == null || string.length() == 0) ? "adminsman120262027" : string : examState.getExitPassword();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleViolationOccurred() {
        if (!this.isMonitoringReady || this.isPasswordUnlocked || this.isViolationActive || this.isBypassingForDialog || this.isBypassingForLockTask) {
            return;
        }
        this.isViolationActive = true;
        FrameLayout frameLayout = this.mainContainer;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.setVisibility(4);
        triggerViolationAlarm();
        showFreezeDialogInternal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAppInLockTaskMode() {
        Object systemService = getSystemService("activity");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.ActivityManager", systemService);
        return ((ActivityManager) systemService).getLockTaskModeState() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchPongGameEngine() {
        FrameLayout frameLayout = this.mainContainer;
        AttributeSet attributeSet = null;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(24, 20, 24, 12);
        Button button = new Button(this);
        button.setText("← Menu");
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#334155"));
        button.setOnClickListener(new ViewOnClickListenerC0661u(this, 1));
        TextView textView = new TextView(this);
        textView.setText("LVL 1 | SKOR: 0");
        textView.setTextSize(15.0f);
        textView.setTextColor(Color.parseColor("#F59E0B"));
        textView.setGravity(8388613);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(button);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        final PongGameEngine pongGameEngine = new PongGameEngine(this, attributeSet, 6, 0);
        pongGameEngine.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        pongGameEngine.setOnScoreUpdated(new MiniGameActivity$launchPongGameEngine$pongEngine$1$1(this, textView));
        Button button2 = new Button(this);
        button2.setText("▶ MULAI GAME");
        button2.setTextSize(16.0f);
        button2.setTextColor(-1);
        button2.setBackgroundColor(Color.parseColor("#F59E0B"));
        button2.setPadding(40, 20, 40, 20);
        button2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        pongGameEngine.setOnGameOver(new C06221(button2));
        button2.setOnClickListener(new ViewOnClickListenerC0665v(button2, pongGameEngine, 1));
        frameLayout2.addView(pongGameEngine);
        frameLayout2.addView(button2);
        linearLayout.addView(frameLayout2);
        pongGameEngine.setOnTouchListener(new View.OnTouchListener() { // from class: com.sekolah.cbt.x
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return MiniGameActivity.launchPongGameEngine$lambda$27(pongGameEngine, view, motionEvent);
            }
        });
        FrameLayout frameLayout3 = this.mainContainer;
        if (frameLayout3 != null) {
            frameLayout3.addView(linearLayout);
        } else {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPongGameEngine$lambda$21$lambda$20(MiniGameActivity miniGameActivity, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.showMainMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchPongGameEngine$lambda$26(Button button, PongGameEngine pongGameEngine, View view) {
        AbstractC2326h.m5099e("$btnRestart", button);
        AbstractC2326h.m5099e("$pongEngine", pongGameEngine);
        button.setVisibility(8);
        PongGameEngine$gameLoop$1 pongGameEngine$gameLoop$1 = pongGameEngine.f4084i0;
        Handler handler = pongGameEngine.f4075e;
        pongGameEngine.f4051F = 0;
        pongGameEngine.f4052G = 1;
        pongGameEngine.f4096u = 0;
        pongGameEngine.f4095t = 0.0f;
        pongGameEngine.f4087l = pongGameEngine.m2147c();
        pongGameEngine.f4097v = false;
        pongGameEngine.f4098w = false;
        pongGameEngine.f4099x = 0;
        pongGameEngine.f4100y = 0;
        pongGameEngine.f4101z = 0;
        pongGameEngine.f4046A = 0;
        pongGameEngine.f4047B = 0;
        pongGameEngine.f4048C = 0;
        pongGameEngine.f4049D = 0;
        pongGameEngine.f4050E = 0;
        pongGameEngine.f4053H.clear();
        pongGameEngine.f4054I.clear();
        pongGameEngine.f4055J.clear();
        pongGameEngine.f4056K.clear();
        pongGameEngine.f4089n.clear();
        for (int i7 = 1; i7 < 4; i7++) {
            pongGameEngine.m2152i((i7 * pongGameEngine.f4094s) + (-pongGameEngine.f4092q));
        }
        pongGameEngine.m2151h();
        pongGameEngine.f4077f = true;
        handler.removeCallbacks(pongGameEngine$gameLoop$1);
        handler.post(pongGameEngine$gameLoop$1);
        InterfaceC2212e interfaceC2212e = pongGameEngine.f4071c;
        if (interfaceC2212e != null) {
            interfaceC2212e.invoke(Integer.valueOf(pongGameEngine.f4052G), Integer.valueOf(pongGameEngine.f4051F));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean launchPongGameEngine$lambda$27(PongGameEngine pongGameEngine, View view, MotionEvent motionEvent) {
        AbstractC2326h.m5099e("$pongEngine", pongGameEngine);
        if (motionEvent.getAction() != 2 && motionEvent.getAction() != 0) {
            return true;
        }
        float x5 = motionEvent.getX();
        float f7 = pongGameEngine.f4087l;
        pongGameEngine.f4085j = AbstractC0000a.m31q(x5 - (f7 / 2.0f), 0.0f, Math.max(0.0f, pongGameEngine.f4081h - f7));
        if (pongGameEngine.f4047B <= 0) {
            return true;
        }
        pongGameEngine.f4047B = 0;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchSnakeGameEngine() {
        FrameLayout frameLayout = this.mainContainer;
        AttributeSet attributeSet = null;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(24, 20, 24, 12);
        Button button = new Button(this);
        button.setText("← Menu");
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#334155"));
        button.setOnClickListener(new ViewOnClickListenerC0661u(this, 4));
        TextView textView = new TextView(this);
        textView.setText("SKOR: 0");
        textView.setTextSize(16.0f);
        textView.setTextColor(Color.parseColor("#10B981"));
        textView.setGravity(8388613);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(button);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        final CyberSnakeEngine cyberSnakeEngine = new CyberSnakeEngine(this, attributeSet, 6, 0);
        cyberSnakeEngine.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        cyberSnakeEngine.setOnScoreUpdated(new MiniGameActivity$launchSnakeGameEngine$snakeEngine$1$1(this, textView));
        Button button2 = new Button(this);
        button2.setText("▶ MULAI GAME");
        button2.setTextSize(16.0f);
        button2.setTextColor(-1);
        button2.setBackgroundColor(Color.parseColor("#10B981"));
        button2.setPadding(40, 20, 40, 20);
        button2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        cyberSnakeEngine.setOnGameOver(new C06231(button2));
        button2.setOnClickListener(new ViewOnClickListenerC0665v(button2, cyberSnakeEngine, 2));
        frameLayout2.addView(cyberSnakeEngine);
        frameLayout2.addView(button2);
        linearLayout.addView(frameLayout2);
        cyberSnakeEngine.setOnTouchListener(new View.OnTouchListener() { // from class: com.sekolah.cbt.MiniGameActivity.launchSnakeGameEngine.3
            private float downX;
            private float downY;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view, MotionEvent motionEvent) {
                AbstractC2326h.m5099e("event", motionEvent);
                if (motionEvent.getAction() == 0) {
                    this.downX = motionEvent.getX();
                    this.downY = motionEvent.getY();
                    return true;
                }
                if (motionEvent.getAction() == 1) {
                    float x5 = motionEvent.getX() - this.downX;
                    float y6 = motionEvent.getY() - this.downY;
                    if (Math.abs(x5) > Math.abs(y6)) {
                        if (x5 > 40.0f) {
                            cyberSnakeEngine.setDirection(1, 0);
                        } else if (x5 < -40.0f) {
                            cyberSnakeEngine.setDirection(-1, 0);
                        }
                    } else if (y6 > 40.0f) {
                        cyberSnakeEngine.setDirection(0, 1);
                    } else if (y6 < -40.0f) {
                        cyberSnakeEngine.setDirection(0, -1);
                    }
                }
                return true;
            }
        });
        FrameLayout frameLayout3 = this.mainContainer;
        if (frameLayout3 != null) {
            frameLayout3.addView(linearLayout);
        } else {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSnakeGameEngine$lambda$49$lambda$48(MiniGameActivity miniGameActivity, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.showMainMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSnakeGameEngine$lambda$54(Button button, CyberSnakeEngine cyberSnakeEngine, View view) {
        C1381d c1381d;
        AbstractC2326h.m5099e("$btnRestart", button);
        AbstractC2326h.m5099e("$snakeEngine", cyberSnakeEngine);
        button.setVisibility(8);
        CyberSnakeEngine$gameRunnable$1 cyberSnakeEngine$gameRunnable$1 = cyberSnakeEngine.f4026i0;
        Handler handler = cyberSnakeEngine.f4024h0;
        int i7 = cyberSnakeEngine.f4017e;
        int i8 = i7 / 2;
        int i9 = cyberSnakeEngine.f4019f;
        int i10 = i9 / 2;
        ArrayList arrayList = cyberSnakeEngine.f4021g;
        arrayList.clear();
        arrayList.add(new C1381d(Integer.valueOf(i8), Integer.valueOf(i10)));
        arrayList.add(new C1381d(Integer.valueOf(i8 - 1), Integer.valueOf(i10)));
        arrayList.add(new C1381d(Integer.valueOf(i8 - 2), Integer.valueOf(i10)));
        cyberSnakeEngine.f4032o = new C1381d(1, 0);
        cyberSnakeEngine.f4033p = new C1381d(1, 0);
        cyberSnakeEngine.f3990C = 0;
        cyberSnakeEngine.f3992E = cyberSnakeEngine.f3991D;
        cyberSnakeEngine.f4038u = 0;
        cyberSnakeEngine.f4039v = 0;
        cyberSnakeEngine.f4025i = null;
        cyberSnakeEngine.f4027j = 0;
        cyberSnakeEngine.f4028k = 0;
        cyberSnakeEngine.f4029l = -1;
        cyberSnakeEngine.f4030m = -1;
        cyberSnakeEngine.f4031n = 0;
        cyberSnakeEngine.f4041x = 0;
        cyberSnakeEngine.f4042y = 0;
        cyberSnakeEngine.f4043z = 0;
        cyberSnakeEngine.f3988A = 1.0f;
        cyberSnakeEngine.f3989B.clear();
        ArrayList arrayList2 = cyberSnakeEngine.f4023h;
        arrayList2.clear();
        int iMo1794c = AbstractC0567d.f3050d.mo1794c(4, 7);
        for (int i11 = 0; i11 < iMo1794c; i11++) {
            do {
                AbstractC0564a abstractC0564a = AbstractC0567d.f3050d;
                c1381d = new C1381d(Integer.valueOf(abstractC0564a.mo1794c(1, i7 - 1)), Integer.valueOf(abstractC0564a.mo1794c(1, i9 - 1)));
            } while (arrayList.contains(c1381d));
            arrayList2.add(c1381d);
        }
        cyberSnakeEngine.m2084a();
        InterfaceC2210c interfaceC2210c = cyberSnakeEngine.f4013c;
        if (interfaceC2210c != null) {
            interfaceC2210c.invoke(Integer.valueOf(cyberSnakeEngine.f3990C));
        }
        cyberSnakeEngine.f3993F = true;
        handler.removeCallbacks(cyberSnakeEngine$gameRunnable$1);
        handler.post(cyberSnakeEngine$gameRunnable$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchSudokuGameEngine() {
        FrameLayout frameLayout = this.mainContainer;
        AttributeSet attributeSet = null;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setBackgroundColor(Color.parseColor("#F8FAFC"));
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(24, 20, 24, 12);
        Button button = new Button(this);
        button.setText("← Menu");
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#475569"));
        button.setOnClickListener(new ViewOnClickListenerC0661u(this, 0));
        TextView textView = new TextView(this);
        textView.setText("SUDOKU PUZZLE");
        textView.setTextSize(16.0f);
        textView.setTextColor(Color.parseColor("#0284C7"));
        textView.setGravity(8388613);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(button);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        SudokuGameEngine sudokuGameEngine = new SudokuGameEngine(this, attributeSet, 6, 0);
        sudokuGameEngine.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        sudokuGameEngine.setOnScoreUpdated(new MiniGameActivity$launchSudokuGameEngine$sudokuEngine$1$1(this, textView));
        Button button2 = new Button(this);
        button2.setText("▶ MULAI GAME");
        button2.setTextSize(16.0f);
        button2.setTextColor(-1);
        button2.setBackgroundColor(Color.parseColor("#0284C7"));
        button2.setPadding(40, 20, 40, 20);
        button2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        sudokuGameEngine.setOnGameOver(new C06251(button2));
        button2.setOnClickListener(new ViewOnClickListenerC0665v(button2, sudokuGameEngine, 0));
        frameLayout2.addView(sudokuGameEngine);
        frameLayout2.addView(button2);
        linearLayout.addView(frameLayout2);
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        linearLayout3.setPadding(8, 12, 8, 20);
        for (int i7 = 1; i7 < 10; i7++) {
            Button button3 = new Button(this);
            button3.setText(String.valueOf(i7));
            button3.setTextSize(18.0f);
            button3.setTextColor(Color.parseColor("#0F172A"));
            button3.setBackgroundColor(Color.parseColor("#E2E8F0"));
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2, 1.0f);
            layoutParams.setMarginEnd(4);
            button3.setLayoutParams(layoutParams);
            button3.setOnClickListener(new ViewOnClickListenerC0639e(sudokuGameEngine, i7, 1));
            linearLayout3.addView(button3);
        }
        linearLayout.addView(linearLayout3);
        FrameLayout frameLayout3 = this.mainContainer;
        if (frameLayout3 == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout3.addView(linearLayout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSudokuGameEngine$lambda$58$lambda$57(MiniGameActivity miniGameActivity, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.showMainMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSudokuGameEngine$lambda$63(Button button, SudokuGameEngine sudokuGameEngine, View view) {
        AbstractC2326h.m5099e("$btnRestart", button);
        AbstractC2326h.m5099e("$sudokuEngine", sudokuGameEngine);
        button.setVisibility(8);
        for (int i7 = 0; i7 < 9; i7++) {
            for (int i8 = 0; i8 < 9; i8++) {
                int[] iArr = sudokuGameEngine.f4142e[i7];
                int[] iArr2 = sudokuGameEngine.f4147j[i7];
                iArr[i8] = iArr2[i8];
                sudokuGameEngine.f4143f[i7][i8] = iArr2[i8] != 0;
            }
        }
        sudokuGameEngine.f4144g = -1;
        sudokuGameEngine.f4145h = -1;
        sudokuGameEngine.invalidate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchSudokuGameEngine$lambda$67$lambda$66(SudokuGameEngine sudokuGameEngine, int i7, View view) {
        int i8;
        AbstractC2326h.m5099e("$sudokuEngine", sudokuGameEngine);
        int[][] iArr = sudokuGameEngine.f4142e;
        int i9 = sudokuGameEngine.f4144g;
        if (i9 == -1 || (i8 = sudokuGameEngine.f4145h) == -1 || sudokuGameEngine.f4143f[i9][i8]) {
            return;
        }
        iArr[i9][i8] = i7;
        sudokuGameEngine.invalidate();
        boolean z6 = true;
        for (int i10 = 0; i10 < 9; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 >= 9) {
                    break;
                }
                if (iArr[i10][i11] == 0) {
                    z6 = false;
                    break;
                }
                i11++;
            }
        }
        if (z6) {
            InterfaceC2210c interfaceC2210c = sudokuGameEngine.f4140c;
            if (interfaceC2210c != null) {
                interfaceC2210c.invoke(1000);
            }
            InterfaceC2208a interfaceC2208a = sudokuGameEngine.f4141d;
            if (interfaceC2208a != null) {
                interfaceC2208a.invoke();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void launchTetrisGameEngine() {
        FrameLayout frameLayout = this.mainContainer;
        AttributeSet attributeSet = null;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setOrientation(0);
        linearLayout2.setPadding(24, 20, 24, 12);
        Button button = new Button(this);
        button.setText("← Menu");
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#334155"));
        button.setOnClickListener(new ViewOnClickListenerC0661u(this, 3));
        TextView textView = new TextView(this);
        textView.setText("SKOR: 0");
        textView.setTextSize(16.0f);
        textView.setTextColor(Color.parseColor("#6366F1"));
        textView.setGravity(8388613);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        linearLayout2.addView(button);
        linearLayout2.addView(textView);
        linearLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(this);
        frameLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, 0, 1.0f));
        final TetrisGameEngine tetrisGameEngine = new TetrisGameEngine(this, attributeSet, 6, 0);
        tetrisGameEngine.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        tetrisGameEngine.setOnScoreUpdated(new MiniGameActivity$launchTetrisGameEngine$tetrisEngine$1$1(this, textView));
        Button button2 = new Button(this);
        button2.setText("▶ MULAI GAME");
        button2.setTextSize(16.0f);
        button2.setTextColor(-1);
        button2.setBackgroundColor(Color.parseColor("#6366F1"));
        button2.setPadding(40, 20, 40, 20);
        button2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        tetrisGameEngine.setOnGameOver(new C06261(button2));
        button2.setOnClickListener(new ViewOnClickListenerC0665v(button2, tetrisGameEngine, 3));
        LinearLayout linearLayout3 = new LinearLayout(this);
        linearLayout3.setOrientation(0);
        linearLayout3.setGravity(17);
        linearLayout3.setPadding(12, 12, 12, 20);
        Button button3 = new Button(this);
        button3.setText("◄");
        final int i7 = 0;
        button3.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        MiniGameActivity.launchTetrisGameEngine$lambda$39$lambda$38(tetrisGameEngine, view);
                        break;
                    case 1:
                        MiniGameActivity.launchTetrisGameEngine$lambda$41$lambda$40(tetrisGameEngine, view);
                        break;
                    case 2:
                        MiniGameActivity.launchTetrisGameEngine$lambda$43$lambda$42(tetrisGameEngine, view);
                        break;
                    default:
                        MiniGameActivity.launchTetrisGameEngine$lambda$45$lambda$44(tetrisGameEngine, view);
                        break;
                }
            }
        });
        Button button4 = new Button(this);
        button4.setText("🔄 ROTATE");
        final int i8 = 1;
        button4.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        MiniGameActivity.launchTetrisGameEngine$lambda$39$lambda$38(tetrisGameEngine, view);
                        break;
                    case 1:
                        MiniGameActivity.launchTetrisGameEngine$lambda$41$lambda$40(tetrisGameEngine, view);
                        break;
                    case 2:
                        MiniGameActivity.launchTetrisGameEngine$lambda$43$lambda$42(tetrisGameEngine, view);
                        break;
                    default:
                        MiniGameActivity.launchTetrisGameEngine$lambda$45$lambda$44(tetrisGameEngine, view);
                        break;
                }
            }
        });
        Button button5 = new Button(this);
        button5.setText("►");
        final int i9 = 2;
        button5.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        MiniGameActivity.launchTetrisGameEngine$lambda$39$lambda$38(tetrisGameEngine, view);
                        break;
                    case 1:
                        MiniGameActivity.launchTetrisGameEngine$lambda$41$lambda$40(tetrisGameEngine, view);
                        break;
                    case 2:
                        MiniGameActivity.launchTetrisGameEngine$lambda$43$lambda$42(tetrisGameEngine, view);
                        break;
                    default:
                        MiniGameActivity.launchTetrisGameEngine$lambda$45$lambda$44(tetrisGameEngine, view);
                        break;
                }
            }
        });
        Button button6 = new Button(this);
        button6.setText("▼");
        final int i10 = 3;
        button6.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.y
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i10) {
                    case 0:
                        MiniGameActivity.launchTetrisGameEngine$lambda$39$lambda$38(tetrisGameEngine, view);
                        break;
                    case 1:
                        MiniGameActivity.launchTetrisGameEngine$lambda$41$lambda$40(tetrisGameEngine, view);
                        break;
                    case 2:
                        MiniGameActivity.launchTetrisGameEngine$lambda$43$lambda$42(tetrisGameEngine, view);
                        break;
                    default:
                        MiniGameActivity.launchTetrisGameEngine$lambda$45$lambda$44(tetrisGameEngine, view);
                        break;
                }
            }
        });
        linearLayout3.addView(button3);
        linearLayout3.addView(button4);
        linearLayout3.addView(button5);
        linearLayout3.addView(button6);
        frameLayout2.addView(tetrisGameEngine);
        frameLayout2.addView(button2);
        linearLayout.addView(frameLayout2);
        linearLayout.addView(linearLayout3);
        FrameLayout frameLayout3 = this.mainContainer;
        if (frameLayout3 != null) {
            frameLayout3.addView(linearLayout);
        } else {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$31$lambda$30(MiniGameActivity miniGameActivity, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.showMainMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$36(Button button, TetrisGameEngine tetrisGameEngine, View view) {
        AbstractC2326h.m5099e("$btnRestart", button);
        AbstractC2326h.m5099e("$tetrisEngine", tetrisGameEngine);
        button.setVisibility(8);
        tetrisGameEngine.m2181g();
        tetrisGameEngine.m2181g();
        tetrisGameEngine.f4174s = true;
        Handler handler = tetrisGameEngine.f4156G;
        TetrisGameEngine$gameRunnable$1 tetrisGameEngine$gameRunnable$1 = tetrisGameEngine.f4157H;
        handler.removeCallbacks(tetrisGameEngine$gameRunnable$1);
        handler.post(tetrisGameEngine$gameRunnable$1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$39$lambda$38(TetrisGameEngine tetrisGameEngine, View view) {
        AbstractC2326h.m5099e("$tetrisEngine", tetrisGameEngine);
        tetrisGameEngine.m2178d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$41$lambda$40(TetrisGameEngine tetrisGameEngine, View view) {
        AbstractC2326h.m5099e("$tetrisEngine", tetrisGameEngine);
        tetrisGameEngine.m2182h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$43$lambda$42(TetrisGameEngine tetrisGameEngine, View view) {
        AbstractC2326h.m5099e("$tetrisEngine", tetrisGameEngine);
        tetrisGameEngine.m2179e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void launchTetrisGameEngine$lambda$45$lambda$44(TetrisGameEngine tetrisGameEngine, View view) {
        AbstractC2326h.m5099e("$tetrisEngine", tetrisGameEngine);
        tetrisGameEngine.m2177c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MiniGameActivity miniGameActivity) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.isMonitoringReady = true;
        miniGameActivity.startStrictSecurityMonitoring();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showExitPasswordDialog() {
        if (this.isShowingDialog || isFinishing() || isDestroyed()) {
            return;
        }
        this.isShowingDialog = true;
        this.isBypassingForDialog = true;
        C0683m c0683m = new C0683m(this);
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setPadding(50, 40, 50, 40);
        linearLayout.setBackgroundColor(Color.parseColor("#1E293B"));
        TextView textView = new TextView(this);
        textView.setText("Masukkan Password");
        textView.setTextSize(18.0f);
        textView.setTextColor(-1);
        textView.setPadding(0, 0, 0, 24);
        EditText editText = new EditText(this);
        editText.setHint("Password");
        editText.setHintTextColor(Color.parseColor("#9CA3AF"));
        editText.setTextColor(-16777216);
        editText.setBackgroundColor(-1);
        editText.setPadding(32, 24, 32, 24);
        editText.setInputType(129);
        linearLayout.addView(textView);
        linearLayout.addView(editText);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4855p = linearLayout;
        c0765d.f4851l = false;
        DialogInterfaceOnClickListenerC0658r dialogInterfaceOnClickListenerC0658r = new DialogInterfaceOnClickListenerC0658r(editText, this, 1);
        c0765d.f4847h = "Buka Kunci";
        c0765d.f4848i = dialogInterfaceOnClickListenerC0658r;
        DialogInterfaceOnClickListenerC0657q dialogInterfaceOnClickListenerC0657q = new DialogInterfaceOnClickListenerC0657q(this, 1);
        c0765d.f4849j = "Batal";
        c0765d.f4850k = dialogInterfaceOnClickListenerC0657q;
        DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        C0771g c0771g = dialogC0773hM2192b.f4901h;
        try {
            AbstractC0000a.m35s0(dialogC0773hM2192b, this);
        } catch (Exception e7) {
            e7.printStackTrace();
            this.isShowingDialog = false;
            this.isBypassingForDialog = false;
        }
        Button button = c0771g.f4878i;
        if (button != null) {
            button.setTextColor(Color.parseColor("#38BDF8"));
        }
        Button button2 = c0771g.f4881l;
        if (button2 != null) {
            button2.setTextColor(Color.parseColor("#EF4444"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitPasswordDialog$lambda$71(EditText editText, MiniGameActivity miniGameActivity, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("$etInputPassword", editText);
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        if (!AbstractC2326h.m5095a(AbstractC0970d.m2715N0(editText.getText().toString()).toString(), miniGameActivity.getSavedExitPassword())) {
            Toast.makeText(miniGameActivity, "Password Salah!", 0).show();
            miniGameActivity.isShowingDialog = false;
            miniGameActivity.isBypassingForDialog = false;
        } else {
            miniGameActivity.isPasswordUnlocked = true;
            miniGameActivity.isShowingDialog = false;
            miniGameActivity.isBypassingForDialog = false;
            dialogInterface.dismiss();
            miniGameActivity.exitToLogin();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitPasswordDialog$lambda$72(MiniGameActivity miniGameActivity, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.isShowingDialog = false;
        miniGameActivity.isBypassingForDialog = false;
        dialogInterface.dismiss();
        miniGameActivity.forceLockTask();
    }

    private final void showFreezeDialogInternal() {
        this.isShowingDialog = true;
        this.isBypassingForDialog = true;
        View viewInflate = getLayoutInflater().inflate(R.layout.overlay_freeze_screen, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etFreezeExitPassword);
        Button button = (Button) viewInflate.findViewById(R.id.btnFreezeUnlock);
        editText.setTextColor(-16777216);
        editText.setHintTextColor(Color.parseColor("#9CA3AF"));
        editText.setBackgroundColor(-1);
        C0683m c0683m = new C0683m(this, android.R.style.Theme.Black.NoTitleBar.Fullscreen);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4855p = viewInflate;
        c0765d.f4851l = false;
        DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        button.setOnClickListener(new ViewOnClickListenerC0645h(editText, this, dialogC0773hM2192b, 2));
        try {
            AbstractC0000a.m35s0(dialogC0773hM2192b, this);
        } catch (Exception e7) {
            e7.printStackTrace();
            this.isShowingDialog = false;
            this.isBypassingForDialog = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFreezeDialogInternal$lambda$5(EditText editText, MiniGameActivity miniGameActivity, DialogC0773h dialogC0773h, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        if (!AbstractC2326h.m5095a(AbstractC0970d.m2715N0(editText.getText().toString()).toString(), miniGameActivity.getSavedExitPassword())) {
            Toast.makeText(miniGameActivity, "Password Salah!", 0).show();
            return;
        }
        miniGameActivity.isBypassingForLockTask = true;
        miniGameActivity.stopAlarmService();
        miniGameActivity.isViolationActive = false;
        miniGameActivity.isShowingDialog = false;
        miniGameActivity.isBypassingForDialog = false;
        FrameLayout frameLayout = miniGameActivity.mainContainer;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.setVisibility(0);
        dialogC0773h.dismiss();
        miniGameActivity.forceLockTask();
        miniGameActivity.handler.postDelayed(new RunnableC0666w(miniGameActivity, 1), 1500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFreezeDialogInternal$lambda$5$lambda$4(MiniGameActivity miniGameActivity) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.isBypassingForLockTask = false;
        if (miniGameActivity.isAppInLockTaskMode() || miniGameActivity.isPasswordUnlocked) {
            return;
        }
        miniGameActivity.handleViolationOccurred();
    }

    private final void showMainMenu() {
        FrameLayout frameLayout = this.mainContainer;
        if (frameLayout == null) {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
        frameLayout.removeAllViews();
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setPadding(40, 40, 40, 40);
        TextView textView = new TextView(this);
        textView.setText("🎮 TERIMA KASIH");
        textView.setTextSize(24.0f);
        textView.setTextColor(Color.parseColor("#38BDF8"));
        textView.setGravity(17);
        TextView textView2 = new TextView(this);
        textView2.setText("Ujian Selesai! Silakan menunggu rilis password keluar dari pengawas.");
        textView2.setTextSize(12.0f);
        textView2.setTextColor(Color.parseColor("#94A3B8"));
        textView2.setGravity(17);
        textView2.setPadding(0, 8, 0, 32);
        linearLayout.addView(textView);
        linearLayout.addView(textView2);
        View viewCreateGameCard = createGameCard("🏓 Pingpong Destruction", "#F59E0B", new MiniGameActivity$showMainMenu$btnPong$1(this));
        View viewCreateGameCard2 = createGameCard("🧩 Tetris", "#6366F1", new MiniGameActivity$showMainMenu$btnTetris$1(this));
        View viewCreateGameCard3 = createGameCard("🐍 Cyber Snake", "#10B981", new MiniGameActivity$showMainMenu$btnSnake$1(this));
        View viewCreateGameCard4 = createGameCard("🔢 Sudoku Master", "#EC4899", new MiniGameActivity$showMainMenu$btnSudoku$1(this));
        Button button = new Button(this);
        button.setText("🔒 Keluar");
        button.setTextSize(14.0f);
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#EF4444"));
        button.setPadding(0, 20, 0, 20);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.topMargin = 24;
        button.setLayoutParams(layoutParams);
        button.setOnClickListener(new ViewOnClickListenerC0661u(this, 2));
        linearLayout.addView(viewCreateGameCard);
        linearLayout.addView(viewCreateGameCard2);
        linearLayout.addView(viewCreateGameCard3);
        linearLayout.addView(viewCreateGameCard4);
        linearLayout.addView(button);
        FrameLayout frameLayout2 = this.mainContainer;
        if (frameLayout2 != null) {
            frameLayout2.addView(linearLayout);
        } else {
            AbstractC2326h.m5102h("mainContainer");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showMainMenu$lambda$13$lambda$12(MiniGameActivity miniGameActivity, View view) {
        AbstractC2326h.m5099e("this$0", miniGameActivity);
        miniGameActivity.showExitPasswordDialog();
    }

    private final void startStrictSecurityMonitoring() {
        RunnableC06281 runnableC06281 = new RunnableC06281();
        this.strictSecurityCheckRunnable = runnableC06281;
        this.handler.postDelayed(runnableC06281, 1000L);
    }

    private final void stopAlarmService() {
        try {
            Intent intent = new Intent(this, (Class<?>) AlarmService.class);
            intent.setAction("STOP_ALARM");
            startService(intent);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private final void triggerViolationAlarm() {
        try {
            Object systemService = getSystemService("audio");
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
            AudioManager audioManager = (AudioManager) systemService;
            audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        try {
            Intent intent = new Intent(this, (Class<?>) AlarmService.class);
            intent.setAction("START_ALARM");
            if (Build.VERSION.SDK_INT >= 26) {
                startForegroundService(intent);
            } else {
                startService(intent);
            }
        } catch (Exception e8) {
            e8.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        AbstractC2326h.m5099e("ev", motionEvent);
        if ((motionEvent.getFlags() & 1) == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (!this.isViolationActive && !this.isPasswordUnlocked && !this.isBypassingForLockTask && !this.isBypassingForDialog) {
            handleViolationOccurred();
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(8192, 8192);
        getWindow().addFlags(128);
        this.exitPasswordAdmin = getSavedExitPassword();
        FrameLayout frameLayout = new FrameLayout(this);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.setBackgroundColor(Color.parseColor("#0F172A"));
        frameLayout.setFilterTouchesWhenObscured(true);
        this.mainContainer = frameLayout;
        setContentView(frameLayout);
        showMainMenu();
        forceLockTask();
        this.handler.postDelayed(new RunnableC0666w(this, 0), 1500L);
        getOnBackPressedDispatcher().m135a(this, new AbstractC0078r() { // from class: com.sekolah.cbt.MiniGameActivity.onCreate.3
            {
                super(true);
            }

            @Override // androidx.activity.AbstractC0078r
            public void handleOnBackPressed() {
                if (MiniGameActivity.this.isViolationActive || MiniGameActivity.this.isShowingDialog || MiniGameActivity.this.isBypassingForDialog || MiniGameActivity.this.isFinishing() || MiniGameActivity.this.isDestroyed()) {
                    return;
                }
                MiniGameActivity.this.showExitPasswordDialog();
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Runnable runnable = this.strictSecurityCheckRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        this.bgThread.quitSafely();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (this.isPasswordUnlocked || this.isBypassingForLockTask || this.isBypassingForDialog) {
            return;
        }
        handleViolationOccurred();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.isPasswordUnlocked || this.isBypassingForLockTask || this.isBypassingForDialog) {
            return;
        }
        forceLockTask();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.isPasswordUnlocked || this.isBypassingForLockTask || this.isBypassingForDialog) {
            return;
        }
        triggerViolationAlarm();
        handleViolationOccurred();
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        if (this.isPasswordUnlocked || this.isBypassingForLockTask || this.isBypassingForDialog) {
            return;
        }
        triggerViolationAlarm();
        handleViolationOccurred();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        if (!z6 && !this.isPasswordUnlocked && !this.isBypassingForLockTask && !this.isBypassingForDialog && Build.VERSION.SDK_INT < 31) {
            try {
                sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        if (this.isPasswordUnlocked || this.isShowingDialog || this.isBypassingForDialog || this.isViolationActive || this.isBypassingForLockTask) {
            return;
        }
        if (z6) {
            forceLockTask();
        } else {
            handleViolationOccurred();
        }
    }
}
