package com.sekolah.cbt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import java.util.Locale;
import okhttp3.HttpUrl;
import p063h6.AbstractC0970d;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class MainActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private String studentNisn = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentClass = "X-1";
    private String studentName = "Siswa";

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MainActivity mainActivity, View view) {
        AbstractC2326h.m5099e("this$0", mainActivity);
        mainActivity.validateAndOpenSubjectPage("X");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$2(MainActivity mainActivity, View view) {
        AbstractC2326h.m5099e("this$0", mainActivity);
        mainActivity.validateAndOpenSubjectPage("XI");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$3(MainActivity mainActivity, View view) {
        AbstractC2326h.m5099e("this$0", mainActivity);
        mainActivity.validateAndOpenSubjectPage("XII");
    }

    private final void redirectToMiniGame() {
        Intent intent = new Intent(this, (Class<?>) MiniGameActivity.class);
        intent.setFlags(335577088);
        startActivity(intent);
        finish();
    }

    private final void validateAndOpenSubjectPage(String str) {
        String upperCase = AbstractC0970d.m2715N0((String) AbstractC0970d.m2709H0((CharSequence) AbstractC0970d.m2709H0(this.studentClass, new String[]{"-"}).get(0), new String[]{" "}).get(0)).toString().toUpperCase(Locale.ROOT);
        AbstractC2326h.m5098d("toUpperCase(...)", upperCase);
        if (upperCase.equals(str)) {
            Intent intent = new Intent(this, (Class<?>) SubjectSelectionActivity.class);
            intent.putExtra("STUDENT_NISN", this.studentNisn);
            intent.putExtra("STUDENT_CLASS", this.studentClass);
            intent.putExtra("STUDENT_NAME", this.studentName);
            startActivity(intent);
            return;
        }
        Toast.makeText(this, "Akses Ditolak! Anda terdaftar di Kelas " + this.studentClass + " (Hanya dapat mengakses Kelas " + upperCase + ")", 1).show();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            redirectToMiniGame();
            return;
        }
        setContentView(R.layout.activity_main);
        SharedPreferences sharedPreferences2 = getSharedPreferences("CBT_USER_DATA", 0);
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        String string = sharedPreferences2.getString("STUDENT_NISN", HttpUrl.FRAGMENT_ENCODE_SET);
        if (string != null) {
            str = string;
        }
        String string2 = sharedPreferences2.getString("STUDENT_CLASS", "X-1");
        String str2 = string2 != null ? string2 : "X-1";
        String string3 = sharedPreferences2.getString("STUDENT_NAME", "Siswa");
        String str3 = string3 != null ? string3 : "Siswa";
        String stringExtra = getIntent().getStringExtra("STUDENT_NISN");
        if (stringExtra != null) {
            str = stringExtra;
        }
        this.studentNisn = str;
        String stringExtra2 = getIntent().getStringExtra("STUDENT_CLASS");
        if (stringExtra2 != null) {
            str2 = stringExtra2;
        }
        this.studentClass = str2;
        String stringExtra3 = getIntent().getStringExtra("STUDENT_NAME");
        if (stringExtra3 != null) {
            str3 = stringExtra3;
        }
        this.studentName = str3;
        TextView textView = (TextView) findViewById(R.id.tvWelcomeNisn);
        textView.setMaxLines(6);
        textView.setSingleLine(false);
        textView.setLineSpacing(6.0f, 1.15f);
        StringBuilder sb = new StringBuilder("Selamat Datang,\n");
        sb.append("Nama Lengkap : " + this.studentName);
        sb.append('\n');
        sb.append("Kelas / Rombel : " + this.studentClass);
        sb.append('\n');
        sb.append("NISN : " + this.studentNisn);
        String string4 = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string4);
        textView.setText(string4);
        CardView cardView = (CardView) findViewById(R.id.cardKelasX);
        CardView cardView2 = (CardView) findViewById(R.id.cardKelasXI);
        CardView cardView3 = (CardView) findViewById(R.id.cardKelasXII);
        cardView.setOnClickListener(new ViewOnClickListenerC0660t(0, this));
        cardView2.setOnClickListener(new ViewOnClickListenerC0660t(1, this));
        cardView3.setOnClickListener(new ViewOnClickListenerC0660t(2, this));
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        if (sharedPreferences.getBoolean("is_exam_finished", false)) {
            redirectToMiniGame();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z6) {
        super.onWindowFocusChanged(z6);
        if (z6 || !ExamState.INSTANCE.isExamActive() || Build.VERSION.SDK_INT >= 31) {
            return;
        }
        try {
            sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }
}
