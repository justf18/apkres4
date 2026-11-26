package androidx.compose.p008ui.platform;

import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;
import p120p0.AbstractC1579l;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.compose.ui.platform.e1 */
/* loaded from: classes.dex */
public final class C0126e1 implements InterfaceC0116c1 {

    /* renamed from: a */
    public final Matrix f758a = new Matrix();

    /* renamed from: b */
    public final int[] f759b = new int[2];

    @Override // androidx.compose.p008ui.platform.InterfaceC0116c1
    /* renamed from: a */
    public void mo379a(View view, float[] fArr) {
        Matrix matrix = this.f758a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f759b;
        view.getLocationOnScreen(iArr);
        int i7 = iArr[0];
        int i8 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i7, iArr[1] - i8);
        AbstractC1579l.m3745i(fArr, matrix);
    }
}
