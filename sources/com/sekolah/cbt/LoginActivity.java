package com.sekolah.cbt;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.File;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p025d0.C0683m;
import p040f.C0765d;
import p059h2.AbstractC0918g;
import p063h6.AbstractC0970d;
import p063h6.AbstractC0978l;
import p075j2.AbstractC1121d;
import p187z.AbstractC2233g0;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class LoginActivity extends AppCompatActivity {
    public static final int $stable = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.String] */
    private final void authenticateStudentFromSupabase(OkHttpClient okHttpClient, final String str, String str2, final int i7, final Button button) throws JSONException {
        ?? r32;
        Exception exc;
        Button button2;
        String strString;
        ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpointM2185b = AbstractC0644g0.m2185b(i7);
        try {
            Request.Builder builderAddHeader = new Request.Builder().url(serverConfig$SupabaseEndpointM2185b.getUrl() + "/rest/v1/students?nisn=eq." + str + "&select=nama,student_class,password&limit=1").addHeader("apikey", serverConfig$SupabaseEndpointM2185b.getAnonKey());
            r32 = "Authorization";
            String anonKey = serverConfig$SupabaseEndpointM2185b.getAnonKey();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(anonKey);
            ResponseBody responseBodyBody = okHttpClient.newCall(builderAddHeader.addHeader("Authorization", sb.toString()).addHeader("x-cbt-version", String.valueOf(3)).get().build()).execute().body();
            if (responseBodyBody != null) {
                try {
                    strString = responseBodyBody.string();
                } catch (Exception e7) {
                    exc = e7;
                    button2 = button;
                    exc.printStackTrace();
                    runOnUiThread(new RunnableC0653m(button2, this, 1));
                }
            } else {
                strString = null;
            }
            try {
                if (strString != null && strString.length() != 0 && !strString.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                    JSONObject jSONObject = new JSONArray(strString).getJSONObject(0);
                    final String strOptString = jSONObject.optString("nama", "Siswa");
                    final String strOptString2 = jSONObject.optString("student_class", "X-1");
                    String strOptString3 = jSONObject.optString("password", HttpUrl.FRAGMENT_ENCODE_SET);
                    AbstractC2326h.m5096b(strOptString3);
                    final boolean zM5095a = (strOptString3.length() <= 0 || strOptString3.equals("null")) ? AbstractC2326h.m5095a(str, str2) : strOptString3.equals(str2);
                    runOnUiThread(new Runnable() { // from class: com.sekolah.cbt.n
                        @Override // java.lang.Runnable
                        public final void run() {
                            LoginActivity.authenticateStudentFromSupabase$lambda$8(button, zM5095a, this, strOptString, str, strOptString2, i7);
                        }
                    });
                    return;
                }
                runOnUiThread(new RunnableC0655o(button, this, i7));
            } catch (Exception e8) {
                e = e8;
                exc = e;
                button2 = r32;
                exc.printStackTrace();
                runOnUiThread(new RunnableC0653m(button2, this, 1));
            }
        } catch (Exception e9) {
            e = e9;
            r32 = button;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authenticateStudentFromSupabase$lambda$10(Button button, LoginActivity loginActivity) {
        AbstractC2326h.m5099e("$btnLogin", button);
        AbstractC2326h.m5099e("this$0", loginActivity);
        button.setEnabled(true);
        Toast.makeText(loginActivity, "Gagal terhubung ke server database", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authenticateStudentFromSupabase$lambda$8(Button button, boolean z6, LoginActivity loginActivity, String str, String str2, String str3, int i7) {
        AbstractC2326h.m5099e("$btnLogin", button);
        AbstractC2326h.m5099e("this$0", loginActivity);
        AbstractC2326h.m5099e("$nisn", str2);
        button.setEnabled(true);
        if (!z6) {
            Toast.makeText(loginActivity, "Password salah!", 0).show();
            return;
        }
        Toast.makeText(loginActivity, "Login Berhasil. Selamat Datang " + str, 0).show();
        SharedPreferences sharedPreferences = loginActivity.getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", false).commit();
        ExamState.INSTANCE.resetAll();
        UserSession userSession = new UserSession(loginActivity);
        AbstractC2326h.m5096b(str3);
        AbstractC2326h.m5096b(str);
        userSession.saveSession(str2, str3, str);
        List list = AbstractC0644g0.f4211a;
        loginActivity.getSharedPreferences("CBT_USER_DATA", 0).edit().putInt("TINGKAT_INDEX", i7).commit();
        Intent intent = new Intent(loginActivity, (Class<?>) MainActivity.class);
        intent.putExtra("STUDENT_NISN", str2);
        intent.putExtra("STUDENT_CLASS", str3);
        intent.putExtra("STUDENT_NAME", str);
        loginActivity.startActivity(intent);
        loginActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void authenticateStudentFromSupabase$lambda$9(Button button, LoginActivity loginActivity, int i7) {
        AbstractC2326h.m5099e("$btnLogin", button);
        AbstractC2326h.m5099e("this$0", loginActivity);
        button.setEnabled(true);
        List list = AbstractC0644g0.f4211a;
        Toast.makeText(loginActivity, "NISN tidak terdaftar di " + AbstractC0644g0.f4211a.get(i7) + ". Periksa pilihan kelas!", 1).show();
    }

    private final void checkAppVersionAndAuthenticate(final String str, final String str2, final int i7, final Button button) {
        final ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpointM2185b = AbstractC0644g0.m2185b(i7);
        new Thread(new Runnable() { // from class: com.sekolah.cbt.p
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                LoginActivity.checkAppVersionAndAuthenticate$lambda$4(serverConfig$SupabaseEndpointM2185b, 3, this, str, str2, i7, button);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAppVersionAndAuthenticate$lambda$4(ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, final int i7, final LoginActivity loginActivity, String str, String str2, int i8, Button button) throws JSONException {
        LoginActivity loginActivity2;
        final Button button2;
        Exception exc;
        OkHttpClient okHttpClient;
        String strString;
        String str3;
        String str4;
        int i9;
        Button button3;
        AbstractC2326h.m5099e("$server", serverConfig$SupabaseEndpoint);
        AbstractC2326h.m5099e("this$0", loginActivity);
        AbstractC2326h.m5099e("$nisn", str);
        AbstractC2326h.m5099e("$inputPass", str2);
        AbstractC2326h.m5099e("$btnLogin", button);
        try {
            okHttpClient = new OkHttpClient();
            ResponseBody responseBodyBody = okHttpClient.newCall(new Request.Builder().url(serverConfig$SupabaseEndpoint.getUrl() + "/rest/v1/app_settings?id=eq.1&select=*").addHeader("apikey", serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("Authorization", "Bearer " + serverConfig$SupabaseEndpoint.getAnonKey()).addHeader("x-cbt-version", String.valueOf(i7)).get().build()).execute().body();
            if (responseBodyBody != null) {
                try {
                    strString = responseBodyBody.string();
                } catch (Exception e7) {
                    exc = e7;
                    loginActivity2 = loginActivity;
                    button2 = button;
                    exc.printStackTrace();
                    loginActivity2.runOnUiThread(new RunnableC0653m(button2, loginActivity2, 0));
                }
            } else {
                strString = null;
            }
            if (strString == null || strString.length() == 0) {
                loginActivity2 = loginActivity;
                str3 = str;
                str4 = str2;
                i9 = i8;
                button3 = button;
            } else {
                if (!strString.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI)) {
                    JSONObject jSONObject = new JSONArray(strString).getJSONObject(0);
                    final int iOptInt = jSONObject.optInt("min_app_version", 1);
                    String strOptString = jSONObject.optString("update_url", HttpUrl.FRAGMENT_ENCODE_SET);
                    AbstractC2326h.m5098d("optString(...)", strOptString);
                    final String string = AbstractC0970d.m2715N0(strOptString).toString();
                    String strOptString2 = jSONObject.optString("exit_password", "adminsman120262027");
                    ExamState examState = ExamState.INSTANCE;
                    AbstractC2326h.m5096b(strOptString2);
                    examState.setExitPassword(strOptString2);
                    loginActivity.getSharedPreferences("CBT_APP_SETTINGS", 0).edit().putString("admin_exit_password", strOptString2).commit();
                    if (i7 < iOptInt) {
                        button2 = button;
                        try {
                            loginActivity2 = loginActivity;
                            try {
                                loginActivity2.runOnUiThread(new Runnable() { // from class: com.sekolah.cbt.l
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        LoginActivity.checkAppVersionAndAuthenticate$lambda$4$lambda$2(button2, loginActivity, i7, iOptInt, string);
                                    }
                                });
                                return;
                            } catch (Exception e8) {
                                e = e8;
                                exc = e;
                                exc.printStackTrace();
                                loginActivity2.runOnUiThread(new RunnableC0653m(button2, loginActivity2, 0));
                            }
                        } catch (Exception e9) {
                            e = e9;
                            loginActivity2 = loginActivity;
                        }
                    }
                }
                loginActivity2 = loginActivity;
                str3 = str;
                str4 = str2;
                i9 = i8;
                button3 = button;
            }
        } catch (Exception e10) {
            e = e10;
            loginActivity2 = loginActivity;
            button2 = button;
        }
        try {
            loginActivity2.authenticateStudentFromSupabase(okHttpClient, str3, str4, i9, button3);
        } catch (Exception e11) {
            e = e11;
            button2 = button3;
            exc = e;
            exc.printStackTrace();
            loginActivity2.runOnUiThread(new RunnableC0653m(button2, loginActivity2, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAppVersionAndAuthenticate$lambda$4$lambda$2(Button button, LoginActivity loginActivity, int i7, int i8, String str) {
        AbstractC2326h.m5099e("$btnLogin", button);
        AbstractC2326h.m5099e("this$0", loginActivity);
        AbstractC2326h.m5099e("$updateUrl", str);
        button.setEnabled(true);
        loginActivity.showForceUpdateDialog(i7, i8, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkAppVersionAndAuthenticate$lambda$4$lambda$3(Button button, LoginActivity loginActivity) {
        AbstractC2326h.m5099e("$btnLogin", button);
        AbstractC2326h.m5099e("this$0", loginActivity);
        button.setEnabled(true);
        Toast.makeText(loginActivity, "Gagal terhubung ke server database", 0).show();
    }

    private final boolean isDeviceRootedOrEmulator() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
        for (int i7 = 0; i7 < 10; i7++) {
            if (new File(strArr[i7]).exists()) {
                return true;
            }
        }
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
        String str4 = Build.HARDWARE;
        AbstractC2326h.m5098d("HARDWARE", str4);
        if (AbstractC0970d.m2716u0(str4, "goldfish", false) || AbstractC0970d.m2716u0(str4, "ranchu", false)) {
            return true;
        }
        String str5 = Build.PRODUCT;
        AbstractC2326h.m5098d("PRODUCT", str5);
        return AbstractC0970d.m2716u0(str5, "sdk_gphone", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(EditText editText, EditText editText2, Spinner spinner, LoginActivity loginActivity, Button button, View view) {
        AbstractC2326h.m5099e("this$0", loginActivity);
        String string = AbstractC0970d.m2715N0(editText.getText().toString()).toString();
        String string2 = AbstractC0970d.m2715N0(editText2.getText().toString()).toString();
        int selectedItemPosition = spinner.getSelectedItemPosition();
        if (string.length() == 0 || string2.length() == 0) {
            Toast.makeText(loginActivity, "NISN dan Password wajib diisi!", 0).show();
            return;
        }
        int i7 = 0;
        while (true) {
            if (i7 < string.length()) {
                if (!Character.isDigit(string.charAt(i7))) {
                    break;
                } else {
                    i7++;
                }
            } else if (string.length() >= 5) {
                button.setEnabled(false);
                loginActivity.checkAppVersionAndAuthenticate(string, string2, selectedItemPosition, button);
                return;
            }
        }
        Toast.makeText(loginActivity, "Format NISN tidak valid!", 1).show();
    }

    private final void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT < 33 || AbstractC1121d.m2979a(this, "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        AbstractC0918g.m2597d(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 101);
    }

    private final void showForceUpdateDialog(int i7, int i8, String str) {
        C0683m c0683m = new C0683m(this);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4844e = "Pembaruan Aplikasi Wajib";
        c0765d.f4846g = "Gunakan CBT SMAN 1 Jakarta versi " + i8 + ".0! Versi aplikasi Anda saat ini (v" + i7 + ".0) sudah tidak didukung.";
        c0765d.f4851l = false;
        DialogInterfaceOnClickListenerC0657q dialogInterfaceOnClickListenerC0657q = new DialogInterfaceOnClickListenerC0657q(this, 0);
        c0765d.f4849j = "Keluar";
        c0765d.f4850k = dialogInterfaceOnClickListenerC0657q;
        if (str.length() > 0) {
            String strM4894a = AbstractC2233g0.m4894a("Unduh Versi ", i8, ".0");
            DialogInterfaceOnClickListenerC0658r dialogInterfaceOnClickListenerC0658r = new DialogInterfaceOnClickListenerC0658r(this, str, 0);
            c0765d.f4847h = strM4894a;
            c0765d.f4848i = dialogInterfaceOnClickListenerC0658r;
        }
        c0683m.m2192b().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showForceUpdateDialog$lambda$5(LoginActivity loginActivity, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("this$0", loginActivity);
        loginActivity.finishAffinity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showForceUpdateDialog$lambda$6(LoginActivity loginActivity, String str, DialogInterface dialogInterface, int i7) {
        AbstractC2326h.m5099e("this$0", loginActivity);
        AbstractC2326h.m5099e("$updateUrl", str);
        try {
            loginActivity.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        loginActivity.finishAffinity();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            startActivity(new Intent(this, (Class<?>) MiniGameActivity.class));
            finish();
            return;
        }
        if (isDeviceRootedOrEmulator()) {
            Toast.makeText(this, "Aplikasi tidak dapat dijalankan di perangkat Root / Emulator!", 1).show();
            finishAffinity();
            return;
        }
        setContentView(R.layout.activity_login);
        requestNotificationPermission();
        final Spinner spinner = (Spinner) findViewById(R.id.spTingkat);
        final EditText editText = (EditText) findViewById(R.id.etNisn);
        final EditText editText2 = (EditText) findViewById(R.id.etPassword);
        final Button button = (Button) findViewById(R.id.btnLogin);
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, AbstractC0644g0.f4211a));
        editText.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        editText2.setText(HttpUrl.FRAGMENT_ENCODE_SET);
        button.setOnClickListener(new View.OnClickListener() { // from class: com.sekolah.cbt.s
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LoginActivity.onCreate$lambda$1(editText, editText2, spinner, this, button, view);
            }
        });
    }
}
