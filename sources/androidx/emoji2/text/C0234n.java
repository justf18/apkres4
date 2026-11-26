package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.emoji2.text.n */
/* loaded from: classes.dex */
public final class C0234n extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ AbstractC0000a f1435k;

    /* renamed from: l */
    public final /* synthetic */ ThreadPoolExecutor f1436l;

    public C0234n(AbstractC0000a abstractC0000a, ThreadPoolExecutor threadPoolExecutor) {
        this.f1435k = abstractC0000a;
        this.f1436l = threadPoolExecutor;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: Z */
    public final void mo57Z(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1436l;
        try {
            this.f1435k.mo57Z(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: c0 */
    public final void mo60c0(C0245y c0245y) {
        ThreadPoolExecutor threadPoolExecutor = this.f1436l;
        try {
            this.f1435k.mo60c0(c0245y);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
