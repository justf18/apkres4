package androidx.compose.p008ui.platform;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import p086k6.C1202a;
import p086k6.C1203b;
import p093l5.C1386i;
import p094l6.InterfaceC1398f;
import p124p5.InterfaceC1634d;
import p139r5.AbstractC1801g;
import p186y5.InterfaceC2212e;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.z2 */
/* loaded from: classes.dex */
public final class C0214z2 extends AbstractC1801g implements InterfaceC2212e {

    /* renamed from: g */
    public C1202a f984g;

    /* renamed from: h */
    public int f985h;

    /* renamed from: i */
    public /* synthetic */ Object f986i;

    /* renamed from: j */
    public final /* synthetic */ ContentResolver f987j;

    /* renamed from: k */
    public final /* synthetic */ Uri f988k;

    /* renamed from: l */
    public final /* synthetic */ C0108a3 f989l;

    /* renamed from: m */
    public final /* synthetic */ C1203b f990m;

    /* renamed from: n */
    public final /* synthetic */ Context f991n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0214z2(ContentResolver contentResolver, Uri uri, C0108a3 c0108a3, C1203b c1203b, Context context, InterfaceC1634d interfaceC1634d) {
        super(2, interfaceC1634d);
        this.f987j = contentResolver;
        this.f988k = uri;
        this.f989l = c0108a3;
        this.f990m = c1203b;
        this.f991n = context;
    }

    @Override // p139r5.AbstractC1795a
    /* renamed from: e */
    public final InterfaceC1634d mo380e(Object obj, InterfaceC1634d interfaceC1634d) {
        C0214z2 c0214z2 = new C0214z2(this.f987j, this.f988k, this.f989l, this.f990m, this.f991n, interfaceC1634d);
        c0214z2.f986i = obj;
        return c0214z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
    
        if (r6.mo662b(r7, r10) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005d A[Catch: all -> 0x001c, TRY_LEAVE, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0016, B:18:0x0044, B:22:0x0055, B:24:0x005d, B:14:0x002c, B:17:0x003d), top: B:31:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x007d -> B:8:0x0019). Please report as a decompilation issue!!! */
    @Override // p139r5.AbstractC1795a
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object mo381h(java.lang.Object r11) {
        /*
            r10 = this;
            q5.a r0 = p132q5.EnumC1729a.f7419c
            int r1 = r10.f985h
            r2 = 2
            r3 = 1
            androidx.compose.ui.platform.a3 r4 = r10.f989l
            android.content.ContentResolver r5 = r10.f987j
            if (r1 == 0) goto L30
            if (r1 == r3) goto L26
            if (r1 != r2) goto L1e
            k6.a r1 = r10.f984g
            java.lang.Object r6 = r10.f986i
            l6.f r6 = (p094l6.InterfaceC1398f) r6
            p048g.AbstractC0836a.m2485d0(r11)     // Catch: java.lang.Throwable -> L1c
        L19:
            r11 = r6
            r6 = r1
            goto L44
        L1c:
            r11 = move-exception
            goto L86
        L1e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L26:
            k6.a r1 = r10.f984g
            java.lang.Object r6 = r10.f986i
            l6.f r6 = (p094l6.InterfaceC1398f) r6
            p048g.AbstractC0836a.m2485d0(r11)     // Catch: java.lang.Throwable -> L1c
            goto L55
        L30:
            p048g.AbstractC0836a.m2485d0(r11)
            java.lang.Object r11 = r10.f986i
            l6.f r11 = (p094l6.InterfaceC1398f) r11
            android.net.Uri r1 = r10.f988k
            r6 = 0
            r5.registerContentObserver(r1, r6, r4)
            k6.b r1 = r10.f990m     // Catch: java.lang.Throwable -> L1c
            k6.a r6 = new k6.a     // Catch: java.lang.Throwable -> L1c
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L1c
        L44:
            r10.f986i = r11     // Catch: java.lang.Throwable -> L1c
            r10.f984g = r6     // Catch: java.lang.Throwable -> L1c
            r10.f985h = r3     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r1 = r6.m3090a(r10)     // Catch: java.lang.Throwable -> L1c
            if (r1 != r0) goto L51
            goto L7f
        L51:
            r9 = r6
            r6 = r11
            r11 = r1
            r1 = r9
        L55:
            java.lang.Boolean r11 = (java.lang.Boolean) r11     // Catch: java.lang.Throwable -> L1c
            boolean r11 = r11.booleanValue()     // Catch: java.lang.Throwable -> L1c
            if (r11 == 0) goto L80
            r1.m3091c()     // Catch: java.lang.Throwable -> L1c
            android.content.Context r11 = r10.f991n     // Catch: java.lang.Throwable -> L1c
            android.content.ContentResolver r11 = r11.getContentResolver()     // Catch: java.lang.Throwable -> L1c
            java.lang.String r7 = "animator_duration_scale"
            r8 = 1065353216(0x3f800000, float:1.0)
            float r11 = android.provider.Settings.Global.getFloat(r11, r7, r8)     // Catch: java.lang.Throwable -> L1c
            java.lang.Float r7 = new java.lang.Float     // Catch: java.lang.Throwable -> L1c
            r7.<init>(r11)     // Catch: java.lang.Throwable -> L1c
            r10.f986i = r6     // Catch: java.lang.Throwable -> L1c
            r10.f984g = r1     // Catch: java.lang.Throwable -> L1c
            r10.f985h = r2     // Catch: java.lang.Throwable -> L1c
            java.lang.Object r11 = r6.mo662b(r7, r10)     // Catch: java.lang.Throwable -> L1c
            if (r11 != r0) goto L19
        L7f:
            return r0
        L80:
            r5.unregisterContentObserver(r4)
            l5.i r11 = p093l5.C1386i.f6605a
            return r11
        L86:
            r5.unregisterContentObserver(r4)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p008ui.platform.C0214z2.mo381h(java.lang.Object):java.lang.Object");
    }

    @Override // p186y5.InterfaceC2212e
    public final Object invoke(Object obj, Object obj2) {
        return ((C0214z2) mo380e((InterfaceC1398f) obj, (InterfaceC1634d) obj2)).mo381h(C1386i.f6605a);
    }
}
