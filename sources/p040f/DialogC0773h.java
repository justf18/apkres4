package p040f;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.C0061a0;
import androidx.activity.RunnableC0064d;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.core.widget.NestedScrollView;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.InterfaceC0332t;
import com.google.android.material.datepicker.ViewOnClickListenerC0588l;
import com.sekolah.cbt.R;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;
import p072j.AbstractC1085b;
import p072j.InterfaceC1084a;
import p087l.C1307r1;
import p107n3.C1501d;
import p107n3.C1502e;
import p107n3.InterfaceC1503f;
import p121p1.AbstractC1593j;
import p151t2.AbstractC1912o0;
import p151t2.AbstractC1945z0;
import p151t2.InterfaceC1902l;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.h */
/* loaded from: classes.dex */
public final class DialogC0773h extends Dialog implements DialogInterface, InterfaceC0779k, InterfaceC0332t, InterfaceC1503f {

    /* renamed from: c */
    public C0335v f4896c;

    /* renamed from: d */
    public final C1502e f4897d;

    /* renamed from: e */
    public final C0061a0 f4898e;

    /* renamed from: f */
    public LayoutInflaterFactory2C0798z f4899f;

    /* renamed from: g */
    public final C0760a0 f4900g;

    /* renamed from: h */
    public final C0771g f4901h;

    /* JADX WARN: Type inference failed for: r2v4, types: [f.a0] */
    public DialogC0773h(ContextThemeWrapper contextThemeWrapper, int i7) {
        int i8;
        int iM2345f = m2345f(contextThemeWrapper, i7);
        if (iM2345f == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i8 = typedValue.resourceId;
        } else {
            i8 = iM2345f;
        }
        super(contextThemeWrapper, i8);
        this.f4897d = new C1502e(this);
        this.f4898e = new C0061a0(new RunnableC0064d(2, this));
        this.f4900g = new InterfaceC1902l() { // from class: f.a0
            @Override // p151t2.InterfaceC1902l
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f4825c.m2351h(keyEvent);
            }
        };
        AbstractC0787o abstractC0787oM2346b = m2346b();
        if (iM2345f == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iM2345f = typedValue2.resourceId;
        }
        ((LayoutInflaterFactory2C0798z) abstractC0787oM2346b).f5022V = iM2345f;
        abstractC0787oM2346b.mo2379c();
        this.f4901h = new C0771g(getContext(), this, getWindow());
    }

    /* renamed from: a */
    public static void m2344a(DialogC0773h dialogC0773h) {
        super.onBackPressed();
    }

    /* renamed from: f */
    public static int m2345f(Context context, int i7) {
        if (((i7 >>> 24) & 255) >= 1) {
            return i7;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) m2346b();
        layoutInflaterFactory2C0798z.m2417w();
        ((ViewGroup) layoutInflaterFactory2C0798z.f5003C.findViewById(android.R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0798z.f5039o.m2395a(layoutInflaterFactory2C0798z.f5038n.getCallback());
    }

    /* renamed from: b */
    public final AbstractC0787o m2346b() {
        if (this.f4899f == null) {
            ExecutorC0768e0 executorC0768e0 = AbstractC0787o.f4955c;
            this.f4899f = new LayoutInflaterFactory2C0798z(getContext(), getWindow(), this, this);
        }
        return this.f4899f;
    }

    /* renamed from: c */
    public final void m2347c(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            AbstractC2326h.m5098d("onBackInvokedDispatcher", onBackInvokedDispatcher);
            C0061a0 c0061a0 = this.f4898e;
            c0061a0.getClass();
            c0061a0.f126e = onBackInvokedDispatcher;
            c0061a0.m137c(c0061a0.f128g);
        }
        this.f4897d.m3600b(bundle);
        C0335v c0335v = this.f4896c;
        if (c0335v == null) {
            c0335v = new C0335v(this);
            this.f4896c = c0335v;
        }
        c0335v.m1045e(EnumC0318m.ON_CREATE);
    }

    /* renamed from: d */
    public final void m2348d(Bundle bundle) {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) m2346b();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(layoutInflaterFactory2C0798z.f5037m);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(layoutInflaterFactory2C0798z);
        } else {
            layoutInflaterFrom.getFactory2();
        }
        m2347c(bundle);
        m2346b().mo2379c();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        m2346b().mo2380d();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return AbstractC1593j.m3782o(this.f4900g, getWindow().getDecorView(), this, keyEvent);
    }

    /* renamed from: e */
    public final void m2349e() {
        C0335v c0335v = this.f4896c;
        if (c0335v == null) {
            c0335v = new C0335v(this);
            this.f4896c = c0335v;
        }
        c0335v.m1045e(EnumC0318m.ON_DESTROY);
        this.f4896c = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final View findViewById(int i7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) m2346b();
        layoutInflaterFactory2C0798z.m2417w();
        return layoutInflaterFactory2C0798z.f5038n.findViewById(i7);
    }

    /* renamed from: g */
    public final void m2350g(CharSequence charSequence) {
        super.setTitle(charSequence);
        m2346b().mo2385j(charSequence);
    }

    @Override // androidx.lifecycle.InterfaceC0332t
    public final AbstractC0322o getLifecycle() {
        C0335v c0335v = this.f4896c;
        if (c0335v != null) {
            return c0335v;
        }
        C0335v c0335v2 = new C0335v(this);
        this.f4896c = c0335v2;
        return c0335v2;
    }

    @Override // p107n3.InterfaceC1503f
    public final C1501d getSavedStateRegistry() {
        return this.f4897d.f6826b;
    }

    /* renamed from: h */
    public final boolean m2351h(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        m2346b().mo2378a();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f4898e.m136b();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i7;
        ListAdapter listAdapter;
        View viewFindViewById;
        m2348d(bundle);
        C0771g c0771g = this.f4901h;
        c0771g.f4871b.setContentView(c0771g.f4863A);
        Context context = c0771g.f4870a;
        Window window = c0771g.f4872c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = c0771g.f4876g;
        if (view == null) {
            view = null;
        }
        boolean z6 = view != null;
        if (!z6 || !C0771g.m2340a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z6) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (c0771g.f4877h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (c0771g.f4875f != null) {
                ((LinearLayout.LayoutParams) ((C1307r1) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupM2341b = C0771g.m2341b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupM2341b2 = C0771g.m2341b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupM2341b3 = C0771g.m2341b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        c0771g.f4887r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        c0771g.f4887r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupM2341b2.findViewById(android.R.id.message);
        c0771g.f4892w = textView;
        if (textView != null) {
            String str = c0771g.f4874e;
            if (str != null) {
                textView.setText(str);
            } else {
                textView.setVisibility(8);
                c0771g.f4887r.removeView(c0771g.f4892w);
                if (c0771g.f4875f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) c0771g.f4887r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(c0771g.f4887r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(c0771g.f4875f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupM2341b2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupM2341b3.findViewById(android.R.id.button1);
        c0771g.f4878i = button;
        ViewOnClickListenerC0588l viewOnClickListenerC0588l = c0771g.f4869G;
        button.setOnClickListener(viewOnClickListenerC0588l);
        if (TextUtils.isEmpty(c0771g.f4879j)) {
            c0771g.f4878i.setVisibility(8);
            i7 = 0;
        } else {
            c0771g.f4878i.setText(c0771g.f4879j);
            c0771g.f4878i.setVisibility(0);
            i7 = 1;
        }
        Button button2 = (Button) viewGroupM2341b3.findViewById(android.R.id.button2);
        c0771g.f4881l = button2;
        button2.setOnClickListener(viewOnClickListenerC0588l);
        if (TextUtils.isEmpty(c0771g.f4882m)) {
            c0771g.f4881l.setVisibility(8);
        } else {
            c0771g.f4881l.setText(c0771g.f4882m);
            c0771g.f4881l.setVisibility(0);
            i7 |= 2;
        }
        Button button3 = (Button) viewGroupM2341b3.findViewById(android.R.id.button3);
        c0771g.f4884o = button3;
        button3.setOnClickListener(viewOnClickListenerC0588l);
        if (TextUtils.isEmpty(c0771g.f4885p)) {
            c0771g.f4884o.setVisibility(8);
        } else {
            c0771g.f4884o.setText(c0771g.f4885p);
            c0771g.f4884o.setVisibility(0);
            i7 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i7 == 1) {
                Button button4 = c0771g.f4878i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i7 == 2) {
                Button button5 = c0771g.f4881l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i7 == 4) {
                Button button6 = c0771g.f4884o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i7 == 0) {
            viewGroupM2341b3.setVisibility(8);
        }
        if (c0771g.f4893x != null) {
            viewGroupM2341b.addView(c0771g.f4893x, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            c0771g.f4890u = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(c0771g.f4873d) || !c0771g.f4867E) {
                window.findViewById(R.id.title_template).setVisibility(8);
                c0771g.f4890u.setVisibility(8);
                viewGroupM2341b.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                c0771g.f4891v = textView2;
                textView2.setText(c0771g.f4873d);
                int i8 = c0771g.f4888s;
                if (i8 != 0) {
                    c0771g.f4890u.setImageResource(i8);
                } else {
                    Drawable drawable = c0771g.f4889t;
                    if (drawable != null) {
                        c0771g.f4890u.setImageDrawable(drawable);
                    } else {
                        c0771g.f4891v.setPadding(c0771g.f4890u.getPaddingLeft(), c0771g.f4890u.getPaddingTop(), c0771g.f4890u.getPaddingRight(), c0771g.f4890u.getPaddingBottom());
                        c0771g.f4890u.setVisibility(8);
                    }
                }
            }
        }
        boolean z7 = viewGroup.getVisibility() != 8;
        boolean z8 = (viewGroupM2341b == null || viewGroupM2341b.getVisibility() == 8) ? 0 : 1;
        boolean z9 = viewGroupM2341b3.getVisibility() != 8;
        if (!z9 && (viewFindViewById = viewGroupM2341b2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (z8 != 0) {
            NestedScrollView nestedScrollView2 = c0771g.f4887r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (c0771g.f4874e == null && c0771g.f4875f == null) ? null : viewGroupM2341b.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupM2341b2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = c0771g.f4875f;
        if (alertController$RecycleListView != null) {
            alertController$RecycleListView.setHasDecor(z8, z9);
        }
        if (!z7) {
            View view2 = c0771g.f4875f;
            if (view2 == null) {
                view2 = c0771g.f4887r;
            }
            if (view2 != null) {
                int i9 = z9 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
                AbstractC1912o0.m4368d(view2, z8 | i9, 3);
                if (viewFindViewById11 != null) {
                    viewGroupM2341b2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupM2341b2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = c0771g.f4875f;
        if (alertController$RecycleListView2 == null || (listAdapter = c0771g.f4894y) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i10 = c0771g.f4895z;
        if (i10 > -1) {
            alertController$RecycleListView2.setItemChecked(i10, true);
            alertController$RecycleListView2.setSelection(i10);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4901h.f4887r;
        if (nestedScrollView == null || !nestedScrollView.m766e(keyEvent)) {
            return super.onKeyDown(i7, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i7, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f4901h.f4887r;
        if (nestedScrollView == null || !nestedScrollView.m766e(keyEvent)) {
            return super.onKeyUp(i7, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        AbstractC2326h.m5098d("super.onSaveInstanceState()", bundleOnSaveInstanceState);
        this.f4897d.m3601c(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        C0335v c0335v = this.f4896c;
        if (c0335v == null) {
            c0335v = new C0335v(this);
            this.f4896c = c0335v;
        }
        c0335v.m1045e(EnumC0318m.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2349e();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) m2346b();
        layoutInflaterFactory2C0798z.m2401A();
        AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
        if (abstractC0759a != null) {
            abstractC0759a.mo2334m(false);
        }
    }

    @Override // p040f.InterfaceC0779k
    public final AbstractC1085b onWindowStartingSupportActionMode(InterfaceC1084a interfaceC1084a) {
        return null;
    }

    @Override // android.app.Dialog
    public final void setContentView(int i7) {
        m2346b().mo2382g(i7);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i7) {
        super.setTitle(i7);
        m2346b().mo2385j(getContext().getString(i7));
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        m2346b().mo2383h(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m2346b().mo2384i(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        m2350g(charSequence);
        C0771g c0771g = this.f4901h;
        c0771g.f4873d = charSequence;
        TextView textView = c0771g.f4891v;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p040f.InterfaceC0779k
    public final void onSupportActionModeFinished(AbstractC1085b abstractC1085b) {
    }

    @Override // p040f.InterfaceC0779k
    public final void onSupportActionModeStarted(AbstractC1085b abstractC1085b) {
    }
}
