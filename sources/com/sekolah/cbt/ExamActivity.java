package com.sekolah.cbt;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.AbstractC0078r;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p008ui.platform.RunnableC0120d0;
import androidx.emoji2.text.RunnableC0233m;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import p000a.AbstractC0000a;
import p025d0.C0683m;
import p040f.C0765d;
import p040f.DialogC0773h;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0971e;
import p063h6.AbstractC0978l;
import p093l5.C1386i;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1447m;
import p134r.C1732b;
import p151t2.C1883f2;
import p151t2.C1887g2;
import p151t2.C1891h2;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;
import p193z5.C2331m;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class ExamActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private DialogC0773h activeExitDialog;
    private Runnable countdownRunnable;
    private long examEndTimeMillis;
    private long focusLostAtMs;
    private boolean hasTimeLimit;
    private boolean isBypassingForDialog;
    private boolean isExamStarted;
    private boolean isFormAlreadySubmitted;
    private boolean isPasswordUnlocked;
    private boolean isSecurityMonitoringReady;
    private boolean isShowingDialog;
    private boolean isTimeExpiredHandled;
    private boolean isViolationActive;
    private long lastConfigChangeAt;
    private Runnable lockTaskCheckRunnable;
    private long serverTimeOffsetMillis;
    private MediaPlayer successMediaPlayer;
    private TextView tvCountdownBadge;
    private boolean warnedFiveMinutes;
    private boolean warnedOneMinute;
    private WebView webView;
    private String enterPasswordExam = "12345";
    private String exitPasswordAdmin = "adminsman120262027";
    private int screenBrightnessLevel = 100;
    private int soundVolumeLevel = 100;
    private int textZoomLevel = 100;
    private String rawEndTimeFromIntent = HttpUrl.FRAGMENT_ENCODE_SET;
    private final String enableZoomJs = "(function() {\n  var m = document.querySelector('meta[name=viewport]');\n  if (!m) { m = document.createElement('meta'); m.name = 'viewport'; document.head.appendChild(m); }\n  m.setAttribute('content', 'width=device-width, initial-scale=1.0, minimum-scale=0.5, maximum-scale=5.0, user-scalable=yes');\n})();";
    private String studentNisn = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentClass = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentName = HttpUrl.FRAGMENT_ENCODE_SET;
    private String subjectId = HttpUrl.FRAGMENT_ENCODE_SET;
    private final Handler handler = new Handler(Looper.getMainLooper());

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.ExamActivity$onCreate$7 */
    public static final class C06187 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ C2331m $examUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06187(C2331m c2331m) {
            super(0);
            this.$examUrl = c2331m;
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5114invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5114invoke() {
            ExamActivity.this.showEnterPasswordDialog((String) this.$examUrl.f9483c);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.ExamActivity$onNewIntent$4 */
    public static final class C06194 extends AbstractC2327i implements InterfaceC2208a {
        final /* synthetic */ C2331m $newExamUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06194(C2331m c2331m) {
            super(0);
            this.$newExamUrl = c2331m;
        }

        @Override // p186y5.InterfaceC2208a
        public /* bridge */ /* synthetic */ Object invoke() {
            m5115invoke();
            return C1386i.f6605a;
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m5115invoke() {
            ExamActivity.this.showEnterPasswordDialog((String) this.$newExamUrl.f9483c);
        }
    }

    private final void addCountdownBadge() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(24.0f);
        gradientDrawable.setColor(Color.parseColor("#CC1E293B"));
        TextView textView = new TextView(this);
        textView.setText("⏱ Memuat waktu...");
        textView.setTextColor(-1);
        textView.setTextSize(13.0f);
        textView.setTypeface(Typeface.DEFAULT_BOLD);
        textView.setPadding(28, 14, 28, 14);
        textView.setBackground(gradientDrawable);
        textView.setVisibility(8);
        this.tvCountdownBadge = textView;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388659);
        layoutParams.setMargins(24, 24, 0, 0);
        addContentView(this.tvCountdownBadge, layoutParams);
    }

    private final void addZoomButtons() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setOrientation(0);
        linearLayout.addView(addZoomButtons$makeBtn(this, "A−", -10));
        linearLayout.addView(addZoomButtons$makeBtn(this, "100%", 0));
        linearLayout.addView(addZoomButtons$makeBtn(this, "A+", 10));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2, 8388693);
        layoutParams.setMargins(0, 0, 24, 24);
        addContentView(linearLayout, layoutParams);
    }

    private static final Button addZoomButtons$makeBtn(ExamActivity examActivity, String str, int i7) {
        Button button = new Button(examActivity);
        button.setText(str);
        button.setTextColor(-1);
        button.setBackgroundColor(Color.parseColor("#CC1E293B"));
        button.setOnClickListener(new ViewOnClickListenerC0639e(examActivity, i7, 0));
        return button;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addZoomButtons$makeBtn$lambda$36$lambda$35(ExamActivity examActivity, int i7, View view) {
        AbstractC2326h.m5099e("this$0", examActivity);
        examActivity.textZoomLevel = i7 == 0 ? 100 : AbstractC0000a.m33r(examActivity.textZoomLevel + i7, 60, 220);
        WebView webView = examActivity.webView;
        if (webView != null) {
            webView.getSettings().setTextZoom(examActivity.textZoomLevel);
        } else {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
    }

    private final void applyDeviceSettings(int i7, int i8) {
        try {
            int iM33r = AbstractC0000a.m33r(i7, 10, 100);
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.screenBrightness = iM33r / 100.0f;
            getWindow().setAttributes(attributes);
            Object systemService = getSystemService("audio");
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
            ((AudioManager) systemService).setStreamVolume(3, (int) ((AbstractC0000a.m33r(i8, 0, 100) / 100.0d) * r9.getStreamMaxVolume(3)), 0);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkIfFormSubmitted(WebView webView, String str) throws IllegalStateException {
        String lowerCase;
        String title;
        if (this.isFormAlreadySubmitted) {
            return;
        }
        String lowerCase2 = HttpUrl.FRAGMENT_ENCODE_SET;
        if (webView == null || (title = webView.getTitle()) == null) {
            lowerCase = HttpUrl.FRAGMENT_ENCODE_SET;
        } else {
            lowerCase = title.toLowerCase(Locale.ROOT);
            AbstractC2326h.m5098d("toLowerCase(...)", lowerCase);
        }
        if (str != null) {
            lowerCase2 = str.toLowerCase(Locale.ROOT);
            AbstractC2326h.m5098d("toLowerCase(...)", lowerCase2);
        }
        boolean z6 = AbstractC0970d.m2716u0(lowerCase2, "alreadyresponded", false) || AbstractC0970d.m2716u0(lowerCase2, "closedform", false);
        boolean z7 = AbstractC0970d.m2716u0(lowerCase, "tanggapan anda telah dicatat", false) || AbstractC0970d.m2716u0(lowerCase, "your response has been recorded", false) || AbstractC0970d.m2716u0(lowerCase, "sudah mengisi", false);
        if (z6 || z7) {
            this.isFormAlreadySubmitted = true;
            onExamSubmittedSuccessfully();
        } else if (webView != null) {
            webView.evaluateJavascript("(function() { return document.body ? document.body.innerText.toLowerCase() : ''; })();", new ValueCallback() { // from class: com.sekolah.cbt.i
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) throws IllegalStateException {
                    ExamActivity.checkIfFormSubmitted$lambda$17(this.f4224a, (String) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkIfFormSubmitted$lambda$17(ExamActivity examActivity, String str) throws IllegalStateException {
        AbstractC2326h.m5099e("this$0", examActivity);
        if (examActivity.isFormAlreadySubmitted || str == null || str.length() == 0) {
            return;
        }
        if (AbstractC0970d.m2716u0(str, "tanggapan anda telah dicatat", false) || AbstractC0970d.m2716u0(str, "your response has been recorded", false) || AbstractC0970d.m2716u0(str, "jawaban anda telah dicatat", false) || AbstractC0970d.m2716u0(str, "anda sudah mengisi", false) || AbstractC0970d.m2716u0(str, "you've already responded", false)) {
            examActivity.isFormAlreadySubmitted = true;
            examActivity.onExamSubmittedSuccessfully();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void enterImmersive() {
        C1883f2 c1887g2;
        Window window = getWindow();
        C1732b c1732b = new C1732b(getWindow().getDecorView());
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30) {
            C1891h2 c1891h2 = new C1891h2(window.getInsetsController(), c1732b);
            c1891h2.f7819m = window;
            c1887g2 = c1891h2;
        } else {
            c1887g2 = i7 >= 26 ? new C1887g2(window, c1732b) : new C1883f2(window, c1732b);
        }
        c1887g2.mo3804M(7);
        c1887g2.mo3812l0();
        if (Build.VERSION.SDK_INT >= 28) {
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.layoutInDisplayCutoutMode = 1;
            getWindow().setAttributes(attributes);
        }
    }

    private final void exitExamToLoginActivity() {
        this.isPasswordUnlocked = true;
        this.isExamStarted = false;
        this.isShowingDialog = false;
        this.isBypassingForDialog = false;
        this.isSecurityMonitoringReady = false;
        ExamState.INSTANCE.resetAll();
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().clear().commit();
        new UserSession(this).clearSession();
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lockTaskCheckRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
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

    private final void fetchGlobalSettingsAndExamTimingFromSupabase(InterfaceC2208a interfaceC2208a) {
        new Thread(new RunnableC0233m(AbstractC0644g0.m2184a(this), this, interfaceC2208a, 1)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c4 A[Catch: Exception -> 0x00bb, TryCatch #1 {Exception -> 0x00bb, blocks: (B:3:0x003c, B:5:0x0094, B:17:0x00be, B:19:0x00c4, B:22:0x00cc, B:25:0x00d3, B:27:0x00d9, B:29:0x0128, B:30:0x012f, B:32:0x0135, B:33:0x0141), top: B:72:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0128 A[Catch: Exception -> 0x00bb, TryCatch #1 {Exception -> 0x00bb, blocks: (B:3:0x003c, B:5:0x0094, B:17:0x00be, B:19:0x00c4, B:22:0x00cc, B:25:0x00d3, B:27:0x00d9, B:29:0x0128, B:30:0x012f, B:32:0x0135, B:33:0x0141), top: B:72:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0135 A[Catch: Exception -> 0x00bb, TryCatch #1 {Exception -> 0x00bb, blocks: (B:3:0x003c, B:5:0x0094, B:17:0x00be, B:19:0x00c4, B:22:0x00cc, B:25:0x00d3, B:27:0x00d9, B:29:0x0128, B:30:0x012f, B:32:0x0135, B:33:0x0141), top: B:72:0x003c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void fetchGlobalSettingsAndExamTimingFromSupabase$lambda$19(com.sekolah.cbt.ServerConfig$SupabaseEndpoint r18, com.sekolah.cbt.ExamActivity r19, p186y5.InterfaceC2208a r20) throws org.json.JSONException, java.text.ParseException {
        /*
            Method dump skipped, instructions count: 542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sekolah.cbt.ExamActivity.fetchGlobalSettingsAndExamTimingFromSupabase$lambda$19(com.sekolah.cbt.ServerConfig$SupabaseEndpoint, com.sekolah.cbt.ExamActivity, y5.a):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchGlobalSettingsAndExamTimingFromSupabase$lambda$19$lambda$18(ExamActivity examActivity, InterfaceC2208a interfaceC2208a) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$onComplete", interfaceC2208a);
        examActivity.applyDeviceSettings(examActivity.screenBrightnessLevel, examActivity.soundVolumeLevel);
        interfaceC2208a.invoke();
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

    /* JADX INFO: Access modifiers changed from: private */
    public final String getActiveBubblePackageName() {
        try {
            Object systemService = getSystemService("usagestats");
            UsageStatsManager usageStatsManager = systemService instanceof UsageStatsManager ? (UsageStatsManager) systemService : null;
            if (usageStatsManager != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                UsageEvents usageEventsQueryEvents = usageStatsManager.queryEvents(jCurrentTimeMillis - 2000, jCurrentTimeMillis);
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
                if (packageName.length() != 0 && !packageName.equals(getPackageName()) && !AbstractC0970d.m2716u0(packageName, "launcher", true) && !AbstractC0970d.m2716u0(packageName, "home", true) && !AbstractC0970d.m2716u0(packageName, "systemui", true) && !AbstractC0970d.m2716u0(packageName, "android", true) && !AbstractC0970d.m2716u0(packageName, "keyguard", true) && !AbstractC0970d.m2716u0(packageName, "inputmethod", true) && !AbstractC0970d.m2716u0(packageName, "miui.securitycenter", true)) {
                    if (!AbstractC0970d.m2716u0(packageName, "samsung", true)) {
                        return packageName;
                    }
                }
            }
            return null;
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    private final String getSavedEnterPassword() {
        String string = getSharedPreferences("CBT_APP_SETTINGS", 0).getString("admin_enter_password", HttpUrl.FRAGMENT_ENCODE_SET);
        return (string == null || string.length() == 0) ? "12345" : string;
    }

    private final String getSavedExitPassword() {
        String string = getSharedPreferences("CBT_APP_SETTINGS", 0).getString("admin_exit_password", HttpUrl.FRAGMENT_ENCODE_SET);
        ExamState examState = ExamState.INSTANCE;
        String exitPassword = examState.getExitPassword();
        return (exitPassword == null || exitPassword.length() == 0) ? (string == null || string.length() == 0) ? "adminsman120262027" : string : examState.getExitPassword();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleExamTimeExpired() {
        if (this.isTimeExpiredHandled || this.isFormAlreadySubmitted) {
            return;
        }
        this.isTimeExpiredHandled = true;
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lockTaskCheckRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
        WebView webView = this.webView;
        if (webView == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView.stopLoading();
        WebView webView2 = this.webView;
        if (webView2 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView2.setVisibility(8);
        updateBadgeStyle("#E6DC2626", "⏱ 00:00:00 (Waktu Habis)");
        Toast.makeText(this, "Waktu tayang soal telah habis! Mengalihkan ke halaman permainan...", 1).show();
        this.isPasswordUnlocked = true;
        this.isSecurityMonitoringReady = false;
        this.isExamStarted = false;
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", true).commit();
        saveExamCompletionToSupabase();
        this.handler.postDelayed(new RunnableC0637d(this, 1), 1200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleExamTimeExpired$lambda$12(ExamActivity examActivity) {
        AbstractC2326h.m5099e("this$0", examActivity);
        if (examActivity.isFinishing() || examActivity.isDestroyed()) {
            return;
        }
        examActivity.openMiniGameActivityDirect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleViolationOccurred() throws PackageManager.NameNotFoundException {
        if (this.isPasswordUnlocked || this.isViolationActive) {
            return;
        }
        DialogC0773h dialogC0773h = this.activeExitDialog;
        if (dialogC0773h != null) {
            try {
                dialogC0773h.dismiss();
            } catch (Exception e7) {
                e7.printStackTrace();
            }
            this.activeExitDialog = null;
            this.isShowingDialog = false;
            this.isBypassingForDialog = false;
        } else if (this.isBypassingForDialog) {
            return;
        }
        this.isViolationActive = true;
        WebView webView = this.webView;
        if (webView == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView.setVisibility(4);
        String activeBubblePackageName = getActiveBubblePackageName();
        if (activeBubblePackageName != null) {
            try {
                ApplicationInfo applicationInfo = getPackageManager().getApplicationInfo(activeBubblePackageName, 0);
                AbstractC2326h.m5098d("getApplicationInfo(...)", applicationInfo);
                activeBubblePackageName = getPackageManager().getApplicationLabel(applicationInfo).toString();
            } catch (Exception unused) {
            }
            Toast.makeText(this, "Deteksi Pelanggaran: Harap tutup aplikasi '" + activeBubblePackageName + "' yang berjalan melayang!", 1).show();
        } else {
            Toast.makeText(this, "Terdeteksi Pelanggaran! Layar dibekukan.", 1).show();
        }
        triggerViolationAlarm();
        showFreezeDialogInternal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean inRotationGrace() {
        return System.currentTimeMillis() - this.lastConfigChangeAt < 1500;
    }

    private final boolean isApkSignatureValid() throws NoSuchAlgorithmException {
        try {
            int i7 = Build.VERSION.SDK_INT;
            PackageInfo packageInfo = i7 >= 28 ? getPackageManager().getPackageInfo(getPackageName(), 134217728) : getPackageManager().getPackageInfo(getPackageName(), 64);
            Signature[] apkContentsSigners = i7 >= 28 ? packageInfo.signingInfo.getApkContentsSigners() : packageInfo.signatures;
            AbstractC2326h.m5096b(apkContentsSigners);
            for (Signature signature : apkContentsSigners) {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                messageDigest.update(signature.toByteArray());
                byte[] bArrDigest = messageDigest.digest();
                AbstractC2326h.m5098d("digest(...)", bArrDigest);
                if (AbstractC1444j.m3480f0(bArrDigest, ExamActivity$isApkSignatureValid$1$currentHash$1.INSTANCE).equalsIgnoreCase("c1d4a830960394ccdfeddd39a494ee0335a8f9c901bdf563039121de78c325ab")) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAppInLockTaskMode() {
        Object systemService = getSystemService("activity");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.ActivityManager", systemService);
        return ((ActivityManager) systemService).getLockTaskModeState() != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreate$lambda$3(View view) {
        return true;
    }

    private final void onExamSubmittedSuccessfully() throws IllegalStateException {
        this.isPasswordUnlocked = true;
        this.isSecurityMonitoringReady = false;
        this.isExamStarted = false;
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lockTaskCheckRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", true).commit();
        saveExamCompletionToSupabase();
        Toast.makeText(this, "Jawaban Berhasil Terkirim! Menuju halaman permainan...", 0).show();
        playSuccessSoundAndOpenGame();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onWindowFocusChanged$lambda$34(ExamActivity examActivity) throws PackageManager.NameNotFoundException {
        AbstractC2326h.m5099e("this$0", examActivity);
        if (examActivity.hasWindowFocus() || examActivity.isShowingDialog || examActivity.isBypassingForDialog || !examActivity.isExamStarted || examActivity.isPasswordUnlocked || !examActivity.isSecurityMonitoringReady) {
            return;
        }
        examActivity.handleViolationOccurred();
    }

    private final void openMiniGameActivityDirect() {
        this.isPasswordUnlocked = true;
        this.isSecurityMonitoringReady = false;
        this.isExamStarted = false;
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lockTaskCheckRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", true).commit();
        startActivity(new Intent(this, (Class<?>) MiniGameActivity.class));
        finish();
    }

    private final long parseIsoTimestampMillis(String str) throws ParseException {
        Date date;
        String string = AbstractC0970d.m2715N0(str).toString();
        if (string.length() == 0 || string.equalsIgnoreCase("null")) {
            return 0L;
        }
        Iterator it = AbstractC1447m.m3544V("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss", "yyyy-MM-dd HH:mm:ssXXX", "yyyy-MM-dd HH:mm:ss").iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.US);
                if (!AbstractC0970d.m2716u0(str2, "X", false) && !AbstractC0970d.m2716u0(str2, "'Z'", false)) {
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                }
                date = simpleDateFormat.parse(string);
            } catch (Exception unused) {
            }
            if (date != null) {
                return date.getTime();
            }
            continue;
        }
        return 0L;
    }

    private final void playSuccessSoundAndOpenGame() throws IllegalStateException {
        try {
            Object systemService = getSystemService("audio");
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
            AudioManager audioManager = (AudioManager) systemService;
            audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
            MediaPlayer mediaPlayer = this.successMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, R.raw.success_sound);
            if (mediaPlayerCreate != null) {
                mediaPlayerCreate.setOnCompletionListener(new C0635c(this, 0));
                mediaPlayerCreate.start();
            } else {
                mediaPlayerCreate = null;
            }
            this.successMediaPlayer = mediaPlayerCreate;
            if (mediaPlayerCreate == null) {
                this.handler.postDelayed(new RunnableC0637d(this, 0), 1500L);
            }
        } catch (Exception e7) {
            e7.printStackTrace();
            openMiniGameActivityDirect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playSuccessSoundAndOpenGame$lambda$23$lambda$22(ExamActivity examActivity, MediaPlayer mediaPlayer) {
        AbstractC2326h.m5099e("this$0", examActivity);
        examActivity.openMiniGameActivityDirect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playSuccessSoundAndOpenGame$lambda$24(ExamActivity examActivity) {
        AbstractC2326h.m5099e("this$0", examActivity);
        examActivity.openMiniGameActivityDirect();
    }

    private final void saveExamCompletionToSupabase() {
        new Thread(new RunnableC0120d0(3, this, AbstractC0644g0.m2184a(this))).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveExamCompletionToSupabase$lambda$27(ExamActivity examActivity, ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$server", serverConfig$SupabaseEndpoint);
        try {
            OkHttpClient okHttpClient = new OkHttpClient();
            RequestBody requestBodyCreate = RequestBody.Companion.create(AbstractC0971e.m2722k0("\n                {\n                    \"nisn\": \"" + examActivity.studentNisn + "\",\n                    \"student_name\": \"" + examActivity.studentName + "\",\n                    \"student_class\": \"" + examActivity.studentClass + "\",\n                    \"subject_id\": \"" + examActivity.subjectId + "\",\n                    \"is_completed\": true\n                }\n                "), MediaType.Companion.get("application/json; charset=utf-8"));
            Request.Builder builder = new Request.Builder();
            String url = serverConfig$SupabaseEndpoint.getUrl();
            StringBuilder sb = new StringBuilder();
            sb.append(url);
            sb.append("/rest/v1/exam_submissions?on_conflict=nisn,subject_id");
            okHttpClient.newCall(builder.url(sb.toString()).addHeader("apikey", serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("Authorization", "Bearer " + serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("x-cbt-version", "3").addHeader("Content-Type", "application/json").addHeader("Prefer", "resolution=merge-duplicates").post(requestBodyCreate).build()).execute().code();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEnterPasswordDialog(final String str) {
        if (isFinishing() || isDestroyed() || this.isShowingDialog) {
            return;
        }
        this.isShowingDialog = true;
        this.isBypassingForDialog = true;
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_enter_password, (ViewGroup) null);
        final EditText editText = (EditText) viewInflate.findViewById(R.id.etInputPassword);
        Button button = (Button) viewInflate.findViewById(R.id.btnCancel);
        Button button2 = (Button) viewInflate.findViewById(R.id.btnSubmit);
        C0683m c0683m = new C0683m(this);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4855p = viewInflate;
        c0765d.f4851l = false;
        final DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        button.setOnClickListener(new ViewOnClickListenerC0643g(this, dialogC0773hM2192b, 1));
        button2.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException {
                ExamActivity.showEnterPasswordDialog$lambda$42(editText, this, dialogC0773hM2192b, str, view);
            }
        });
        try {
            AbstractC0000a.m35s0(dialogC0773hM2192b, this);
        } catch (Exception e7) {
            e7.printStackTrace();
            this.isShowingDialog = false;
            this.isBypassingForDialog = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnterPasswordDialog$lambda$41(ExamActivity examActivity, DialogC0773h dialogC0773h, View view) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        examActivity.isShowingDialog = false;
        examActivity.isBypassingForDialog = false;
        dialogC0773h.dismiss();
        examActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showEnterPasswordDialog$lambda$42(EditText editText, ExamActivity examActivity, DialogC0773h dialogC0773h, String str, View view) throws PackageManager.NameNotFoundException {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        AbstractC2326h.m5099e("$url", str);
        if (!AbstractC2326h.m5095a(AbstractC0970d.m2715N0(editText.getText().toString()).toString(), examActivity.enterPasswordExam)) {
            Toast.makeText(examActivity, "Password Masuk Salah!", 1).show();
            return;
        }
        String activeBubblePackageName = examActivity.getActiveBubblePackageName();
        if (activeBubblePackageName != null) {
            try {
                ApplicationInfo applicationInfo = examActivity.getPackageManager().getApplicationInfo(activeBubblePackageName, 0);
                AbstractC2326h.m5098d("getApplicationInfo(...)", applicationInfo);
                activeBubblePackageName = examActivity.getPackageManager().getApplicationLabel(applicationInfo).toString();
            } catch (Exception unused) {
            }
            Toast.makeText(examActivity, "Ujian Ditolak! Terdeteksi '" + activeBubblePackageName + "' berjalan melayang. Harap tutup terlebih dahulu!", 1).show();
            return;
        }
        dialogC0773h.dismiss();
        examActivity.isShowingDialog = false;
        examActivity.isBypassingForDialog = false;
        examActivity.isExamStarted = true;
        ExamState.INSTANCE.setExamActive(true);
        examActivity.isSecurityMonitoringReady = true;
        examActivity.forceLockTask();
        WebView webView = examActivity.webView;
        if (webView == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView.loadUrl(str);
        examActivity.startRealtimeCountdown();
        Toast.makeText(examActivity, "Ujian Dimulai. Layar Terkunci!", 0).show();
        examActivity.startMonitoringLockTaskStateWithDelay();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showExitPasswordDialog() {
        if (isFinishing() || isDestroyed() || this.isShowingDialog) {
            return;
        }
        this.isShowingDialog = true;
        this.isBypassingForDialog = true;
        View viewInflate = getLayoutInflater().inflate(R.layout.dialog_exit_password, (ViewGroup) null);
        EditText editText = (EditText) viewInflate.findViewById(R.id.etInputExitPassword);
        Button button = (Button) viewInflate.findViewById(R.id.btnCancelExit);
        Button button2 = (Button) viewInflate.findViewById(R.id.btnUnlock);
        C0683m c0683m = new C0683m(this);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4855p = viewInflate;
        c0765d.f4851l = false;
        final DialogC0773h dialogC0773hM2192b = c0683m.m2192b();
        this.activeExitDialog = dialogC0773hM2192b;
        dialogC0773hM2192b.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.sekolah.cbt.f
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ExamActivity.showExitPasswordDialog$lambda$43(this.f4204c, dialogC0773hM2192b, dialogInterface);
            }
        });
        button.setOnClickListener(new ViewOnClickListenerC0643g(this, dialogC0773hM2192b, 0));
        button2.setOnClickListener(new ViewOnClickListenerC0645h(editText, this, dialogC0773hM2192b, 0));
        try {
            AbstractC0000a.m35s0(dialogC0773hM2192b, this);
        } catch (Exception e7) {
            e7.printStackTrace();
            this.isShowingDialog = false;
            this.isBypassingForDialog = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitPasswordDialog$lambda$43(ExamActivity examActivity, DialogC0773h dialogC0773h, DialogInterface dialogInterface) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        if (examActivity.activeExitDialog == dialogC0773h) {
            examActivity.activeExitDialog = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitPasswordDialog$lambda$44(ExamActivity examActivity, DialogC0773h dialogC0773h, View view) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        examActivity.isShowingDialog = false;
        examActivity.isBypassingForDialog = false;
        dialogC0773h.dismiss();
        examActivity.enterImmersive();
        examActivity.forceLockTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showExitPasswordDialog$lambda$45(EditText editText, ExamActivity examActivity, DialogC0773h dialogC0773h, View view) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        if (!AbstractC2326h.m5095a(AbstractC0970d.m2715N0(editText.getText().toString()).toString(), examActivity.getSavedExitPassword())) {
            Toast.makeText(examActivity, "Password Salah!", 0).show();
            return;
        }
        examActivity.isShowingDialog = false;
        examActivity.isBypassingForDialog = false;
        dialogC0773h.dismiss();
        examActivity.exitExamToLoginActivity();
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
        button.setOnClickListener(new ViewOnClickListenerC0645h(editText, this, dialogC0773hM2192b, 1));
        try {
            AbstractC0000a.m35s0(dialogC0773hM2192b, this);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showFreezeDialogInternal$lambda$33(EditText editText, ExamActivity examActivity, DialogC0773h dialogC0773h, View view) {
        AbstractC2326h.m5099e("this$0", examActivity);
        AbstractC2326h.m5099e("$dialog", dialogC0773h);
        if (!AbstractC2326h.m5095a(AbstractC0970d.m2715N0(editText.getText().toString()).toString(), examActivity.getSavedExitPassword())) {
            Toast.makeText(examActivity, "Password Salah!", 0).show();
            return;
        }
        examActivity.stopAlarmService();
        examActivity.isViolationActive = false;
        examActivity.isShowingDialog = false;
        examActivity.isBypassingForDialog = false;
        examActivity.isExamStarted = false;
        examActivity.isSecurityMonitoringReady = false;
        Runnable runnable = examActivity.countdownRunnable;
        if (runnable != null) {
            examActivity.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = examActivity.lockTaskCheckRunnable;
        if (runnable2 != null) {
            examActivity.handler.removeCallbacks(runnable2);
        }
        dialogC0773h.dismiss();
        if (!examActivity.isFormAlreadySubmitted) {
            SharedPreferences sharedPreferences = examActivity.getSharedPreferences("CBT_EXAM_SESSION", 0);
            AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
            if (!sharedPreferences.getBoolean("is_exam_finished", false)) {
                Toast.makeText(examActivity, "Kecurangan terdeteksi! Ujian dibatalkan dan dikembalikan ke menu awal.", 1).show();
                examActivity.exitExamToLoginActivity();
                return;
            }
        }
        examActivity.openMiniGameActivityDirect();
    }

    private final void startMonitoringLockTaskStateWithDelay() {
        Runnable runnable = new Runnable() { // from class: com.sekolah.cbt.ExamActivity.startMonitoringLockTaskStateWithDelay.1
            @Override // java.lang.Runnable
            public void run() throws PackageManager.NameNotFoundException {
                boolean z6 = ExamActivity.this.activeExitDialog != null;
                if (ExamActivity.this.isExamStarted && !ExamActivity.this.isPasswordUnlocked && ExamActivity.this.isSecurityMonitoringReady && !ExamActivity.this.isViolationActive && ((!ExamActivity.this.isShowingDialog && !ExamActivity.this.isBypassingForDialog) || z6)) {
                    boolean zIsAppInLockTaskMode = ExamActivity.this.isAppInLockTaskMode();
                    boolean z7 = (z6 || ExamActivity.this.hasWindowFocus() || ExamActivity.this.inRotationGrace() || ExamActivity.this.focusLostAtMs <= 0 || System.currentTimeMillis() - ExamActivity.this.focusLostAtMs <= 600) ? false : true;
                    boolean z8 = ExamActivity.this.getActiveBubblePackageName() != null;
                    if (!zIsAppInLockTaskMode || z7 || z8) {
                        ExamActivity.this.handleViolationOccurred();
                        return;
                    }
                }
                ExamActivity.this.handler.postDelayed(this, 300L);
            }
        };
        this.lockTaskCheckRunnable = runnable;
        this.handler.postDelayed(runnable, 300L);
    }

    private final void startRealtimeCountdown() {
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        if (!this.hasTimeLimit || this.examEndTimeMillis <= 0) {
            updateBadgeStyle("#CC1E293B", "⏱ Bebas Waktu");
            return;
        }
        Runnable runnable2 = new Runnable() { // from class: com.sekolah.cbt.ExamActivity.startRealtimeCountdown.2
            @Override // java.lang.Runnable
            public void run() {
                if (!ExamActivity.this.isExamStarted || ExamActivity.this.isFormAlreadySubmitted || ExamActivity.this.isTimeExpiredHandled || ExamActivity.this.isFinishing() || ExamActivity.this.isDestroyed()) {
                    return;
                }
                long jCurrentTimeMillis = ExamActivity.this.examEndTimeMillis - (ExamActivity.this.serverTimeOffsetMillis + System.currentTimeMillis());
                if (jCurrentTimeMillis <= 0) {
                    ExamActivity.this.handleExamTimeExpired();
                    return;
                }
                long j7 = jCurrentTimeMillis / 1000;
                String str = String.format(Locale.US, "%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j7 / 3600), Long.valueOf((j7 % 3600) / 60), Long.valueOf(j7 % 60)}, 3));
                if (j7 <= 300) {
                    ExamActivity.this.updateBadgeStyle("#E6DC2626", "⚠️ Sisa ".concat(str));
                    if (!ExamActivity.this.warnedFiveMinutes) {
                        ExamActivity.this.warnedFiveMinutes = true;
                        Toast.makeText(ExamActivity.this, "Perhatian: Waktu tinggal 5 menit! Segera klik tombol Kirim di Google Form.", 1).show();
                    }
                    if (j7 <= 60 && !ExamActivity.this.warnedOneMinute) {
                        ExamActivity.this.warnedOneMinute = true;
                        Toast.makeText(ExamActivity.this, "Waktu kurang dari 1 menit! Segera kirim jawaban Anda sekarang.", 1).show();
                    }
                } else {
                    ExamActivity.this.updateBadgeStyle("#CC1E293B", "⏱ ".concat(str));
                }
                ExamActivity.this.handler.postDelayed(this, 1000L);
            }
        };
        this.countdownRunnable = runnable2;
        this.handler.post(runnable2);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateBadgeStyle(String str, String str2) {
        TextView textView = this.tvCountdownBadge;
        if (textView != null) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(24.0f);
            gradientDrawable.setColor(Color.parseColor(str));
            textView.setBackground(gradientDrawable);
            textView.setText(str2);
            textView.setVisibility(0);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) throws PackageManager.NameNotFoundException {
        AbstractC2326h.m5099e("ev", motionEvent);
        if (motionEvent.getRawX() < 10.0f || motionEvent.getRawX() > getResources().getDisplayMetrics().widthPixels - 10.0f || motionEvent.getRawY() < 10.0f || motionEvent.getRawY() > getResources().getDisplayMetrics().heightPixels - 10.0f) {
            return super.dispatchTouchEvent(motionEvent);
        }
        boolean z6 = false;
        boolean z7 = (motionEvent.getFlags() & 1) != 0;
        if (Build.VERSION.SDK_INT >= 29 && (motionEvent.getFlags() & 2) != 0) {
            z6 = true;
        }
        if (!z7 && !z6) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (this.isExamStarted && !this.isViolationActive && !this.isPasswordUnlocked && this.isSecurityMonitoringReady && !this.isBypassingForDialog) {
            handleViolationOccurred();
        }
        return true;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        AbstractC2326h.m5099e("newConfig", configuration);
        super.onConfigurationChanged(configuration);
        this.lastConfigChangeAt = System.currentTimeMillis();
        enterImmersive();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!isApkSignatureValid()) {
            finishAffinity();
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            openMiniGameActivityDirect();
            return;
        }
        this.enterPasswordExam = getSavedEnterPassword();
        this.exitPasswordAdmin = getSavedExitPassword();
        getWindow().setFlags(8192, 8192);
        getWindow().addFlags(128);
        setContentView(R.layout.activity_exam);
        enterImmersive();
        UserSession userSession = new UserSession(this);
        SharedPreferences sharedPreferences2 = getSharedPreferences("CBT_USER_DATA", 0);
        String nisn = userSession.getNisn();
        if (nisn.length() == 0 && (nisn = getIntent().getStringExtra("STUDENT_NISN")) == null) {
            nisn = "00000";
            String string = sharedPreferences2.getString("STUDENT_NISN", "00000");
            if (string != null) {
                nisn = string;
            }
        }
        this.studentNisn = nisn;
        String stringExtra = userSession.getClass();
        if (stringExtra.length() == 0 && (stringExtra = getIntent().getStringExtra("STUDENT_CLASS")) == null) {
            stringExtra = "X-1";
            String string2 = sharedPreferences2.getString("STUDENT_CLASS", "X-1");
            if (string2 != null) {
                stringExtra = string2;
            }
        }
        this.studentClass = stringExtra;
        String name = userSession.getName();
        if (name.length() == 0 && (name = getIntent().getStringExtra("STUDENT_NAME")) == null) {
            name = "Siswa";
            String string3 = sharedPreferences2.getString("STUDENT_NAME", "Siswa");
            if (string3 != null) {
                name = string3;
            }
        }
        this.studentName = name;
        String stringExtra2 = getIntent().getStringExtra("SUBJECT_ID");
        if (stringExtra2 == null) {
            stringExtra2 = "0";
        }
        this.subjectId = stringExtra2;
        SharedPreferences sharedPreferences3 = getSharedPreferences("CBT_EXAM_SESSION", 0);
        String stringExtra3 = getIntent().getStringExtra("END_TIME");
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        if (stringExtra3 == null) {
            stringExtra3 = sharedPreferences3.getString("exam_end_time", HttpUrl.FRAGMENT_ENCODE_SET);
        }
        if (stringExtra3 == null) {
            stringExtra3 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.rawEndTimeFromIntent = stringExtra3;
        C2331m c2331m = new C2331m();
        String stringExtra4 = getIntent().getStringExtra("EXAM_URL");
        if (stringExtra4 == null) {
            stringExtra4 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        c2331m.f9483c = stringExtra4;
        String str2 = "https://forms.google.com";
        if (stringExtra4.length() <= 0 || AbstractC2326h.m5095a(c2331m.f9483c, "https://forms.google.com")) {
            String string4 = sharedPreferences3.getString("exam_url", HttpUrl.FRAGMENT_ENCODE_SET);
            if (string4 != null) {
                str = string4;
            }
            if (str.length() > 0 && !str.equals("https://forms.google.com")) {
                str2 = str;
            }
            c2331m.f9483c = str2;
        } else {
            sharedPreferences3.edit().putString("exam_url", (String) c2331m.f9483c).apply();
        }
        WebView.setWebContentsDebuggingEnabled(false);
        View viewFindViewById = findViewById(R.id.webViewForm);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById);
        WebView webView = (WebView) viewFindViewById;
        this.webView = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        WebView webView2 = this.webView;
        if (webView2 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView2.getSettings().setDomStorageEnabled(true);
        WebView webView3 = this.webView;
        if (webView3 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView3.getSettings().setDatabaseEnabled(true);
        WebView webView4 = this.webView;
        if (webView4 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView4.getSettings().setAllowFileAccess(false);
        WebView webView5 = this.webView;
        if (webView5 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView5.getSettings().setAllowContentAccess(false);
        WebView webView6 = this.webView;
        if (webView6 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView6.getSettings().setUseWideViewPort(true);
        WebView webView7 = this.webView;
        if (webView7 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView7.getSettings().setLoadWithOverviewMode(true);
        WebView webView8 = this.webView;
        if (webView8 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView8.getSettings().setSupportZoom(true);
        WebView webView9 = this.webView;
        if (webView9 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView9.getSettings().setBuiltInZoomControls(true);
        WebView webView10 = this.webView;
        if (webView10 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView10.getSettings().setDisplayZoomControls(false);
        addCountdownBadge();
        addZoomButtons();
        WebView webView11 = this.webView;
        if (webView11 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView11.setLongClickable(false);
        WebView webView12 = this.webView;
        if (webView12 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView12.setOnLongClickListener(new ViewOnLongClickListenerC0649j());
        WebView webView13 = this.webView;
        if (webView13 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView13.setFilterTouchesWhenObscured(true);
        WebView webView14 = this.webView;
        if (webView14 == null) {
            AbstractC2326h.m5102h("webView");
            throw null;
        }
        webView14.setWebViewClient(new WebViewClient() { // from class: com.sekolah.cbt.ExamActivity.onCreate.5
            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView webView15, String str3, boolean z6) throws IllegalStateException {
                super.doUpdateVisitedHistory(webView15, str3, z6);
                ExamActivity.this.checkIfFormSubmitted(webView15, str3);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView15, String str3) throws IllegalStateException {
                super.onPageFinished(webView15, str3);
                if (webView15 != null) {
                    webView15.evaluateJavascript(ExamActivity.this.enableZoomJs, null);
                }
                ExamActivity.this.checkIfFormSubmitted(webView15, str3);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView15, WebResourceRequest webResourceRequest) {
                Uri url;
                String string5;
                if (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (string5 = url.toString()) == null) {
                    return false;
                }
                String lowerCase = string5.toLowerCase(Locale.ROOT);
                AbstractC2326h.m5098d("toLowerCase(...)", lowerCase);
                if (AbstractC0978l.m2731t0(lowerCase, "https://docs.google.com/", false) || AbstractC0978l.m2731t0(lowerCase, "https://forms.gle/", false) || AbstractC0978l.m2731t0(lowerCase, "https://accounts.google.com/", false) || AbstractC0978l.m2731t0(lowerCase, "https://www.google.com/url", false)) {
                    return false;
                }
                Toast.makeText(ExamActivity.this, "Navigasi ke luar halaman ujian diblokir!", 0).show();
                return true;
            }
        });
        getOnBackPressedDispatcher().m135a(this, new AbstractC0078r() { // from class: com.sekolah.cbt.ExamActivity.onCreate.6
            {
                super(true);
            }

            @Override // androidx.activity.AbstractC0078r
            public void handleOnBackPressed() {
                if (ExamActivity.this.isViolationActive || ExamActivity.this.isShowingDialog || ExamActivity.this.isFinishing() || ExamActivity.this.isDestroyed()) {
                    return;
                }
                ExamActivity.this.showExitPasswordDialog();
            }
        });
        fetchGlobalSettingsAndExamTimingFromSupabase(new C06187(c2331m));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.successMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        Runnable runnable = this.countdownRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
        Runnable runnable2 = this.lockTaskCheckRunnable;
        if (runnable2 != null) {
            this.handler.removeCallbacks(runnable2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004e A[PHI: r4
  0x004e: PHI (r4v6 java.lang.String) = (r4v5 java.lang.String), (r4v7 java.lang.String) binds: [B:12:0x0044, B:14:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b A[PHI: r3
  0x006b: PHI (r3v8 java.lang.String) = (r3v7 java.lang.String), (r3v9 java.lang.String) binds: [B:19:0x0061, B:21:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031 A[PHI: r4
  0x0031: PHI (r4v9 java.lang.String) = (r4v8 java.lang.String), (r4v10 java.lang.String) binds: [B:5:0x0027, B:7:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onNewIntent(android.content.Intent r6) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sekolah.cbt.ExamActivity.onNewIntent(android.content.Intent):void");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() throws PackageManager.NameNotFoundException {
        super.onPause();
        if (!this.isExamStarted || this.isPasswordUnlocked || !this.isSecurityMonitoringReady || this.isViolationActive) {
            return;
        }
        handleViolationOccurred();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws PackageManager.NameNotFoundException {
        super.onStop();
        if (!this.isExamStarted || this.isPasswordUnlocked || !this.isSecurityMonitoringReady || this.isViolationActive) {
            return;
        }
        triggerViolationAlarm();
        handleViolationOccurred();
    }

    @Override // android.app.Activity
    public void onUserLeaveHint() throws PackageManager.NameNotFoundException {
        super.onUserLeaveHint();
        if (!this.isExamStarted || this.isPasswordUnlocked || !this.isSecurityMonitoringReady || this.isViolationActive) {
            return;
        }
        triggerViolationAlarm();
        handleViolationOccurred();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    @SuppressLint({"MissingPermission"})
    public void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        if (z6) {
            this.focusLostAtMs = 0L;
            enterImmersive();
        } else if (this.focusLostAtMs == 0) {
            this.focusLostAtMs = System.currentTimeMillis();
        }
        if (!z6 && this.isExamStarted && !this.isPasswordUnlocked && Build.VERSION.SDK_INT < 31) {
            try {
                sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        if (this.isShowingDialog || this.isBypassingForDialog || !this.isSecurityMonitoringReady || !this.isExamStarted || this.isPasswordUnlocked) {
            return;
        }
        if (z6) {
            forceLockTask();
        } else {
            this.handler.postDelayed(new RunnableC0637d(this, 2), inRotationGrace() ? 1600L : 600L);
        }
    }
}
