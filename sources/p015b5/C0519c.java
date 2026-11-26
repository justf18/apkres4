package p015b5;

import android.graphics.RectF;
import java.util.Arrays;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.c */
/* loaded from: classes.dex */
public final class C0519c implements InterfaceC0521d {

    /* renamed from: a */
    public final float f2893a;

    public C0519c(float f7) {
        this.f2893a = f7;
    }

    @Override // p015b5.InterfaceC0521d
    /* renamed from: a */
    public final float mo1734a(RectF rectF) {
        return Math.min(this.f2893a, Math.min(rectF.width() / 2.0f, rectF.height() / 2.0f));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0519c) && this.f2893a == ((C0519c) obj).f2893a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f2893a)});
    }
}
