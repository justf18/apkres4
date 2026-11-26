package p130q3;

import android.graphics.Matrix;
import android.os.Build;
import android.view.View;
import p121p1.AbstractC1593j;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: q3.r */
/* loaded from: classes.dex */
public class C1722r extends AbstractC1593j {

    /* renamed from: k */
    public static boolean f7396k = true;

    /* renamed from: l */
    public static boolean f7397l = true;

    /* renamed from: m */
    public static boolean f7398m = true;

    /* renamed from: n */
    public static boolean f7399n = true;

    @Override // p121p1.AbstractC1593j
    /* renamed from: n0 */
    public void mo3814n0(int i7, View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.mo3814n0(i7, view);
        } else if (f7399n) {
            try {
                view.setTransitionVisibility(i7);
            } catch (NoSuchMethodError unused) {
                f7399n = false;
            }
        }
    }

    /* renamed from: s0 */
    public void mo4018s0(View view, int i7, int i8, int i9, int i10) {
        if (f7398m) {
            try {
                view.setLeftTopRightBottom(i7, i8, i9, i10);
            } catch (NoSuchMethodError unused) {
                f7398m = false;
            }
        }
    }

    /* renamed from: t0 */
    public void mo4019t0(View view, Matrix matrix) {
        if (f7396k) {
            try {
                view.transformMatrixToGlobal(matrix);
            } catch (NoSuchMethodError unused) {
                f7396k = false;
            }
        }
    }

    /* renamed from: u0 */
    public void mo4020u0(View view, Matrix matrix) {
        if (f7397l) {
            try {
                view.transformMatrixToLocal(matrix);
            } catch (NoSuchMethodError unused) {
                f7397l = false;
            }
        }
    }
}
