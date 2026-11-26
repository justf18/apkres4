package p015b5;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.a */
/* loaded from: classes.dex */
public final class C0515a implements InterfaceC0521d {

    /* renamed from: a */
    public final float f2885a;

    public C0515a(float f7) {
        this.f2885a = f7;
    }

    @Override // p015b5.InterfaceC0521d
    /* renamed from: a */
    public final float mo1734a(RectF rectF) {
        return this.f2885a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0515a) && this.f2885a == ((C0515a) obj).f2885a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2885a)});
    }
}
