package p013b3;

import android.graphics.Rect;
import java.util.Comparator;
import p015b5.C0525f;
import p158u2.C1994n;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b3.c */
/* loaded from: classes.dex */
public final class C0504c implements Comparator {

    /* renamed from: a */
    public final Rect f2833a = new Rect();

    /* renamed from: b */
    public final Rect f2834b = new Rect();

    /* renamed from: c */
    public final boolean f2835c;

    /* renamed from: d */
    public final C0525f f2836d;

    public C0504c(boolean z6, C0525f c0525f) {
        this.f2835c = z6;
        this.f2836d = c0525f;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        this.f2836d.getClass();
        Rect rect = this.f2833a;
        ((C1994n) obj).m4537f(rect);
        Rect rect2 = this.f2834b;
        ((C1994n) obj2).m4537f(rect2);
        int i7 = rect.top;
        int i8 = rect2.top;
        if (i7 < i8) {
            return -1;
        }
        if (i7 > i8) {
            return 1;
        }
        int i9 = rect.left;
        int i10 = rect2.left;
        boolean z6 = this.f2835c;
        if (i9 < i10) {
            return z6 ? 1 : -1;
        }
        if (i9 > i10) {
            return z6 ? -1 : 1;
        }
        int i11 = rect.bottom;
        int i12 = rect2.bottom;
        if (i11 < i12) {
            return -1;
        }
        if (i11 > i12) {
            return 1;
        }
        int i13 = rect.right;
        int i14 = rect2.right;
        if (i13 < i14) {
            return z6 ? 1 : -1;
        }
        if (i13 > i14) {
            return z6 ? -1 : 1;
        }
        return 0;
    }
}
