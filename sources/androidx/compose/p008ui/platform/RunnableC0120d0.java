package androidx.compose.p008ui.platform;

import android.graphics.Typeface;
import android.util.LongSparseArray;
import android.view.View;
import com.sekolah.cbt.ExamActivity;
import com.sekolah.cbt.SecurityCheckActivity;
import com.sekolah.cbt.ServerConfig$SupabaseEndpoint;
import com.sekolah.cbt.SubjectSelectionActivity;
import java.util.ArrayList;
import p012b2.C0478e0;
import p040f.ExecutorC0768e0;
import p083k2.AbstractC1181b;
import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.d0 */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0120d0 implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f749c;

    /* renamed from: d */
    public final /* synthetic */ Object f750d;

    /* renamed from: e */
    public final /* synthetic */ Object f751e;

    public /* synthetic */ RunnableC0120d0(int i7, Object obj, Object obj2) {
        this.f749c = i7;
        this.f750d = obj;
        this.f751e = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f749c) {
            case 0:
                C0125e0.m384a((AndroidComposeViewAccessibilityDelegateCompat) this.f750d, (LongSparseArray) this.f751e);
                return;
            case 1:
                C0478e0 c0478e0 = (C0478e0) this.f750d;
                View[] viewArr = (View[]) this.f751e;
                if (c0478e0.f2665p != -1) {
                    for (View view : viewArr) {
                        view.setTag(c0478e0.f2665p, Long.valueOf(System.nanoTime()));
                    }
                }
                if (c0478e0.f2666q != -1) {
                    for (View view2 : viewArr) {
                        view2.setTag(c0478e0.f2666q, null);
                    }
                    return;
                }
                return;
            case 2:
                ExamActivity.fetchGlobalSettingsAndExamTimingFromSupabase$lambda$19$lambda$18((ExamActivity) this.f750d, (InterfaceC2208a) this.f751e);
                return;
            case 3:
                ExamActivity.saveExamCompletionToSupabase$lambda$27((ExamActivity) this.f750d, (ServerConfig$SupabaseEndpoint) this.f751e);
                return;
            case 4:
                SecurityCheckActivity.fetchAndSaveProctorSettingsFromSupabase$lambda$13((ServerConfig$SupabaseEndpoint) this.f750d, (SecurityCheckActivity) this.f751e);
                return;
            case 5:
                SubjectSelectionActivity.fetchExamsFromSupabase$lambda$6((ServerConfig$SupabaseEndpoint) this.f750d, (SubjectSelectionActivity) this.f751e);
                return;
            case 6:
                SubjectSelectionActivity.fetchExamsFromSupabase$lambda$6$lambda$4((SubjectSelectionActivity) this.f750d, (ArrayList) this.f751e);
                return;
            case 7:
                ExecutorC0768e0 executorC0768e0 = (ExecutorC0768e0) this.f750d;
                Runnable runnable = (Runnable) this.f751e;
                executorC0768e0.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    executorC0768e0.m2339a();
                }
            default:
                ((AbstractC1181b) this.f750d).mo3079h((Typeface) this.f751e);
                return;
        }
    }
}
