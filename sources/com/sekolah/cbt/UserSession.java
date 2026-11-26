package com.sekolah.cbt;

import android.content.Context;
import android.content.SharedPreferences;
import okhttp3.HttpUrl;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class UserSession {
    public static final int $stable = 8;
    private final SharedPreferences pref;

    public UserSession(Context context) {
        AbstractC2326h.m5099e("context", context);
        SharedPreferences sharedPreferences = context.getSharedPreferences("CBT_USER_DATA", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        this.pref = sharedPreferences;
    }

    public final void clearSession() {
        this.pref.edit().clear().commit();
    }

    public final String getClass() {
        String string = this.pref.getString("STUDENT_CLASS", "X-1");
        return string == null ? "X-1" : string;
    }

    public final String getName() {
        String string = this.pref.getString("STUDENT_NAME", "Siswa");
        return string == null ? "Siswa" : string;
    }

    public final String getNisn() {
        String string = this.pref.getString("STUDENT_NISN", HttpUrl.FRAGMENT_ENCODE_SET);
        return string == null ? HttpUrl.FRAGMENT_ENCODE_SET : string;
    }

    public final boolean isLoggedIn() {
        return this.pref.getBoolean("IS_LOGGED_IN", false);
    }

    public final void saveSession(String str, String str2, String str3) {
        AbstractC2326h.m5099e("nisn", str);
        AbstractC2326h.m5099e("studentClass", str2);
        AbstractC2326h.m5099e("name", str3);
        SharedPreferences.Editor editorEdit = this.pref.edit();
        editorEdit.putString("STUDENT_NISN", str);
        editorEdit.putString("STUDENT_CLASS", str2);
        editorEdit.putString("STUDENT_NAME", str3);
        editorEdit.putBoolean("IS_LOGGED_IN", true);
        editorEdit.commit();
    }
}
