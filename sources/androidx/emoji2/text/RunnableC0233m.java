package androidx.emoji2.text;

import com.sekolah.cbt.ExamActivity;
import com.sekolah.cbt.ServerConfig$SupabaseEndpoint;
import java.text.ParseException;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONException;
import p000a.AbstractC0000a;
import p186y5.InterfaceC2208a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.m */
/* loaded from: classes.dex */
public final /* synthetic */ class RunnableC0233m implements Runnable {

    /* renamed from: c */
    public final /* synthetic */ int f1431c;

    /* renamed from: d */
    public final /* synthetic */ Object f1432d;

    /* renamed from: e */
    public final /* synthetic */ Object f1433e;

    /* renamed from: f */
    public final /* synthetic */ Object f1434f;

    public /* synthetic */ RunnableC0233m(Object obj, Object obj2, Object obj3, int i7) {
        this.f1431c = i7;
        this.f1432d = obj;
        this.f1433e = obj2;
        this.f1434f = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException, ParseException {
        switch (this.f1431c) {
            case 0:
                C0235o c0235o = (C0235o) this.f1432d;
                AbstractC0000a abstractC0000a = (AbstractC0000a) this.f1433e;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1434f;
                try {
                    C0243w c0243wM39v = AbstractC0000a.m39v(c0235o.f1437a);
                    if (c0243wM39v == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    C0242v c0242v = (C0242v) ((InterfaceC0231k) c0243wM39v.f1415b);
                    synchronized (c0242v.f1455d) {
                        c0242v.f1457f = threadPoolExecutor;
                    }
                    ((InterfaceC0231k) c0243wM39v.f1415b).mo827a(new C0234n(abstractC0000a, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    abstractC0000a.mo57Z(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            default:
                ExamActivity.fetchGlobalSettingsAndExamTimingFromSupabase$lambda$19((ServerConfig$SupabaseEndpoint) this.f1432d, (ExamActivity) this.f1433e, (InterfaceC2208a) this.f1434f);
                return;
        }
    }
}
