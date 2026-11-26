package com.sekolah.cbt;

import android.content.Intent;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.p008ui.platform.RunnableC0120d0;
import androidx.recyclerview.widget.AbstractC0354e1;
import androidx.recyclerview.widget.AbstractC0356f0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.sekolah.cbt.SubjectSelectionActivity;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p025d0.C0683m;
import p040f.C0765d;
import p063h6.AbstractC0970d;
import p093l5.C1386i;
import p101m5.AbstractC1447m;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2323e;
import p193z5.AbstractC2326h;
import p193z5.AbstractC2327i;
import p193z5.C2329k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public final class SubjectSelectionActivity extends AppCompatActivity {
    public static final int $stable = 8;
    private ExamAdapter adapter;
    private MediaPlayer blockedMediaPlayer;
    private RecyclerView rvSubjectList;
    private String studentNisn = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentClass = HttpUrl.FRAGMENT_ENCODE_SET;
    private String studentName = "Siswa";
    private final List<ExamItem> examList = new ArrayList();

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public final class ExamAdapter extends AbstractC0356f0 {
        private final List<ExamItem> items;
        private final InterfaceC2210c onItemClick;
        final /* synthetic */ SubjectSelectionActivity this$0;

        /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
        public final class ViewHolder extends AbstractC0354e1 {
            private final Button btnStart;
            final /* synthetic */ ExamAdapter this$0;
            private final TextView tvSubtitle;
            private final TextView tvTitle;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ViewHolder(ExamAdapter examAdapter, View view) {
                super(view);
                AbstractC2326h.m5099e("view", view);
                this.this$0 = examAdapter;
                View viewFindViewById = view.findViewById(R.id.tvSubjectTitle);
                AbstractC2326h.m5098d("findViewById(...)", viewFindViewById);
                this.tvTitle = (TextView) viewFindViewById;
                View viewFindViewById2 = view.findViewById(R.id.tvSubjectClassTarget);
                AbstractC2326h.m5098d("findViewById(...)", viewFindViewById2);
                this.tvSubtitle = (TextView) viewFindViewById2;
                View viewFindViewById3 = view.findViewById(R.id.btnStartExamItem);
                AbstractC2326h.m5098d("findViewById(...)", viewFindViewById3);
                this.btnStart = (Button) viewFindViewById3;
            }

            public final Button getBtnStart() {
                return this.btnStart;
            }

            public final TextView getTvSubtitle() {
                return this.tvSubtitle;
            }

            public final TextView getTvTitle() {
                return this.tvTitle;
            }
        }

        public ExamAdapter(SubjectSelectionActivity subjectSelectionActivity, List<ExamItem> list, InterfaceC2210c interfaceC2210c) {
            AbstractC2326h.m5099e("items", list);
            AbstractC2326h.m5099e("onItemClick", interfaceC2210c);
            this.this$0 = subjectSelectionActivity;
            this.items = list;
            this.onItemClick = interfaceC2210c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$0(ExamAdapter examAdapter, ExamItem examItem, View view) {
            AbstractC2326h.m5099e("this$0", examAdapter);
            AbstractC2326h.m5099e("$item", examItem);
            examAdapter.onItemClick.invoke(examItem);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onBindViewHolder$lambda$1(ExamAdapter examAdapter, ExamItem examItem, View view) {
            AbstractC2326h.m5099e("this$0", examAdapter);
            AbstractC2326h.m5099e("$item", examItem);
            examAdapter.onItemClick.invoke(examItem);
        }

        @Override // androidx.recyclerview.widget.AbstractC0356f0
        public int getItemCount() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.AbstractC0356f0
        public void onBindViewHolder(ViewHolder viewHolder, int i7) {
            AbstractC2326h.m5099e("holder", viewHolder);
            final ExamItem examItem = this.items.get(i7);
            viewHolder.getTvTitle().setText(examItem.getSubjectName());
            viewHolder.getTvSubtitle().setText("Soal Aktif Rombel " + this.this$0.studentClass);
            final int i8 = 0;
            viewHolder.getBtnStart().setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.j0

                /* renamed from: d */
                public final /* synthetic */ SubjectSelectionActivity.ExamAdapter f4231d;

                {
                    this.f4231d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i8) {
                        case 0:
                            SubjectSelectionActivity.ExamAdapter.onBindViewHolder$lambda$0(this.f4231d, examItem, view);
                            break;
                        default:
                            SubjectSelectionActivity.ExamAdapter.onBindViewHolder$lambda$1(this.f4231d, examItem, view);
                            break;
                    }
                }
            });
            final int i9 = 1;
            viewHolder.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.sekolah.cbt.j0

                /* renamed from: d */
                public final /* synthetic */ SubjectSelectionActivity.ExamAdapter f4231d;

                {
                    this.f4231d = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    switch (i9) {
                        case 0:
                            SubjectSelectionActivity.ExamAdapter.onBindViewHolder$lambda$0(this.f4231d, examItem, view);
                            break;
                        default:
                            SubjectSelectionActivity.ExamAdapter.onBindViewHolder$lambda$1(this.f4231d, examItem, view);
                            break;
                    }
                }
            });
        }

        @Override // androidx.recyclerview.widget.AbstractC0356f0
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i7) {
            AbstractC2326h.m5099e("parent", viewGroup);
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_subject_card, viewGroup, false);
            AbstractC2326h.m5096b(viewInflate);
            return new ViewHolder(this, viewInflate);
        }
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    /* renamed from: com.sekolah.cbt.SubjectSelectionActivity$onCreate$5 */
    public static final class C06305 extends AbstractC2327i implements InterfaceC2210c {
        public C06305() {
            super(1);
        }

        @Override // p186y5.InterfaceC2210c
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((ExamItem) obj);
            return C1386i.f6605a;
        }

        public final void invoke(ExamItem examItem) {
            AbstractC2326h.m5099e("exam", examItem);
            SubjectSelectionActivity.this.checkSubmissionAndOpen(examItem.getId(), examItem.getSubjectName(), examItem.getFormUrl(), examItem.getEndTime());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkSubmissionAndOpen(long j7, String str, String str2, String str3) {
        new Thread(new RunnableC0646h0(j7, AbstractC0644g0.m2184a(this), this, str, str2, str3)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkSubmissionAndOpen$lambda$9(final long j7, ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, final SubjectSelectionActivity subjectSelectionActivity, final String str, final String str2, final String str3) {
        AbstractC2326h.m5099e("$server", serverConfig$SupabaseEndpoint);
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        AbstractC2326h.m5099e("$subjectName", str);
        AbstractC2326h.m5099e("$url", str2);
        AbstractC2326h.m5099e("$endTime", str3);
        try {
            OkHttpClient okHttpClient = new OkHttpClient();
            String strValueOf = String.valueOf(j7);
            Request.Builder builderAddHeader = new Request.Builder().url(serverConfig$SupabaseEndpoint.getUrl() + "/rest/v1/exam_submissions?nisn=eq." + subjectSelectionActivity.studentNisn + "&subject_id=eq." + strValueOf).addHeader("apikey", serverConfig$SupabaseEndpoint.getAnonKey());
            String anonKey = serverConfig$SupabaseEndpoint.getAnonKey();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(anonKey);
            ResponseBody responseBodyBody = okHttpClient.newCall(builderAddHeader.addHeader("Authorization", sb.toString()).addHeader("x-cbt-version", "3").get().build()).execute().body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            C2329k c2329k = new C2329k();
            if (strString != null && strString.length() != 0 && !strString.equals(HttpUrl.PATH_SEGMENT_ENCODE_SET_URI) && new JSONArray(strString).getJSONObject(0).optBoolean("is_completed", false)) {
                c2329k.f9481c = true;
            }
            subjectSelectionActivity.runOnUiThread(new RunnableC0646h0(c2329k, subjectSelectionActivity, j7, str, str2, str3));
        } catch (Exception e7) {
            e7.printStackTrace();
            subjectSelectionActivity.runOnUiThread(new Runnable() { // from class: com.sekolah.cbt.i0
                @Override // java.lang.Runnable
                public final void run() {
                    SubjectSelectionActivity.checkSubmissionAndOpen$lambda$9$lambda$8(this.f4225c, j7, str, str2, str3);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkSubmissionAndOpen$lambda$9$lambda$7(C2329k c2329k, SubjectSelectionActivity subjectSelectionActivity, long j7, String str, String str2, String str3) throws IllegalStateException {
        AbstractC2326h.m5099e("$isBlocked", c2329k);
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        AbstractC2326h.m5099e("$subjectName", str);
        AbstractC2326h.m5099e("$url", str2);
        AbstractC2326h.m5099e("$endTime", str3);
        if (!c2329k.f9481c) {
            subjectSelectionActivity.openExam(j7, str, str2, str3);
            return;
        }
        subjectSelectionActivity.playBlockedSound();
        C0683m c0683m = new C0683m(subjectSelectionActivity);
        C0765d c0765d = (C0765d) c0683m.f4317d;
        c0765d.f4844e = "Akses Ditolak!";
        c0765d.f4846g = "Anda sudah pernah mengirimkan jawaban untuk mata pelajaran ini. Silakan hubungi Panitia jika memerlukan izin ujian ulang.";
        c0765d.f4842c = android.R.drawable.ic_dialog_alert;
        c0765d.f4847h = "Baiklah, suhu";
        c0765d.f4848i = null;
        c0683m.m2192b().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkSubmissionAndOpen$lambda$9$lambda$8(SubjectSelectionActivity subjectSelectionActivity, long j7, String str, String str2, String str3) {
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        AbstractC2326h.m5099e("$subjectName", str);
        AbstractC2326h.m5099e("$url", str2);
        AbstractC2326h.m5099e("$endTime", str3);
        subjectSelectionActivity.openExam(j7, str, str2, str3);
    }

    private final void fetchExamsFromSupabase() {
        new Thread(new RunnableC0120d0(5, AbstractC0644g0.m2184a(this), this)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchExamsFromSupabase$lambda$6(ServerConfig$SupabaseEndpoint serverConfig$SupabaseEndpoint, SubjectSelectionActivity subjectSelectionActivity) throws JSONException {
        AbstractC2326h.m5099e("$server", serverConfig$SupabaseEndpoint);
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        try {
            OkHttpClient okHttpClient = new OkHttpClient();
            Request.Builder builderAddHeader = new Request.Builder().url(serverConfig$SupabaseEndpoint.getUrl() + "/rest/v1/exams?student_class=eq." + subjectSelectionActivity.studentClass + "&is_active=eq.true").addHeader("apikey", serverConfig$SupabaseEndpoint.getAnonKey());
            String anonKey = serverConfig$SupabaseEndpoint.getAnonKey();
            StringBuilder sb = new StringBuilder("Bearer ");
            sb.append(anonKey);
            ResponseBody responseBodyBody = okHttpClient.newCall(builderAddHeader.addHeader("Authorization", sb.toString()).addHeader("x-cbt-version", "3").get().build()).execute().body();
            String strString = responseBodyBody != null ? responseBodyBody.string() : null;
            ArrayList arrayList = new ArrayList();
            if (strString != null && strString.length() != 0) {
                JSONArray jSONArray = new JSONArray(strString);
                Date date = new Date();
                int length = jSONArray.length();
                for (int i7 = 0; i7 < length; i7++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i7);
                    long j7 = jSONObject.getLong("id");
                    String string = jSONObject.getString("subject_name");
                    String string2 = jSONObject.getString("form_url");
                    boolean zIsNull = jSONObject.isNull("start_time");
                    String strOptString = HttpUrl.FRAGMENT_ENCODE_SET;
                    String strOptString2 = zIsNull ? HttpUrl.FRAGMENT_ENCODE_SET : jSONObject.optString("start_time", HttpUrl.FRAGMENT_ENCODE_SET);
                    if (!jSONObject.isNull("end_time")) {
                        strOptString = jSONObject.optString("end_time", HttpUrl.FRAGMENT_ENCODE_SET);
                    }
                    Date supabaseTimestamp = subjectSelectionActivity.parseSupabaseTimestamp(strOptString2);
                    boolean z6 = supabaseTimestamp == null || !date.before(supabaseTimestamp);
                    Date supabaseTimestamp2 = subjectSelectionActivity.parseSupabaseTimestamp(strOptString);
                    if (supabaseTimestamp2 != null && date.after(supabaseTimestamp2)) {
                        z6 = false;
                    }
                    if (z6) {
                        String str = strOptString;
                        AbstractC2326h.m5096b(string);
                        AbstractC2326h.m5096b(string2);
                        AbstractC2326h.m5096b(str);
                        arrayList.add(new ExamItem(j7, string, string2, str));
                    }
                }
            }
            subjectSelectionActivity.runOnUiThread(new RunnableC0120d0(6, subjectSelectionActivity, arrayList));
        } catch (Exception e7) {
            e7.printStackTrace();
            subjectSelectionActivity.runOnUiThread(new RunnableC0631a(subjectSelectionActivity, 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchExamsFromSupabase$lambda$6$lambda$4(SubjectSelectionActivity subjectSelectionActivity, List list) {
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        AbstractC2326h.m5099e("$fetchedExams", list);
        subjectSelectionActivity.examList.clear();
        subjectSelectionActivity.examList.addAll(list);
        ExamAdapter examAdapter = subjectSelectionActivity.adapter;
        if (examAdapter == null) {
            AbstractC2326h.m5102h("adapter");
            throw null;
        }
        examAdapter.notifyDataSetChanged();
        if (subjectSelectionActivity.examList.isEmpty()) {
            Toast.makeText(subjectSelectionActivity, "Tidak ada ujian yang sedang aktif/tayang saat ini", 1).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fetchExamsFromSupabase$lambda$6$lambda$5(SubjectSelectionActivity subjectSelectionActivity) {
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        Toast.makeText(subjectSelectionActivity, "Gagal memuat soal dari server", 0).show();
    }

    private final void openExam(long j7, String str, String str2, String str3) {
        ExamState.INSTANCE.resetAll();
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences);
        sharedPreferences.edit().putBoolean("is_exam_finished", false).commit();
        String str4 = this.studentNisn;
        String str5 = this.studentClass;
        String str6 = this.studentName;
        String strValueOf = String.valueOf(j7);
        AbstractC2326h.m5099e("url", str2);
        AbstractC2326h.m5099e("nisn", str4);
        AbstractC2326h.m5099e("className", str5);
        AbstractC2326h.m5099e("name", str6);
        AbstractC2326h.m5099e("subId", strValueOf);
        AbstractC2326h.m5099e("subName", str);
        SharedPreferences sharedPreferences2 = getSharedPreferences("CBT_EXAM_SESSION", 0);
        AbstractC2326h.m5098d("getSharedPreferences(...)", sharedPreferences2);
        SharedPreferences.Editor editorEdit = sharedPreferences2.edit();
        editorEdit.putBoolean("is_exam_finished", false);
        editorEdit.putString("exam_url", str2);
        editorEdit.putString("student_nisn", str4);
        editorEdit.putString("student_class", str5);
        editorEdit.putString("student_name", str6);
        editorEdit.putString("subject_id", strValueOf);
        editorEdit.putString("subject_name", str);
        editorEdit.commit();
        getSharedPreferences("CBT_EXAM_SESSION", 0).edit().putString("exam_end_time", str3).apply();
        Intent intent = new Intent(this, (Class<?>) SecurityCheckActivity.class);
        intent.putExtra("EXAM_URL", str2);
        intent.putExtra("SUBJECT_ID", String.valueOf(j7));
        intent.putExtra("SUBJECT_NAME", str);
        intent.putExtra("STUDENT_NISN", this.studentNisn);
        intent.putExtra("STUDENT_CLASS", this.studentClass);
        intent.putExtra("STUDENT_NAME", this.studentName);
        intent.putExtra("END_TIME", str3);
        startActivity(intent);
    }

    private final Date parseSupabaseTimestamp(String str) throws ParseException {
        Date date;
        if (str == null || str.length() == 0 || str.equalsIgnoreCase("null")) {
            return null;
        }
        for (String str2 : AbstractC1447m.m3544V("yyyy-MM-dd'T'HH:mm:ss.SSSXXX", "yyyy-MM-dd'T'HH:mm:ssXXX", "yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", "yyyy-MM-dd'T'HH:mm:ss'Z'", "yyyy-MM-dd'T'HH:mm:ss")) {
            try {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str2, Locale.US);
                if (!AbstractC0970d.m2716u0(str2, "X", false) && !AbstractC0970d.m2716u0(str2, "'Z'", false)) {
                    simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                }
                date = simpleDateFormat.parse(AbstractC0970d.m2715N0(str).toString());
            } catch (Exception unused) {
            }
            if (date != null) {
                return date;
            }
        }
        return null;
    }

    private final void playBlockedSound() throws IllegalStateException {
        try {
            Object systemService = getSystemService("audio");
            AbstractC2326h.m5097c("null cannot be cast to non-null type android.media.AudioManager", systemService);
            AudioManager audioManager = (AudioManager) systemService;
            audioManager.setStreamVolume(3, audioManager.getStreamMaxVolume(3), 0);
            MediaPlayer mediaPlayer = this.blockedMediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.release();
            }
            MediaPlayer mediaPlayerCreate = MediaPlayer.create(this, R.raw.blocked_sound);
            if (mediaPlayerCreate != null) {
                mediaPlayerCreate.setOnCompletionListener(new C0635c(this, 1));
                mediaPlayerCreate.start();
            } else {
                mediaPlayerCreate = null;
            }
            this.blockedMediaPlayer = mediaPlayerCreate;
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playBlockedSound$lambda$11$lambda$10(SubjectSelectionActivity subjectSelectionActivity, MediaPlayer mediaPlayer) {
        AbstractC2326h.m5099e("this$0", subjectSelectionActivity);
        mediaPlayer.release();
        subjectSelectionActivity.blockedMediaPlayer = null;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_subject_selection);
        ExamState.INSTANCE.resetAll();
        UserSession userSession = new UserSession(this);
        SharedPreferences sharedPreferences = getSharedPreferences("CBT_USER_DATA", 0);
        String str = HttpUrl.FRAGMENT_ENCODE_SET;
        String string = sharedPreferences.getString("STUDENT_NISN", HttpUrl.FRAGMENT_ENCODE_SET);
        if (string != null) {
            str = string;
        }
        String string2 = sharedPreferences.getString("STUDENT_CLASS", "X-1");
        String str2 = string2 != null ? string2 : "X-1";
        String string3 = sharedPreferences.getString("STUDENT_NAME", "Siswa");
        String str3 = string3 != null ? string3 : "Siswa";
        String nisn = userSession.getNisn();
        if (nisn.length() == 0) {
            String stringExtra = getIntent().getStringExtra("STUDENT_NISN");
            if (stringExtra != null) {
                str = stringExtra;
            }
            nisn = str;
        }
        this.studentNisn = nisn;
        String str4 = userSession.getClass();
        if (str4.length() == 0) {
            String stringExtra2 = getIntent().getStringExtra("STUDENT_CLASS");
            if (stringExtra2 != null) {
                str2 = stringExtra2;
            }
            str4 = str2;
        }
        this.studentClass = str4;
        String name = userSession.getName();
        if (name.length() == 0) {
            String stringExtra3 = getIntent().getStringExtra("STUDENT_NAME");
            if (stringExtra3 != null) {
                str3 = stringExtra3;
            }
            name = str3;
        }
        this.studentName = name;
        ((TextView) findViewById(R.id.tvHeaderGrade)).setText("Pilihan Soal Ujian");
        TextView textView = (TextView) findViewById(R.id.tvStudentClassInfo);
        textView.setMaxLines(5);
        textView.setSingleLine(false);
        textView.setLineSpacing(6.0f, 1.15f);
        StringBuilder sb = new StringBuilder();
        sb.append("Nama Lengkap : " + this.studentName);
        sb.append('\n');
        sb.append("Kelas / Rombel : " + this.studentClass);
        sb.append('\n');
        sb.append("NISN / ID Siswa : " + this.studentNisn);
        String string4 = sb.toString();
        AbstractC2326h.m5098d("toString(...)", string4);
        textView.setText(string4);
        View viewFindViewById = findViewById(R.id.rvSubjectList);
        AbstractC2326h.m5098d("findViewById(...)", viewFindViewById);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.rvSubjectList = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        ExamAdapter examAdapter = new ExamAdapter(this, this.examList, new C06305());
        this.adapter = examAdapter;
        RecyclerView recyclerView2 = this.rvSubjectList;
        if (recyclerView2 == null) {
            AbstractC2326h.m5102h("rvSubjectList");
            throw null;
        }
        recyclerView2.setAdapter(examAdapter);
        fetchExamsFromSupabase();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        MediaPlayer mediaPlayer = this.blockedMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.blockedMediaPlayer = null;
    }

    /* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
    public static final class ExamItem {
        public static final int $stable = 0;
        private final String endTime;
        private final String formUrl;

        /* renamed from: id */
        private final long f4139id;
        private final String subjectName;

        public ExamItem(long j7, String str, String str2, String str3) {
            AbstractC2326h.m5099e("subjectName", str);
            AbstractC2326h.m5099e("formUrl", str2);
            AbstractC2326h.m5099e("endTime", str3);
            this.f4139id = j7;
            this.subjectName = str;
            this.formUrl = str2;
            this.endTime = str3;
        }

        public static /* synthetic */ ExamItem copy$default(ExamItem examItem, long j7, String str, String str2, String str3, int i7, Object obj) {
            if ((i7 & 1) != 0) {
                j7 = examItem.f4139id;
            }
            long j8 = j7;
            if ((i7 & 2) != 0) {
                str = examItem.subjectName;
            }
            String str4 = str;
            if ((i7 & 4) != 0) {
                str2 = examItem.formUrl;
            }
            String str5 = str2;
            if ((i7 & 8) != 0) {
                str3 = examItem.endTime;
            }
            return examItem.copy(j8, str4, str5, str3);
        }

        public final long component1() {
            return this.f4139id;
        }

        public final String component2() {
            return this.subjectName;
        }

        public final String component3() {
            return this.formUrl;
        }

        public final String component4() {
            return this.endTime;
        }

        public final ExamItem copy(long j7, String str, String str2, String str3) {
            AbstractC2326h.m5099e("subjectName", str);
            AbstractC2326h.m5099e("formUrl", str2);
            AbstractC2326h.m5099e("endTime", str3);
            return new ExamItem(j7, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ExamItem)) {
                return false;
            }
            ExamItem examItem = (ExamItem) obj;
            return this.f4139id == examItem.f4139id && AbstractC2326h.m5095a(this.subjectName, examItem.subjectName) && AbstractC2326h.m5095a(this.formUrl, examItem.formUrl) && AbstractC2326h.m5095a(this.endTime, examItem.endTime);
        }

        public final String getEndTime() {
            return this.endTime;
        }

        public final String getFormUrl() {
            return this.formUrl;
        }

        public final long getId() {
            return this.f4139id;
        }

        public final String getSubjectName() {
            return this.subjectName;
        }

        public int hashCode() {
            return this.endTime.hashCode() + ((this.formUrl.hashCode() + ((this.subjectName.hashCode() + (Long.hashCode(this.f4139id) * 31)) * 31)) * 31);
        }

        public String toString() {
            return "ExamItem(id=" + this.f4139id + ", subjectName=" + this.subjectName + ", formUrl=" + this.formUrl + ", endTime=" + this.endTime + ")";
        }

        public /* synthetic */ ExamItem(long j7, String str, String str2, String str3, int i7, AbstractC2323e abstractC2323e) {
            this(j7, str, str2, (i7 & 8) != 0 ? HttpUrl.FRAGMENT_ENCODE_SET : str3);
        }
    }
}
