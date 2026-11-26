package p011b1;

import android.content.res.TypedArray;
import android.util.SparseArray;
import androidx.emoji2.text.C0241u;
import p062h5.C0954n;
import p186y5.InterfaceC2210c;
import p193z5.AbstractC2327i;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b1.b0 */
/* loaded from: classes.dex */
public final class C0420b0 {

    /* renamed from: a */
    public final int f2350a;

    /* renamed from: b */
    public final int f2351b;

    /* renamed from: c */
    public final Object f2352c;

    /* renamed from: d */
    public final Object f2353d;

    /* JADX WARN: Multi-variable type inference failed */
    public C0420b0(int i7, int i8, AbstractC0422c0 abstractC0422c0, InterfaceC2210c interfaceC2210c) {
        this.f2350a = i7;
        this.f2351b = i8;
        this.f2352c = (AbstractC2327i) interfaceC2210c;
        this.f2353d = abstractC0422c0;
    }

    public C0420b0(C0954n c0954n, C0241u c0241u) {
        this.f2352c = new SparseArray();
        this.f2353d = c0954n;
        TypedArray typedArray = (TypedArray) c0241u.f1450e;
        this.f2350a = typedArray.getResourceId(28, 0);
        this.f2351b = typedArray.getResourceId(52, 0);
    }
}
