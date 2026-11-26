package p130q3;

import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.s */
/* loaded from: classes.dex */
public final class C1723s extends C1722r {
    @Override // p121p1.AbstractC1593j
    /* renamed from: L */
    public final float mo3803L(View view) {
        return view.getTransitionAlpha();
    }

    @Override // p121p1.AbstractC1593j
    /* renamed from: m0 */
    public final void mo3813m0(View view, float f7) {
        view.setTransitionAlpha(f7);
    }

    @Override // p130q3.C1722r, p121p1.AbstractC1593j
    /* renamed from: n0 */
    public final void mo3814n0(int i7, View view) {
        view.setTransitionVisibility(i7);
    }

    @Override // p130q3.C1722r
    /* renamed from: s0 */
    public final void mo4018s0(View view, int i7, int i8, int i9, int i10) {
        view.setLeftTopRightBottom(i7, i8, i9, i10);
    }

    @Override // p130q3.C1722r
    /* renamed from: t0 */
    public final void mo4019t0(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // p130q3.C1722r
    /* renamed from: u0 */
    public final void mo4020u0(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
