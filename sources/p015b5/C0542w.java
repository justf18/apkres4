package p015b5;

import android.graphics.Matrix;
import android.graphics.Path;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.w */
/* loaded from: classes.dex */
public final class C0542w extends AbstractC0543x {

    /* renamed from: b */
    public float f2998b;

    /* renamed from: c */
    public float f2999c;

    @Override // p015b5.AbstractC0543x
    /* renamed from: a */
    public final void mo1782a(Matrix matrix, Path path) {
        Matrix matrix2 = this.f3000a;
        matrix.invert(matrix2);
        path.transform(matrix2);
        path.lineTo(this.f2998b, this.f2999c);
        path.transform(matrix);
    }
}
