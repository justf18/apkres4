package p021c5;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.sidesheet.SideSheetBehavior;
import p000a.AbstractC0000a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: c5.a */
/* loaded from: classes.dex */
public final class C0557a extends AbstractC0000a {

    /* renamed from: k */
    public final /* synthetic */ int f3029k;

    /* renamed from: l */
    public final SideSheetBehavior f3030l;

    public /* synthetic */ C0557a(SideSheetBehavior sideSheetBehavior, int i7) {
        this.f3029k = i7;
        this.f3030l = sideSheetBehavior;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: B */
    public final int mo43B() {
        switch (this.f3029k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f3030l;
                return Math.max(0, sideSheetBehavior.f3748p + sideSheetBehavior.f3749q);
            default:
                SideSheetBehavior sideSheetBehavior2 = this.f3030l;
                return Math.max(0, (sideSheetBehavior2.f3747o - sideSheetBehavior2.f3746n) - sideSheetBehavior2.f3749q);
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: C */
    public final int mo44C() {
        switch (this.f3029k) {
            case 0:
                SideSheetBehavior sideSheetBehavior = this.f3030l;
                return (-sideSheetBehavior.f3746n) - sideSheetBehavior.f3749q;
            default:
                return this.f3030l.f3747o;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: F */
    public final int mo45F() {
        switch (this.f3029k) {
            case 0:
                return this.f3030l.f3749q;
            default:
                return this.f3030l.f3747o;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: G */
    public final int mo46G() {
        switch (this.f3029k) {
            case 0:
                return -this.f3030l.f3746n;
            default:
                return mo43B();
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: K */
    public final int mo47K(View view) {
        switch (this.f3029k) {
            case 0:
                return view.getRight() + this.f3030l.f3749q;
            default:
                return view.getLeft() - this.f3030l.f3749q;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: M */
    public final int mo48M(CoordinatorLayout coordinatorLayout) {
        switch (this.f3029k) {
            case 0:
                return coordinatorLayout.getLeft();
            default:
                return coordinatorLayout.getRight();
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: N */
    public final int mo49N() {
        switch (this.f3029k) {
            case 0:
                return 1;
            default:
                return 0;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: S */
    public final boolean mo52S(float f7) {
        switch (this.f3029k) {
            case 0:
                if (f7 > 0.0f) {
                }
                break;
            default:
                if (f7 < 0.0f) {
                }
                break;
        }
        return false;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: T */
    public final boolean mo53T(View view) {
        switch (this.f3029k) {
            case 0:
                if (view.getRight() < (mo43B() - mo44C()) / 2) {
                }
                break;
            default:
                if (view.getLeft() > (mo43B() + this.f3030l.f3747o) / 2) {
                }
                break;
        }
        return false;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: U */
    public final boolean mo54U(float f7, float f8) {
        switch (this.f3029k) {
            case 0:
                if (Math.abs(f7) <= Math.abs(f8) || Math.abs(f7) <= 500) {
                }
                break;
            default:
                if (Math.abs(f7) <= Math.abs(f8) || Math.abs(f7) <= 500) {
                }
                break;
        }
        return false;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: k */
    public final int mo65k(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f3029k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: l */
    public final float mo66l(int i7) {
        switch (this.f3029k) {
            case 0:
                float fMo44C = mo44C();
                return (i7 - fMo44C) / (mo43B() - fMo44C);
            default:
                float f7 = this.f3030l.f3747o;
                return (f7 - i7) / (f7 - mo43B());
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: r0 */
    public final boolean mo69r0(View view, float f7) {
        switch (this.f3029k) {
            case 0:
                float left = view.getLeft();
                SideSheetBehavior sideSheetBehavior = this.f3030l;
                float fAbs = Math.abs((f7 * sideSheetBehavior.f3745m) + left);
                sideSheetBehavior.getClass();
                if (fAbs > 0.5f) {
                }
                break;
            default:
                float right = view.getRight();
                SideSheetBehavior sideSheetBehavior2 = this.f3030l;
                float fAbs2 = Math.abs((f7 * sideSheetBehavior2.f3745m) + right);
                sideSheetBehavior2.getClass();
                if (fAbs2 > 0.5f) {
                }
                break;
        }
        return false;
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: w0 */
    public final void mo71w0(ViewGroup.MarginLayoutParams marginLayoutParams, int i7) {
        switch (this.f3029k) {
            case 0:
                marginLayoutParams.leftMargin = i7;
                break;
            default:
                marginLayoutParams.rightMargin = i7;
                break;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: x0 */
    public final void mo72x0(ViewGroup.MarginLayoutParams marginLayoutParams, int i7, int i8) {
        switch (this.f3029k) {
            case 0:
                if (i7 <= this.f3030l.f3747o) {
                    marginLayoutParams.leftMargin = i8;
                    break;
                }
                break;
            default:
                int i9 = this.f3030l.f3747o;
                if (i7 <= i9) {
                    marginLayoutParams.rightMargin = i9 - i7;
                    break;
                }
                break;
        }
    }

    @Override // p000a.AbstractC0000a
    /* renamed from: y */
    public final int mo73y(ViewGroup.MarginLayoutParams marginLayoutParams) {
        switch (this.f3029k) {
            case 0:
                return marginLayoutParams.leftMargin;
            default:
                return marginLayoutParams.rightMargin;
        }
    }
}
