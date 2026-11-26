package p015b5;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.b */
/* loaded from: classes.dex */
public final class C0517b implements InterfaceC0521d {

    /* renamed from: a */
    public final InterfaceC0521d f2886a;

    /* renamed from: b */
    public final float f2887b;

    public C0517b(float f7, InterfaceC0521d interfaceC0521d) {
        while (interfaceC0521d instanceof C0517b) {
            interfaceC0521d = ((C0517b) interfaceC0521d).f2886a;
            f7 += ((C0517b) interfaceC0521d).f2887b;
        }
        this.f2886a = interfaceC0521d;
        this.f2887b = f7;
    }

    @Override // p015b5.InterfaceC0521d
    /* renamed from: a */
    public final float mo1734a(RectF rectF) {
        return Math.max(0.0f, this.f2886a.mo1734a(rectF) + this.f2887b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0517b)) {
            return false;
        }
        C0517b c0517b = (C0517b) obj;
        return this.f2886a.equals(c0517b.f2886a) && this.f2887b == c0517b.f2887b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f2886a, Float.valueOf(this.f2887b)});
    }
}
