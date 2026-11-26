package com.sekolah.cbt;

import android.app.ActivityManager;
import android.app.AppOpsManager;
import android.app.NotificationManager;
import android.app.usage.UsageEvents;
import android.app.usage.UsageStatsManager;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p008ui.platform.RunnableC0120d0;
import java.io.File;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p025d0.C0683m;
import p040f.C0765d;
import p059h2.AbstractC0910c;
import p059h2.AbstractC0911c0;
import p059h2.AbstractC0912d;
import p059h2.AbstractC0914e;
import p059h2.C0913d0;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p075j2.AbstractC1121d;
import p101m5.AbstractC1444j;
import p101m5.AbstractC1446l;
import p101m5.AbstractC1447m;
import p101m5.C1454t;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SecurityCheckActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private Button btnFixDnd;
    private Button btnFixKeyboard;
    private Button btnFixOverlay;
    private Button btnFixUsageAccess;
    private Button btnFixWriteSettings;
    private Button btnPinApp;
    private Button btnProceed;
    private Button btnRefresh;
    private boolean isNavigatingToExam;
    private boolean isObscuredByOverlay;
    private Runnable securityCheckRunnable;
    private TextView tvStatusDevMode;
    private TextView tvStatusDnd;
    private TextView tvStatusKeyboard;
    private TextView tvStatusOverlay;
    private TextView tvStatusPin;
    private TextView tvStatusUsageAccess;
    private TextView tvStatusVpn;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private String examUrl = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentNisn = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentClass = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentName = HttpUrl.FRAGMENT_ENCODE_SET;
    private String subjectId = "0";
    private String subjectName = HttpUrl.FRAGMENT_ENCODE_SET;
    private String endTime = HttpUrl.FRAGMENT_ENCODE_SET;

    private final boolean canWriteSettings() {
        return Settings.System.canWrite(this);
    }

    private final void fetchAndSaveProctorSettingsFromSupabase() {
        new Thread(new RunnableC0120d0(4, AbstractC0644g0.m2184a(this), this)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchAndSaveProctorSettingsFromSupabase$lambda$13(ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, SecurityCheckActivity securityCheckActivity) throws JSONException {
        AbstractC2326h.m5099e("$server", serverConfig$SupabaseEndpoint);
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        try {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            ResponseBody responseBodyBody = builder.connectTimeout(3L, timeUnit).readTimeout(3L, timeUnit).build().newCall(new Request.Builder().url(serverConfig$SupabaseEndpoint.getUrl() + "/rest/v1/app_settings?select=*&limit=1").addHeader("apikey", serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("Authorization", "Bearer " + serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("x-cbt-version", "3").get().build()).execute().body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            if (strString == null || strString.length() == 0 || strString.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                return;
            }
            JSONObject jSONObject = new JSONArray(strString).getJSONObject(0);
            String strOptString = jSONObject.optString("enter_password", "12345");
            AbstractC2326h.m5098d("optString(...)", strOptString);
            String string = AbstractC0970d.m2715N0(strOptString).toString();
            String strOptString2 = jSONObject.optString("exit_password", "adminsman120262027");
            AbstractC2326h.m5098d("optString(...)", strOptString2);
            String string2 = AbstractC0970d.m2715N0(strOptString2).toString();
            ExamState.INSTANCE.setExitPassword(string2);
            securityCheckActivity.getSharedPreferences("CBT_APP_SETTINGS", 0).edit().putString("admin_enter_password", string).putString("admin_exit_password", string2).apply();
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    private final String getActiveBubblePackageName() throws PackageManager.NameNotFoundException {
        List<String> activeOverlayApps = getActiveOverlayApps(this);
        if (!activeOverlayApps.isEmpty()) {
            return (String) AbstractC1446l.m3530d0(activeOverlayApps);
        }
        if (isRecentBubbleAppActive(this)) {
            return "Aplikasi Melayang (Bubble)";
        }
        return null;
    }

    private final List<String> getActiveOverlayApps(Context context) throws PackageManager.NameNotFoundException {
        String[] strArr;
        PackageManager packageManager = context.getPackageManager();
        Object systemService = context.getSystemService("activity");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.ActivityManager", systemService);
        ArrayList arrayList = new ArrayList();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return C1454t.f6719c;
        }
        Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
        while (it.hasNext()) {
            String str = it.next().processName;
            if (!AbstractC2326h.m5095a(str, context.getPackageName())) {
                try {
                    ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 0);
                    AbstractC2326h.m5098d("getApplicationInfo(...)", applicationInfo);
                    int i7 = applicationInfo.flags;
                    if ((i7 & 1) == 0 && (i7 & 128) == 0 && (strArr = packageManager.getPackageInfo(str, 4096).requestedPermissions) != null && AbstractC1444j.m3470V(strArr, "android.permission.SYSTEM_ALERT_WINDOW")) {
                        arrayList.add(applicationInfo.loadLabel(packageManager).toString());
                    }
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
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
                if (AbstractC1444j.m3480f0(bArrDigest, SecurityCheckActivity$isApkSignatureValid$currentHash$1.INSTANCE).equalsIgnoreCase("c1d4a830960394ccdfeddd39a494ee0335a8f9c901bdf563039121de78c325ab")) {
                    return true;
                }
            }
            return false;
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }

    private final boolean isAppInLockTaskMode() {
        Object systemService = getSystemService("activity");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.ActivityManager", systemService);
        return ((ActivityManager) systemService).getLockTaskModeState() != 0;
    }

    private final boolean isDeveloperOptionsEnabled() {
        return Settings.Global.getInt(getContentResolver(), "development_settings_enabled", 0) != 0;
    }

    private final boolean isDeviceRooted() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i7 = 0; i7 < 9; i7++) {
            if (new File(strArr[i7]).exists()) {
                return true;
            }
        }
        String str = Build.TAGS;
        return str != null && AbstractC0970d.m2716u0(str, "test-keys", false);
    }

    private final boolean isDoNotDisturbEnabled() {
        Object systemService = getSystemService("notification");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.NotificationManager", systemService);
        int currentInterruptionFilter = ((NotificationManager) systemService).getCurrentInterruptionFilter();
        return currentInterruptionFilter == 2 || currentInterruptionFilter == 4;
    }

    private final boolean isEmulatorDevice() {
        String str = Build.FINGERPRINT;
        AbstractC2326h.m5098d("FINGERPRINT", str);
        if (AbstractC0978l.m2731t0(str, "generic", false) || AbstractC0978l.m2731t0(str, "unknown", false)) {
            return true;
        }
        String str2 = Build.MODEL;
        AbstractC2326h.m5098d("MODEL", str2);
        if (AbstractC0970d.m2716u0(str2, "google_sdk", false) || AbstractC0970d.m2716u0(str2, "Emulator", false) || AbstractC0970d.m2716u0(str2, "Android SDK built for x86", false)) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        AbstractC2326h.m5098d("MANUFACTURER", str3);
        if (AbstractC0970d.m2716u0(str3, "Genymotion", false)) {
            return true;
        }
        String str4 = Build.BRAND;
        AbstractC2326h.m5098d("BRAND", str4);
        if (AbstractC0978l.m2731t0(str4, "generic", false)) {
            String str5 = Build.DEVICE;
            AbstractC2326h.m5098d("DEVICE", str5);
            if (AbstractC0978l.m2731t0(str5, "generic", false)) {
                return true;
            }
        }
        return false;
    }

    private final boolean isNotificationPermissionGranted() {
        return Build.VERSION.SDK_INT >= 33 ? AbstractC1121d.m2979a(this, "android.permission.POST_NOTIFICATIONS") == 0 : AbstractC0911c0.m2592a(new C0913d0(this).f5361a);
    }

    private final boolean isPrivateDnsActive() {
        String string;
        return (Build.VERSION.SDK_INT < 28 || (string = Settings.Global.getString(getContentResolver(), "private_dns_mode")) == null || string.equals("off")) ? false : true;
    }

    private final boolean isProxyActive() {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property == null || property.length() == 0) {
            return (property2 == null || property2.length() == 0) ? false : true;
        }
        return true;
    }

    private final boolean isRecentBubbleAppActive(Context context) {
        Object systemService = context.getSystemService("usagestats");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.usage.UsageStatsManager", systemService);
        long jCurrentTimeMillis = System.currentTimeMillis();
        UsageEvents usageEventsQueryEvents = ((UsageStatsManager) systemService).queryEvents(jCurrentTimeMillis - 30000, jCurrentTimeMillis);
        UsageEvents.Event event = new UsageEvents.Event();
        List listM3544V = AbstractC1447m.m3544V(context.getPackageName(), "com.android.systemui", "com.miui.securitycenter", "com.samsung.android.game");
        String packageName = null;
        while (usageEventsQueryEvents.hasNextEvent()) {
            usageEventsQueryEvents.getNextEvent(event);
            if (event.getEventType() == 1) {
                packageName = event.getPackageName();
            }
        }
        return (packageName == null || listM3544V.contains(packageName) || AbstractC0970d.m2716u0(packageName, "launcher", true)) ? false : true;
    }

    private final boolean isUsageAccessGranted() {
        Object systemService = getSystemService("appops");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.app.AppOpsManager", systemService);
        AppOpsManager appOpsManager = (AppOpsManager) systemService;
        return (Build.VERSION.SDK_INT >= 29 ? appOpsManager.unsafeCheckOpNoThrow("android:get_usage_stats", Process.myUid(), getPackageName()) : appOpsManager.checkOpNoThrow("android:get_usage_stats", Process.myUid(), getPackageName())) == 0;
    }

    private final boolean isUsingSimpleKeyboard() {
        String string = Settings.Secure.getString(getContentResolver(), "default_input_method");
        return string != null && AbstractC0970d.m2716u0(string, "simplekeyboard", true);
    }

    private final boolean isVpnActive() {
        NetworkCapabilities networkCapabilities;
        Object systemService = getSystemService("connectivity");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.net.ConnectivityManager", systemService);
        ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
            return false;
        }
        return networkCapabilities.hasTransport(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(SecurityCheckActivity securityCheckActivity, View view) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        Object systemService = securityCheckActivity.getSystemService("input_method");
        AbstractC2326h.m5097c("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager", systemService);
        ((InputMethodManager) systemService).showInputMethodPicker();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$12(SecurityCheckActivity securityCheckActivity, View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        if (!securityCheckActivity.validateAllConditions()) {
            Toast.makeText(securityCheckActivity, "Harap sematkan aplikasi dan lengkapi opsi berwarna merah!", 0).show();
            return;
        }
        securityCheckActivity.isNavigatingToExam = true;
        Button button = securityCheckActivity.btnProceed;
        if (button == null) {
            AbstractC2326h.m5102h("btnProceed");
            throw null;
        }
        button.setEnabled(false);
        SharedPreferences sharedPreferences = securityCheckActivity.getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", false).commit();
        Intent intent = new Intent(securityCheckActivity, (Class<?>) ExamActivity.class);
        intent.putExtra("EXAM_URL", securityCheckActivity.examUrl);
        intent.putExtra("STUDENT_NISN", securityCheckActivity.studentNisn);
        intent.putExtra("STUDENT_CLASS", securityCheckActivity.studentClass);
        intent.putExtra("STUDENT_NAME", securityCheckActivity.studentName);
        intent.putExtra("SUBJECT_ID", securityCheckActivity.subjectId);
        intent.putExtra("SUBJECT_NAME", securityCheckActivity.subjectName);
        intent.putExtra("END_TIME", securityCheckActivity.endTime);
        intent.setFlags(536870912);
        try {
            securityCheckActivity.startActivity(intent);
            securityCheckActivity.handler.postDelayed(new RunnableC0640e0(securityCheckActivity, 0), 1000L);
        } catch (Exception e7) {
            securityCheckActivity.isNavigatingToExam = false;
            Toast.makeText(securityCheckActivity, "Gagal membuka ujian: " + e7.getMessage(), 1).show();
            securityCheckActivity.validateAllConditions();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$12$lambda$11(SecurityCheckActivity securityCheckActivity) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        if (securityCheckActivity.isFinishing() || securityCheckActivity.isDestroyed()) {
            return;
        }
        securityCheckActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(SecurityCheckActivity securityCheckActivity, View view) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.startActivity(new Intent("android.settings.action.MANAGE_OVERLAY_PERMISSION"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(SecurityCheckActivity securityCheckActivity, View view) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        try {
            try {
                securityCheckActivity.startActivity(new Intent("android.settings.ZEN_MODE_SETTINGS"));
            } catch (Exception unused) {
                Toast.makeText(securityCheckActivity, "Tarik panel atas layar HP lalu aktifkan ikon 'Jangan Ganggu'", 1).show();
            }
        } catch (Exception unused2) {
            securityCheckActivity.startActivity(new Intent("android.settings.SOUND_SETTINGS"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$5(SecurityCheckActivity securityCheckActivity, View view) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + securityCheckActivity.getPackageName()));
        securityCheckActivity.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$6(SecurityCheckActivity securityCheckActivity, View view) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.promptUsageAccessPermission();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8(SecurityCheckActivity securityCheckActivity, View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        if (securityCheckActivity.isAppInLockTaskMode()) {
            securityCheckActivity.validateAllConditions();
            return;
        }
        try {
            securityCheckActivity.startLockTask();
            new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0640e0(securityCheckActivity, 1), 500L);
        } catch (Exception e7) {
            e7.printStackTrace();
            Toast.makeText(securityCheckActivity, "Tekan 'Sematkan' pada dialog sistem yang muncul", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$8$lambda$7(SecurityCheckActivity securityCheckActivity) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.validateAllConditions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$9(SecurityCheckActivity securityCheckActivity, View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.isObscuredByOverlay = false;
        securityCheckActivity.validateAllConditions();
    }

    private final void openAppNotificationSettings() {
        try {
            Intent intent = new Intent();
            if (Build.VERSION.SDK_INT >= 26) {
                intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
                intent.putExtra("android.provider.extra.APP_PACKAGE", getPackageName());
            } else {
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.parse("package:" + getPackageName()));
            }
            startActivity(intent);
        } catch (Exception e7) {
            e7.printStackTrace();
            Intent intent2 = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent2.setData(Uri.parse("package:" + getPackageName()));
            startActivity(intent2);
        }
    }

    private final void promptUsageAccessPermission() {
        C0683m c0683m = new C0683m(this);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4844e = "Izin Keamanan Ujian";
        c0765d.f4846g = "Aplikasi CBT memerlukan izin 'Akses Penggunaan' untuk keamanan selama ujian.";
        c0765d.f4851l = false;
        DialogInterfaceOnClickListenerC0642f0 dialogInterfaceOnClickListenerC0642f0 = new DialogInterfaceOnClickListenerC0642f0(this, 0);
        c0765d.f4847h = "Buka Pengaturan";
        c0765d.f4848i = dialogInterfaceOnClickListenerC0642f0;
        c0765d.f4849j = "Batal";
        c0765d.f4850k = null;
        c0683m.m2192b().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void promptUsageAccessPermission$lambda$17(SecurityCheckActivity securityCheckActivity, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.startActivity(new Intent("android.settings.USAGE_ACCESS_SETTINGS"));
    }

    private final void requestNotificationPermission() {
        int i7 = Build.VERSION.SDK_INT;
        if (i7 < 33) {
            openAppNotificationSettings();
            return;
        }
        if (!((i7 >= 33 || !TextUtils.equals("android.permission.POST_NOTIFICATIONS", "android.permission.POST_NOTIFICATIONS")) ? i7 >= 32 ? AbstractC0914e.m2596a(this, "android.permission.POST_NOTIFICATIONS") : i7 == 31 ? AbstractC0912d.m2595b(this, "android.permission.POST_NOTIFICATIONS") : AbstractC0910c.m2591c(this, "android.permission.POST_NOTIFICATIONS") : false)) {
            requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
            return;
        }
        C0683m c0683m = new C0683m(this);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4844e = "Izin Notifikasi Wajib";
        c0765d.f4846g = "Aplikasi CBT memerlukan izin Notifikasi agar alarm pembekuan layar dapat bekerja.\n\nHarap izinkan Notifikasi di halaman Pengaturan.";
        c0765d.f4851l = false;
        DialogInterfaceOnClickListenerC0642f0 dialogInterfaceOnClickListenerC0642f0 = new DialogInterfaceOnClickListenerC0642f0(this, 1);
        c0765d.f4847h = "Buka Pengaturan";
        c0765d.f4848i = dialogInterfaceOnClickListenerC0642f0;
        c0765d.f4849j = "Batal";
        c0765d.f4850k = null;
        c0683m.m2192b().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestNotificationPermission$lambda$14(SecurityCheckActivity securityCheckActivity, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("this$0", securityCheckActivity);
        securityCheckActivity.openAppNotificationSettings();
    }

    private final void startSecurityPolling() {
        Runnable runnable = new Runnable() { // from class: com.sekolah.cbt.SecurityCheckActivity.startSecurityPolling.1
            @Override // java.lang.Runnable
            public void run() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                SecurityCheckActivity.this.validateAllConditions();
                SecurityCheckActivity.this.handler.postDelayed(this, 500L);
            }
        };
        this.securityCheckRunnable = runnable;
        this.handler.postDelayed(runnable, 500L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean validateAllConditions() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        boolean z6;
        String strM4895b;
        boolean zIsUsingSimpleKeyboard = isUsingSimpleKeyboard();
        String activeBubblePackageName = getActiveBubblePackageName();
        if (activeBubblePackageName == null) {
            this.isObscuredByOverlay = false;
        }
        boolean z7 = !this.isObscuredByOverlay && activeBubblePackageName == null;
        boolean z8 = (isVpnActive() || isProxyActive() || isPrivateDnsActive()) ? false : true;
        boolean zIsDeveloperOptionsEnabled = isDeveloperOptionsEnabled();
        boolean zIsDoNotDisturbEnabled = isDoNotDisturbEnabled();
        boolean zIsUsageAccessGranted = isUsageAccessGranted();
        boolean zIsAppInLockTaskMode = isAppInLockTaskMode();
        boolean zCanWriteSettings = canWriteSettings();
        boolean z9 = (isDeviceRooted() || isEmulatorDevice()) ? false : true;
        boolean zIsApkSignatureValid = isApkSignatureValid();
        boolean zIsNotificationPermissionGranted = isNotificationPermissionGranted();
        TextView textView = this.tvStatusKeyboard;
        if (textView == null) {
            AbstractC2326h.m5102h("tvStatusKeyboard");
            throw null;
        }
        textView.setText(zIsUsingSimpleKeyboard ? "✓ Simple Keyboard Aktif" : "✗ Gunakan Simple Keyboard");
        TextView textView2 = this.tvStatusKeyboard;
        if (textView2 == null) {
            AbstractC2326h.m5102h("tvStatusKeyboard");
            throw null;
        }
        textView2.setTextColor(zIsUsingSimpleKeyboard ? -16744448 : -65536);
        Button button = this.btnFixKeyboard;
        if (button == null) {
            AbstractC2326h.m5102h("btnFixKeyboard");
            throw null;
        }
        button.setVisibility(zIsUsingSimpleKeyboard ? 8 : 0);
        TextView textView3 = this.tvStatusOverlay;
        if (textView3 == null) {
            AbstractC2326h.m5102h("tvStatusOverlay");
            throw null;
        }
        if (z7) {
            strM4895b = "✓ Floating Apps Nonaktif";
            z6 = zIsUsingSimpleKeyboard;
        } else if (activeBubblePackageName != null) {
            z6 = zIsUsingSimpleKeyboard;
            strM4895b = AbstractC2233g0.m4895b("✗ Terdeteksi '", activeBubblePackageName, "' Melayang Aktif!");
        } else {
            z6 = zIsUsingSimpleKeyboard;
            strM4895b = "✗ Terdeteksi Aplikasi Melayang Aktif!";
        }
        textView3.setText(strM4895b);
        TextView textView4 = this.tvStatusOverlay;
        if (textView4 == null) {
            AbstractC2326h.m5102h("tvStatusOverlay");
            throw null;
        }
        textView4.setTextColor(z7 ? -16744448 : -65536);
        Button button2 = this.btnFixOverlay;
        if (button2 == null) {
            AbstractC2326h.m5102h("btnFixOverlay");
            throw null;
        }
        button2.setVisibility(z7 ? 8 : 0);
        TextView textView5 = this.tvStatusVpn;
        if (textView5 == null) {
            AbstractC2326h.m5102h("tvStatusVpn");
            throw null;
        }
        textView5.setText(z8 ? "✓ Jaringan Steril (No VPN/Proxy)" : "✗ Matikan VPN / Proxy / Private DNS");
        TextView textView6 = this.tvStatusVpn;
        if (textView6 == null) {
            AbstractC2326h.m5102h("tvStatusVpn");
            throw null;
        }
        textView6.setTextColor(z8 ? -16744448 : -65536);
        TextView textView7 = this.tvStatusDevMode;
        if (textView7 == null) {
            AbstractC2326h.m5102h("tvStatusDevMode");
            throw null;
        }
        textView7.setText(!zIsDeveloperOptionsEnabled ? "✓ Opsi Pengembang Off" : "✗ Matikan Opsi Pengembang & USB Debugging");
        TextView textView8 = this.tvStatusDevMode;
        if (textView8 == null) {
            AbstractC2326h.m5102h("tvStatusDevMode");
            throw null;
        }
        textView8.setTextColor(!zIsDeveloperOptionsEnabled ? -16744448 : -65536);
        TextView textView9 = this.tvStatusDnd;
        if (textView9 == null) {
            AbstractC2326h.m5102h("tvStatusDnd");
            throw null;
        }
        textView9.setText(zIsDoNotDisturbEnabled ? "✓ Mode Jangan Ganggu (DND) Aktif" : "✗ Aktifkan Mode Jangan Ganggu (Jangan pilih Hening Total)");
        TextView textView10 = this.tvStatusDnd;
        if (textView10 == null) {
            AbstractC2326h.m5102h("tvStatusDnd");
            throw null;
        }
        textView10.setTextColor(zIsDoNotDisturbEnabled ? -16744448 : -65536);
        Button button3 = this.btnFixDnd;
        if (button3 == null) {
            AbstractC2326h.m5102h("btnFixDnd");
            throw null;
        }
        button3.setVisibility(zIsDoNotDisturbEnabled ? 8 : 0);
        TextView textView11 = this.tvStatusUsageAccess;
        if (textView11 == null) {
            AbstractC2326h.m5102h("tvStatusUsageAccess");
            throw null;
        }
        textView11.setText(zIsUsageAccessGranted ? "✓ Akses Penggunaan Diizinkan" : "✗ Izinkan Akses Penggunaan");
        TextView textView12 = this.tvStatusUsageAccess;
        if (textView12 == null) {
            AbstractC2326h.m5102h("tvStatusUsageAccess");
            throw null;
        }
        textView12.setTextColor(zIsUsageAccessGranted ? -16744448 : -65536);
        Button button4 = this.btnFixUsageAccess;
        if (button4 == null) {
            AbstractC2326h.m5102h("btnFixUsageAccess");
            throw null;
        }
        button4.setVisibility(zIsUsageAccessGranted ? 8 : 0);
        TextView textView13 = this.tvStatusPin;
        if (textView13 == null) {
            AbstractC2326h.m5102h("tvStatusPin");
            throw null;
        }
        textView13.setText(zIsAppInLockTaskMode ? "✓ Aplikasi Tersemat (Pinned)" : "✗ Sematkan Aplikasi Terlebih Dahulu");
        TextView textView14 = this.tvStatusPin;
        if (textView14 == null) {
            AbstractC2326h.m5102h("tvStatusPin");
            throw null;
        }
        textView14.setTextColor(zIsAppInLockTaskMode ? -16744448 : -65536);
        Button button5 = this.btnPinApp;
        if (button5 == null) {
            AbstractC2326h.m5102h("btnPinApp");
            throw null;
        }
        button5.setVisibility(zIsAppInLockTaskMode ? 8 : 0);
        Button button6 = this.btnFixWriteSettings;
        if (button6 == null) {
            AbstractC2326h.m5102h("btnFixWriteSettings");
            throw null;
        }
        button6.setVisibility(zCanWriteSettings ? 8 : 0);
        boolean z10 = z6 && z7 && z8 && !zIsDeveloperOptionsEnabled && zIsDoNotDisturbEnabled && zIsUsageAccessGranted && zIsAppInLockTaskMode && zCanWriteSettings && z9 && zIsApkSignatureValid && zIsNotificationPermissionGranted;
        if (this.isNavigatingToExam) {
            return z10;
        }
        Button button7 = this.btnProceed;
        if (button7 != null) {
            button7.setEnabled(z10);
            return z10;
        }
        AbstractC2326h.m5102h("btnProceed");
        throw null;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("ev", motionEvent);
        if ((motionEvent.getFlags() & 1) == 0) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.isObscuredByOverlay = true;
        validateAllConditions();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getWindow().setFlags(8192, 8192);
        if (!isApkSignatureValid()) {
            Toast.makeText(this, "Aplikasi tidak resmi / terdeteksi modifikasi!", 1).show();
            finishAffinity();
            return;
        }
        if (isDeviceRooted() || isEmulatorDevice()) {
            Toast.makeText(this, "Perangkat Root atau Emulator tidak diizinkan mengikuti ujian!", 1).show();
            finishAffinity();
            return;
        }
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            Intent intent = new Intent(this, (Class<?>) MiniGameActivity.class);
            intent.setFlags(335577088);
            startActivity(intent);
            finish();
            return;
        }
        setContentView(R.layout.activity_security_check);
        fetchAndSaveProctorSettingsFromSupabase();
        SharedPreferences sharedPreferences2 = getSharedPreferences("CBT_EXAM_SESSION", 0);
        String stringExtra = getIntent().getStringExtra("EXAM_URL");
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        if (stringExtra == null) {
            stringExtra = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.examUrl = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("STUDENT_NISN");
        if (stringExtra2 == null) {
            stringExtra2 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.studentNisn = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("STUDENT_CLASS");
        if (stringExtra3 == null) {
            stringExtra3 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.studentClass = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("STUDENT_NAME");
        if (stringExtra4 == null) {
            stringExtra4 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.studentName = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("SUBJECT_ID");
        if (stringExtra5 == null) {
            stringExtra5 = "0";
        }
        this.subjectId = stringExtra5;
        String stringExtra6 = getIntent().getStringExtra("SUBJECT_NAME");
        if (stringExtra6 == null) {
            stringExtra6 = HttpUrl.FRAGMENT_ENCODE_SET;
        }
        this.subjectName = stringExtra6;
        String stringExtra7 = getIntent().getStringExtra("END_TIME");
        if (stringExtra7 == null) {
            stringExtra7 = sharedPreferences2.getString("exam_end_time", HttpUrl.FRAGMENT_ENCODE_SET);
        }
        if (stringExtra7 != null) {
            str = stringExtra7;
        }
        this.endTime = str;
        if (this.examUrl.length() <= 0 || AbstractC2326h.m5095a(this.examUrl, "https://forms.google.com")) {
            String string = sharedPreferences2.getString("exam_url", "https://forms.google.com");
            this.examUrl = string != null ? string : "https://forms.google.com";
        } else {
            sharedPreferences2.edit().putString("exam_url", this.examUrl).putString("exam_end_time", this.endTime).apply();
        }
        View viewFindViewById = findViewById(R.id.tvStatusKeyboard);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById);
        this.tvStatusKeyboard = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tvStatusOverlay);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById2);
        this.tvStatusOverlay = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tvStatusVpn);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById3);
        this.tvStatusVpn = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.tvStatusDevMode);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById4);
        this.tvStatusDevMode = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.tvStatusDnd);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById5);
        this.tvStatusDnd = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.tvStatusPin);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById6);
        this.tvStatusPin = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.tvStatusAccessibility);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById7);
        this.tvStatusUsageAccess = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.btnFixKeyboard);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById8);
        this.btnFixKeyboard = (Button) viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.btnFixOverlay);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById9);
        this.btnFixOverlay = (Button) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.btnFixDnd);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById10);
        this.btnFixDnd = (Button) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.btnFixWriteSettings);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById11);
        this.btnFixWriteSettings = (Button) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.btnFixAccessibility);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById12);
        this.btnFixUsageAccess = (Button) viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.btnPinApp);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById13);
        this.btnPinApp = (Button) viewFindViewById13;
        View viewFindViewById14 = findViewById(R.id.btnRefresh);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById14);
        this.btnRefresh = (Button) viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.btnProceed);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById15);
        this.btnProceed = (Button) viewFindViewById15;
        Button button = this.btnFixKeyboard;
        if (button == null) {
            AbstractC2326h.m5102h("btnFixKeyboard");
            throw null;
        }
        final int i7 = 3;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i7) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button2 = this.btnFixOverlay;
        if (button2 == null) {
            AbstractC2326h.m5102h("btnFixOverlay");
            throw null;
        }
        final int i8 = 4;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i8) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button3 = this.btnFixDnd;
        if (button3 == null) {
            AbstractC2326h.m5102h("btnFixDnd");
            throw null;
        }
        final int i9 = 5;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i9) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button4 = this.btnFixWriteSettings;
        if (button4 == null) {
            AbstractC2326h.m5102h("btnFixWriteSettings");
            throw null;
        }
        final int i10 = 6;
        button4.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i10) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button5 = this.btnFixUsageAccess;
        if (button5 == null) {
            AbstractC2326h.m5102h("btnFixUsageAccess");
            throw null;
        }
        final int i11 = 7;
        button5.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i11) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button6 = this.btnPinApp;
        if (button6 == null) {
            AbstractC2326h.m5102h("btnPinApp");
            throw null;
        }
        final int i12 = 0;
        button6.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i12) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button7 = this.btnRefresh;
        if (button7 == null) {
            AbstractC2326h.m5102h("btnRefresh");
            throw null;
        }
        final int i13 = 1;
        button7.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i13) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        Button button8 = this.btnProceed;
        if (button8 == null) {
            AbstractC2326h.m5102h("btnProceed");
            throw null;
        }
        final int i14 = 2;
        button8.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.d0

            /* renamed from: d */
            public final /* synthetic */ SecurityCheckActivity f4198d;

            {
                this.f4198d = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
                switch (i14) {
                    case 0:
                        SecurityCheckActivity.onCreate$lambda$8(this.f4198d, view);
                        break;
                    case 1:
                        SecurityCheckActivity.onCreate$lambda$9(this.f4198d, view);
                        break;
                    case 2:
                        SecurityCheckActivity.onCreate$lambda$12(this.f4198d, view);
                        break;
                    case 3:
                        SecurityCheckActivity.onCreate$lambda$1(this.f4198d, view);
                        break;
                    case 4:
                        SecurityCheckActivity.onCreate$lambda$2(this.f4198d, view);
                        break;
                    case 5:
                        SecurityCheckActivity.onCreate$lambda$3(this.f4198d, view);
                        break;
                    case 6:
                        SecurityCheckActivity.onCreate$lambda$5(this.f4198d, view);
                        break;
                    default:
                        SecurityCheckActivity.onCreate$lambda$6(this.f4198d, view);
                        break;
                }
            }
        });
        if (!isNotificationPermissionGranted()) {
            requestNotificationPermission();
        }
        startSecurityPolling();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        Runnable runnable = this.securityCheckRunnable;
        if (runnable != null) {
            this.handler.removeCallbacks(runnable);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        AbstractC2326h.m5099e("permissions", strArr);
        AbstractC2326h.m5099e("grantResults", iArr);
        super.onRequestPermissionsResult(i7, strArr, iArr);
        if (i7 == 101) {
            validateAllConditions();
            if (iArr.length != 0 && iArr[0] == 0) {
                return;
            }
            Toast.makeText(this, "Buka Pengaturan dan aktifkan Izin Notifikasi!", 1).show();
            openAppNotificationSettings();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        super.onResume();
        if (this.isNavigatingToExam) {
            return;
        }
        validateAllConditions();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z6) throws PackageManager.NameNotFoundException, NoSuchAlgorithmException {
        super.onWindowFocusChanged(z6);
        if (!z6 || this.isNavigatingToExam) {
            return;
        }
        validateAllConditions();
    }
}
