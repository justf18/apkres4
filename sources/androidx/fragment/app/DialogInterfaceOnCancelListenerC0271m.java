package androidx.fragment.app;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.AbstractC0068h;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.AbstractC0338y;
import androidx.lifecycle.C0339z;
import com.sekolah.cbt.R;
import java.io.PrintWriter;
import p000a.AbstractC0000a;
import p101m5.AbstractC1445k;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.fragment.app.m */
/* loaded from: classes.dex */
public class DialogInterfaceOnCancelListenerC0271m extends AbstractComponentCallbacksC0279q implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* renamed from: T */
    public final DialogInterfaceOnCancelListenerC0265j f1603T;

    /* renamed from: U */
    public final DialogInterfaceOnDismissListenerC0267k f1604U;

    /* renamed from: V */
    public int f1605V;

    /* renamed from: W */
    public int f1606W;

    /* renamed from: X */
    public boolean f1607X;

    /* renamed from: Y */
    public boolean f1608Y;

    /* renamed from: Z */
    public int f1609Z;

    /* renamed from: a0 */
    public boolean f1610a0;

    /* renamed from: b0 */
    public final C0253d f1611b0;

    /* renamed from: c0 */
    public Dialog f1612c0;

    /* renamed from: d0 */
    public boolean f1613d0;

    /* renamed from: e0 */
    public boolean f1614e0;

    /* renamed from: f0 */
    public boolean f1615f0;

    public DialogInterfaceOnCancelListenerC0271m() {
        new RunnableC0255e(1, this);
        this.f1603T = new DialogInterfaceOnCancelListenerC0265j(this);
        this.f1604U = new DialogInterfaceOnDismissListenerC0267k(this);
        this.f1605V = 0;
        this.f1606W = 0;
        this.f1607X = true;
        this.f1608Y = true;
        this.f1609Z = -1;
        this.f1611b0 = new C0253d(1, this);
        this.f1615f0 = false;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: a */
    public final AbstractC0000a mo961a() {
        return new C0269l(this, new C0273n(this));
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: g */
    public final void mo962g(Context context) {
        super.mo962g(context);
        this.f1661P.m1055d(this.f1611b0);
        this.f1614e0 = false;
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: h */
    public void mo963h(Bundle bundle) {
        super.mo963h(bundle);
        new Handler();
        this.f1608Y = this.f1686y == 0;
        if (bundle != null) {
            this.f1605V = bundle.getInt("android:style", 0);
            this.f1606W = bundle.getInt("android:theme", 0);
            this.f1607X = bundle.getBoolean("android:cancelable", true);
            this.f1608Y = bundle.getBoolean("android:showsDialog", this.f1608Y);
            this.f1609Z = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: j */
    public final void mo964j() {
        this.f1650E = true;
        Dialog dialog = this.f1612c0;
        if (dialog != null) {
            this.f1613d0 = true;
            dialog.setOnDismissListener(null);
            this.f1612c0.dismiss();
            if (!this.f1614e0) {
                onDismiss(this.f1612c0);
            }
            this.f1612c0 = null;
            this.f1615f0 = false;
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: k */
    public final void mo965k() {
        this.f1650E = true;
        if (!this.f1614e0) {
            this.f1614e0 = true;
        }
        C0339z c0339z = this.f1661P;
        c0339z.getClass();
        C0339z.m1052a("removeObserver");
        AbstractC0338y abstractC0338y = (AbstractC0338y) c0339z.f1808b.mo3580b(this.f1611b0);
        if (abstractC0338y == null) {
            return;
        }
        abstractC0338y.mo1015f();
        abstractC0338y.m1051a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0042 A[Catch: all -> 0x004a, TryCatch #0 {all -> 0x004a, blocks: (B:12:0x0018, B:14:0x0024, B:24:0x003c, B:26:0x0042, B:29:0x004c, B:20:0x002e, B:22:0x0034, B:23:0x0039, B:30:0x0064), top: B:45:0x0018 }] */
    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.LayoutInflater mo966l(android.os.Bundle r7) {
        /*
            r6 = this;
            android.view.LayoutInflater r7 = super.mo966l(r7)
            boolean r0 = r6.f1608Y
            r1 = 2
            if (r0 == 0) goto L83
            boolean r2 = r6.f1610a0
            if (r2 == 0) goto Lf
            goto L83
        Lf:
            if (r0 != 0) goto L12
            goto L6d
        L12:
            boolean r0 = r6.f1615f0
            if (r0 != 0) goto L6d
            r0 = 0
            r2 = 1
            r6.f1610a0 = r2     // Catch: java.lang.Throwable -> L4a
            android.app.Dialog r3 = r6.mo972y()     // Catch: java.lang.Throwable -> L4a
            r6.f1612c0 = r3     // Catch: java.lang.Throwable -> L4a
            boolean r4 = r6.f1608Y     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L64
            int r4 = r6.f1605V     // Catch: java.lang.Throwable -> L4a
            if (r4 == r2) goto L39
            if (r4 == r1) goto L39
            r5 = 3
            if (r4 == r5) goto L2e
            goto L3c
        L2e:
            android.view.Window r4 = r3.getWindow()     // Catch: java.lang.Throwable -> L4a
            if (r4 == 0) goto L39
            r5 = 24
            r4.addFlags(r5)     // Catch: java.lang.Throwable -> L4a
        L39:
            r3.requestWindowFeature(r2)     // Catch: java.lang.Throwable -> L4a
        L3c:
            android.content.Context r3 = r6.m994d()     // Catch: java.lang.Throwable -> L4a
            if (r3 == 0) goto L4c
            android.app.Dialog r4 = r6.f1612c0     // Catch: java.lang.Throwable -> L4a
            android.app.Activity r3 = (android.app.Activity) r3     // Catch: java.lang.Throwable -> L4a
            r4.setOwnerActivity(r3)     // Catch: java.lang.Throwable -> L4a
            goto L4c
        L4a:
            r7 = move-exception
            goto L6a
        L4c:
            android.app.Dialog r3 = r6.f1612c0     // Catch: java.lang.Throwable -> L4a
            boolean r4 = r6.f1607X     // Catch: java.lang.Throwable -> L4a
            r3.setCancelable(r4)     // Catch: java.lang.Throwable -> L4a
            android.app.Dialog r3 = r6.f1612c0     // Catch: java.lang.Throwable -> L4a
            androidx.fragment.app.j r4 = r6.f1603T     // Catch: java.lang.Throwable -> L4a
            r3.setOnCancelListener(r4)     // Catch: java.lang.Throwable -> L4a
            android.app.Dialog r3 = r6.f1612c0     // Catch: java.lang.Throwable -> L4a
            androidx.fragment.app.k r4 = r6.f1604U     // Catch: java.lang.Throwable -> L4a
            r3.setOnDismissListener(r4)     // Catch: java.lang.Throwable -> L4a
            r6.f1615f0 = r2     // Catch: java.lang.Throwable -> L4a
            goto L67
        L64:
            r2 = 0
            r6.f1612c0 = r2     // Catch: java.lang.Throwable -> L4a
        L67:
            r6.f1610a0 = r0
            goto L6d
        L6a:
            r6.f1610a0 = r0
            throw r7
        L6d:
            boolean r0 = androidx.fragment.app.AbstractC0258f0.m910z(r1)
            if (r0 == 0) goto L76
            r6.toString()
        L76:
            android.app.Dialog r0 = r6.f1612c0
            if (r0 == 0) goto L8c
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r7 = r7.cloneInContext(r0)
            return r7
        L83:
            boolean r0 = androidx.fragment.app.AbstractC0258f0.m910z(r1)
            if (r0 == 0) goto L8c
            r6.toString()
        L8c:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.DialogInterfaceOnCancelListenerC0271m.mo966l(android.os.Bundle):android.view.LayoutInflater");
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: m */
    public void mo967m(Bundle bundle) {
        Dialog dialog = this.f1612c0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i7 = this.f1605V;
        if (i7 != 0) {
            bundle.putInt("android:style", i7);
        }
        int i8 = this.f1606W;
        if (i8 != 0) {
            bundle.putInt("android:theme", i8);
        }
        boolean z6 = this.f1607X;
        if (!z6) {
            bundle.putBoolean("android:cancelable", z6);
        }
        boolean z7 = this.f1608Y;
        if (!z7) {
            bundle.putBoolean("android:showsDialog", z7);
        }
        int i9 = this.f1609Z;
        if (i9 != -1) {
            bundle.putInt("android:backStackId", i9);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: n */
    public void mo968n() {
        this.f1650E = true;
        Dialog dialog = this.f1612c0;
        if (dialog != null) {
            this.f1613d0 = false;
            dialog.show();
            View decorView = this.f1612c0.getWindow().getDecorView();
            AbstractC0311i0.m1031e(decorView, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            AbstractC1445k.m3494M(decorView, this);
        }
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: o */
    public void mo969o() {
        this.f1650E = true;
        Dialog dialog = this.f1612c0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        if (this.f1613d0) {
            return;
        }
        if (AbstractC0258f0.m910z(3)) {
            toString();
        }
        if (this.f1614e0) {
            return;
        }
        this.f1614e0 = true;
        Dialog dialog = this.f1612c0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f1612c0.dismiss();
        }
        this.f1613d0 = true;
        if (this.f1609Z >= 0) {
            AbstractC0258f0 abstractC0258f0M996f = m996f();
            int i7 = this.f1609Z;
            if (i7 < 0) {
                throw new IllegalArgumentException(AbstractC0068h.m148h(i7, "Bad id: "));
            }
            abstractC0258f0M996f.m943r(new C0256e0(abstractC0258f0M996f, i7), false);
            this.f1609Z = -1;
            return;
        }
        C0247a c0247a = new C0247a(m996f());
        AbstractC0258f0 abstractC0258f0 = this.f1681t;
        if (abstractC0258f0 != null && abstractC0258f0 != c0247a.f1494p) {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
        c0247a.m900b(new C0276o0(3, this));
        if (c0247a.f1495q) {
            throw new IllegalStateException("commit already called");
        }
        if (AbstractC0258f0.m910z(2)) {
            c0247a.toString();
            PrintWriter printWriter = new PrintWriter(new C0280q0());
            c0247a.m902d("  ", printWriter, true);
            printWriter.close();
        }
        c0247a.f1495q = true;
        boolean z6 = c0247a.f1485g;
        AbstractC0258f0 abstractC0258f02 = c0247a.f1494p;
        if (z6) {
            c0247a.f1496r = abstractC0258f02.f1544i.getAndIncrement();
        } else {
            c0247a.f1496r = -1;
        }
        abstractC0258f02.m943r(c0247a, true);
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: p */
    public final void mo970p(Bundle bundle) {
        Bundle bundle2;
        this.f1650E = true;
        if (this.f1612c0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1612c0.onRestoreInstanceState(bundle2);
    }

    @Override // androidx.fragment.app.AbstractComponentCallbacksC0279q
    /* renamed from: q */
    public final void mo971q(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo971q(layoutInflater, viewGroup, bundle);
        if (this.f1652G != null || this.f1612c0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f1612c0.onRestoreInstanceState(bundle2);
    }

    /* renamed from: y */
    public Dialog mo972y() {
        if (AbstractC0258f0.m910z(3)) {
            toString();
        }
        return new Dialog(m1001u(), this.f1606W);
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
    }
}
