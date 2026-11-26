package p040f;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.compose.p008ui.platform.AbstractC0109b;
import androidx.emoji2.text.C0241u;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import okhttp3.internal.p118ws.WebSocketProtocol;
import p032e.AbstractC0735a;
import p048g.AbstractC0836a;
import p072j.AbstractC1085b;
import p072j.C1088e;
import p072j.C1093j;
import p080k.InterfaceC1155k;
import p080k.MenuC1157m;
import p087l.AbstractC1309r3;
import p087l.C1245f;
import p087l.C1270k;
import p087l.C1274k3;
import p087l.C1322v;
import p087l.InterfaceC1237d1;
import p122p2.AbstractC1606i;
import p122p2.C1607j;
import p122p2.C1608k;
import p126q.C1673t;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1909n0;
import p151t2.AbstractC1945z0;
import p151t2.C1886g1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.z */
/* loaded from: classes.dex */
public final class LayoutInflaterFactory2C0798z extends AbstractC0787o implements InterfaceC1155k, LayoutInflater.Factory2 {

    /* renamed from: j0 */
    public static final C1673t f4997j0 = new C1673t(0);

    /* renamed from: k0 */
    public static final int[] f4998k0 = {R.attr.windowBackground};

    /* renamed from: l0 */
    public static final boolean f4999l0 = !"robolectric".equals(Build.FINGERPRINT);

    /* renamed from: m0 */
    public static final boolean f5000m0 = true;

    /* renamed from: B */
    public boolean f5002B;

    /* renamed from: C */
    public ViewGroup f5003C;

    /* renamed from: D */
    public TextView f5004D;

    /* renamed from: E */
    public View f5005E;

    /* renamed from: F */
    public boolean f5006F;

    /* renamed from: G */
    public boolean f5007G;

    /* renamed from: H */
    public boolean f5008H;

    /* renamed from: I */
    public boolean f5009I;

    /* renamed from: J */
    public boolean f5010J;

    /* renamed from: K */
    public boolean f5011K;

    /* renamed from: L */
    public boolean f5012L;

    /* renamed from: M */
    public boolean f5013M;

    /* renamed from: N */
    public C0797y[] f5014N;

    /* renamed from: O */
    public C0797y f5015O;

    /* renamed from: P */
    public boolean f5016P;

    /* renamed from: Q */
    public boolean f5017Q;

    /* renamed from: R */
    public boolean f5018R;

    /* renamed from: S */
    public boolean f5019S;

    /* renamed from: T */
    public Configuration f5020T;

    /* renamed from: U */
    public final int f5021U;

    /* renamed from: V */
    public int f5022V;

    /* renamed from: W */
    public int f5023W;

    /* renamed from: X */
    public boolean f5024X;

    /* renamed from: Y */
    public C0794v f5025Y;

    /* renamed from: Z */
    public C0794v f5026Z;

    /* renamed from: a0 */
    public boolean f5027a0;

    /* renamed from: b0 */
    public int f5028b0;

    /* renamed from: d0 */
    public boolean f5030d0;

    /* renamed from: e0 */
    public Rect f5031e0;

    /* renamed from: f0 */
    public Rect f5032f0;

    /* renamed from: g0 */
    public C0764c0 f5033g0;

    /* renamed from: h0 */
    public OnBackInvokedDispatcher f5034h0;

    /* renamed from: i0 */
    public OnBackInvokedCallback f5035i0;

    /* renamed from: l */
    public final Object f5036l;

    /* renamed from: m */
    public final Context f5037m;

    /* renamed from: n */
    public Window f5038n;

    /* renamed from: o */
    public WindowCallbackC0793u f5039o;

    /* renamed from: p */
    public final Object f5040p;

    /* renamed from: q */
    public AbstractC0759a f5041q;

    /* renamed from: r */
    public C1093j f5042r;

    /* renamed from: s */
    public CharSequence f5043s;

    /* renamed from: t */
    public InterfaceC1237d1 f5044t;

    /* renamed from: u */
    public C0789q f5045u;

    /* renamed from: v */
    public C0789q f5046v;

    /* renamed from: w */
    public AbstractC1085b f5047w;

    /* renamed from: x */
    public ActionBarContextView f5048x;

    /* renamed from: y */
    public PopupWindow f5049y;

    /* renamed from: z */
    public RunnableC0788p f5050z;

    /* renamed from: A */
    public C1886g1 f5001A = null;

    /* renamed from: c0 */
    public final RunnableC0788p f5029c0 = new RunnableC0788p(this, 0);

    public LayoutInflaterFactory2C0798z(Context context, Window window, InterfaceC0779k interfaceC0779k, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.f5021U = -100;
        this.f5037m = context;
        this.f5040p = interfaceC0779k;
        this.f5036l = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (!(context instanceof AppCompatActivity)) {
                        if (!(context instanceof ContextWrapper)) {
                            break;
                        } else {
                            context = ((ContextWrapper) context).getBaseContext();
                        }
                    } else {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    }
                } else {
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.f5021U = ((LayoutInflaterFactory2C0798z) appCompatActivity.getDelegate()).f5021U;
            }
        }
        if (this.f5021U == -100) {
            String name = this.f5036l.getClass().getName();
            C1673t c1673t = f4997j0;
            Integer num = (Integer) c1673t.get(name);
            if (num != null) {
                this.f5021U = num.intValue();
                c1673t.remove(this.f5036l.getClass().getName());
            }
        }
        if (window != null) {
            m2411n(window);
        }
        C1322v.m3250d();
    }

    /* renamed from: o */
    public static C1607j m2399o(Context context) {
        C1607j c1607j;
        C1607j c1607j2;
        if (Build.VERSION.SDK_INT >= 33 || (c1607j = AbstractC0787o.f4957e) == null) {
            return null;
        }
        C1608k c1608k = c1607j.f7020a;
        C1607j c1607jM2389b = AbstractC0791s.m2389b(context.getApplicationContext().getResources().getConfiguration());
        if (c1608k.f7021a.isEmpty()) {
            c1607j2 = C1607j.f7019b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i7 = 0;
            while (i7 < c1607jM2389b.f7020a.f7021a.size() + c1608k.f7021a.size()) {
                Locale locale = i7 < c1608k.f7021a.size() ? c1608k.f7021a.get(i7) : c1607jM2389b.f7020a.f7021a.get(i7 - c1608k.f7021a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i7++;
            }
            c1607j2 = new C1607j(new C1608k(AbstractC1606i.m3831a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return c1607j2.f7020a.f7021a.isEmpty() ? c1607jM2389b : c1607j2;
    }

    /* renamed from: t */
    public static Configuration m2400t(Context context, int i7, C1607j c1607j, Configuration configuration, boolean z6) {
        int i8 = i7 != 1 ? i7 != 2 ? z6 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48 : 32 : 16;
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i8 | (configuration2.uiMode & (-49));
        if (c1607j != null) {
            AbstractC0791s.m2391d(configuration2, c1607j);
        }
        return configuration2;
    }

    /* renamed from: A */
    public final void m2401A() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2417w();
        if (this.f5008H && this.f5041q == null) {
            Object obj = this.f5036l;
            if (obj instanceof Activity) {
                this.f5041q = new C0786n0((Activity) obj, this.f5009I);
            } else if (obj instanceof Dialog) {
                this.f5041q = new C0786n0((Dialog) obj);
            }
            AbstractC0759a abstractC0759a = this.f5041q;
            if (abstractC0759a != null) {
                abstractC0759a.mo2333l(this.f5030d0);
            }
        }
    }

    /* renamed from: B */
    public final void m2402B(int i7) {
        this.f5028b0 = (1 << i7) | this.f5028b0;
        if (this.f5027a0) {
            return;
        }
        View decorView = this.f5038n.getDecorView();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4282m(decorView, this.f5029c0);
        this.f5027a0 = true;
    }

    /* renamed from: C */
    public final int m2403C(Context context, int i7) {
        if (i7 != -100) {
            if (i7 != -1) {
                if (i7 != 0) {
                    if (i7 != 1 && i7 != 2) {
                        if (i7 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.f5026Z == null) {
                            this.f5026Z = new C0794v(this, context);
                        }
                        return this.f5026Z.mo367g();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return m2419y(context).mo367g();
                }
            }
            return i7;
        }
        return -1;
    }

    /* renamed from: D */
    public final boolean m2404D() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean z6 = this.f5016P;
        this.f5016P = false;
        C0797y c0797yM2420z = m2420z(0);
        if (!c0797yM2420z.f4993m) {
            AbstractC1085b abstractC1085b = this.f5047w;
            if (abstractC1085b != null) {
                abstractC1085b.mo2356a();
                return true;
            }
            m2401A();
            AbstractC0759a abstractC0759a = this.f5041q;
            if (abstractC0759a == null || !abstractC0759a.mo2323b()) {
                return false;
            }
        } else if (!z6) {
            m2414s(c0797yM2420z, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:87:0x0176, code lost:
    
        if (r2.f5990h.getCount() > 0) goto L88;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* renamed from: E */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2405E(p040f.C0797y r18, android.view.KeyEvent r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.m2405E(f.y, android.view.KeyEvent):void");
    }

    /* renamed from: F */
    public final boolean m2406F(C0797y c0797y, int i7, KeyEvent keyEvent) {
        MenuC1157m menuC1157m;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((c0797y.f4991k || m2407G(c0797y, keyEvent)) && (menuC1157m = c0797y.f4988h) != null) {
            return menuC1157m.performShortcut(i7, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00d0  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2407G(p040f.C0797y r13, android.view.KeyEvent r14) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.m2407G(f.y, android.view.KeyEvent):boolean");
    }

    /* renamed from: H */
    public final void m2408H() {
        if (this.f5002B) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    /* renamed from: I */
    public final void m2409I() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z6 = false;
            if (this.f5034h0 != null && (m2420z(0).f4993m || this.f5047w != null)) {
                z6 = true;
            }
            if (z6 && this.f5035i0 == null) {
                this.f5035i0 = AbstractC0792t.m2393b(this.f5034h0, this);
            } else {
                if (z6 || (onBackInvokedCallback = this.f5035i0) == null) {
                    return;
                }
                AbstractC0792t.m2394c(this.f5034h0, onBackInvokedCallback);
            }
        }
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: a */
    public final void mo2378a() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (this.f5041q != null) {
            m2401A();
            if (this.f5041q.mo2327f()) {
                return;
            }
            m2402B(0);
        }
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: c */
    public final void mo2379c() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        String strM2466L;
        this.f5017Q = true;
        m2410m(false, true);
        m2418x();
        Object obj = this.f5036l;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strM2466L = AbstractC0836a.m2466L(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e7) {
                    throw new IllegalArgumentException(e7);
                }
            } catch (IllegalArgumentException unused) {
                strM2466L = null;
            }
            if (strM2466L != null) {
                AbstractC0759a abstractC0759a = this.f5041q;
                if (abstractC0759a == null) {
                    this.f5030d0 = true;
                } else {
                    abstractC0759a.mo2333l(true);
                }
            }
            synchronized (AbstractC0787o.f4962j) {
                AbstractC0787o.m2377e(this);
                AbstractC0787o.f4961i.add(new WeakReference(this));
            }
        }
        this.f5020T = new Configuration(this.f5037m.getResources().getConfiguration());
        this.f5018R = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    @Override // p040f.AbstractC0787o
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo2380d() {
        /*
            r3 = this;
            java.lang.Object r0 = r3.f5036l
            boolean r0 = r0 instanceof android.app.Activity
            if (r0 == 0) goto L11
            java.lang.Object r0 = p040f.AbstractC0787o.f4962j
            monitor-enter(r0)
            p040f.AbstractC0787o.m2377e(r3)     // Catch: java.lang.Throwable -> Le
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            goto L11
        Le:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Le
            throw r1
        L11:
            boolean r0 = r3.f5027a0
            if (r0 == 0) goto L20
            android.view.Window r0 = r3.f5038n
            android.view.View r0 = r0.getDecorView()
            f.p r1 = r3.f5029c0
            r0.removeCallbacks(r1)
        L20:
            r0 = 1
            r3.f5019S = r0
            int r0 = r3.f5021U
            r1 = -100
            if (r0 == r1) goto L4d
            java.lang.Object r0 = r3.f5036l
            boolean r1 = r0 instanceof android.app.Activity
            if (r1 == 0) goto L4d
            android.app.Activity r0 = (android.app.Activity) r0
            boolean r0 = r0.isChangingConfigurations()
            if (r0 == 0) goto L4d
            q.t r0 = p040f.LayoutInflaterFactory2C0798z.f4997j0
            java.lang.Object r1 = r3.f5036l
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            int r2 = r3.f5021U
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r0.put(r1, r2)
            goto L5c
        L4d:
            q.t r0 = p040f.LayoutInflaterFactory2C0798z.f4997j0
            java.lang.Object r1 = r3.f5036l
            java.lang.Class r1 = r1.getClass()
            java.lang.String r1 = r1.getName()
            r0.remove(r1)
        L5c:
            f.a r0 = r3.f5041q
            if (r0 == 0) goto L63
            r0.mo2329h()
        L63:
            f.v r0 = r3.f5025Y
            if (r0 == 0) goto L6a
            r0.m363c()
        L6a:
            f.v r0 = r3.f5026Z
            if (r0 == 0) goto L71
            r0.m363c()
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.mo2380d():void");
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: f */
    public final boolean mo2381f(int i7) {
        if (i7 == 8) {
            i7 = 108;
        } else if (i7 == 9) {
            i7 = 109;
        }
        if (this.f5012L && i7 == 108) {
            return false;
        }
        if (this.f5008H && i7 == 1) {
            this.f5008H = false;
        }
        if (i7 == 1) {
            m2408H();
            this.f5012L = true;
            return true;
        }
        if (i7 == 2) {
            m2408H();
            this.f5006F = true;
            return true;
        }
        if (i7 == 5) {
            m2408H();
            this.f5007G = true;
            return true;
        }
        if (i7 == 10) {
            m2408H();
            this.f5010J = true;
            return true;
        }
        if (i7 == 108) {
            m2408H();
            this.f5008H = true;
            return true;
        }
        if (i7 != 109) {
            return this.f5038n.requestFeature(i7);
        }
        m2408H();
        this.f5009I = true;
        return true;
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: g */
    public final void mo2382g(int i7) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2417w();
        ViewGroup viewGroup = (ViewGroup) this.f5003C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f5037m).inflate(i7, viewGroup);
        this.f5039o.m2395a(this.f5038n.getCallback());
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: h */
    public final void mo2383h(View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2417w();
        ViewGroup viewGroup = (ViewGroup) this.f5003C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.f5039o.m2395a(this.f5038n.getCallback());
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: i */
    public final void mo2384i(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m2417w();
        ViewGroup viewGroup = (ViewGroup) this.f5003C.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.f5039o.m2395a(this.f5038n.getCallback());
    }

    @Override // p040f.AbstractC0787o
    /* renamed from: j */
    public final void mo2385j(CharSequence charSequence) {
        this.f5043s = charSequence;
        InterfaceC1237d1 interfaceC1237d1 = this.f5044t;
        if (interfaceC1237d1 != null) {
            interfaceC1237d1.setWindowTitle(charSequence);
            return;
        }
        AbstractC0759a abstractC0759a = this.f5041q;
        if (abstractC0759a != null) {
            abstractC0759a.mo2335n(charSequence);
            return;
        }
        TextView textView = this.f5004D;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // p080k.InterfaceC1155k
    /* renamed from: k */
    public final boolean mo83k(MenuC1157m menuC1157m, MenuItem menuItem) {
        C0797y c0797y;
        Window.Callback callback = this.f5038n.getCallback();
        if (callback != null && !this.f5019S) {
            MenuC1157m menuC1157mMo3014k = menuC1157m.mo3014k();
            C0797y[] c0797yArr = this.f5014N;
            int length = c0797yArr != null ? c0797yArr.length : 0;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    c0797y = c0797yArr[i7];
                    if (c0797y != null && c0797y.f4988h == menuC1157mMo3014k) {
                        break;
                    }
                    i7++;
                } else {
                    c0797y = null;
                    break;
                }
            }
            if (c0797y != null) {
                return callback.onMenuItemSelected(c0797y.f4981a, menuItem);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01a6  */
    /* JADX WARN: Type inference failed for: r1v1, types: [f.k, java.lang.Object] */
    @Override // p040f.AbstractC0787o
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final p072j.AbstractC1085b mo2386l(p072j.InterfaceC1084a r9) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.mo2386l(j.a):j.b");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2410m(boolean r17, boolean r18) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, android.content.pm.PackageManager.NameNotFoundException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 562
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.m2410m(boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m2411n(android.view.Window r4) {
        /*
            r3 = this;
            android.view.Window r0 = r3.f5038n
            java.lang.String r1 = "AppCompat has already installed itself into the Window"
            if (r0 != 0) goto L66
            android.view.Window$Callback r0 = r4.getCallback()
            boolean r2 = r0 instanceof p040f.WindowCallbackC0793u
            if (r2 != 0) goto L60
            f.u r1 = new f.u
            r1.<init>(r3, r0)
            r3.f5039o = r1
            r4.setCallback(r1)
            android.content.Context r0 = r3.f5037m
            int[] r1 = p040f.LayoutInflaterFactory2C0798z.f4998k0
            r2 = 0
            androidx.emoji2.text.u r0 = androidx.emoji2.text.C0241u.m844O(r0, r2, r1)
            r1 = 0
            android.graphics.drawable.Drawable r1 = r0.m848B(r1)
            if (r1 == 0) goto L2b
            r4.setBackgroundDrawable(r1)
        L2b:
            r0.m863S()
            r3.f5038n = r4
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 33
            if (r4 < r0) goto L5f
            android.window.OnBackInvokedDispatcher r4 = r3.f5034h0
            if (r4 != 0) goto L5f
            if (r4 == 0) goto L45
            android.window.OnBackInvokedCallback r0 = r3.f5035i0
            if (r0 == 0) goto L45
            p040f.AbstractC0792t.m2394c(r4, r0)
            r3.f5035i0 = r2
        L45:
            java.lang.Object r4 = r3.f5036l
            boolean r0 = r4 instanceof android.app.Activity
            if (r0 == 0) goto L5a
            android.app.Activity r4 = (android.app.Activity) r4
            android.view.Window r0 = r4.getWindow()
            if (r0 == 0) goto L5a
            android.window.OnBackInvokedDispatcher r4 = p040f.AbstractC0792t.m2392a(r4)
            r3.f5034h0 = r4
            goto L5c
        L5a:
            r3.f5034h0 = r2
        L5c:
            r3.m2409I()
        L5f:
            return
        L60:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r1)
            throw r4
        L66:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r1)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.m2411n(android.view.Window):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:113:0x01ba
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    @Override // android.view.LayoutInflater.Factory2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.view.View onCreateView(android.view.View r9, java.lang.String r10, android.content.Context r11, android.util.AttributeSet r12) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.onCreateView(android.view.View, java.lang.String, android.content.Context, android.util.AttributeSet):android.view.View");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.m3189h() != false) goto L20;
     */
    @Override // p080k.InterfaceC1155k
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo88p(p080k.MenuC1157m r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r5 = this;
            l.d1 r6 = r5.f5044t
            r0 = 1
            r1 = 0
            if (r6 == 0) goto Ld3
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m209k()
            l.e1 r6 = r6.f266g
            l.k3 r6 = (p087l.C1274k3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f6324a
            int r2 = r6.getVisibility()
            if (r2 != 0) goto Ld3
            androidx.appcompat.widget.ActionMenuView r6 = r6.f516c
            if (r6 == 0) goto Ld3
            boolean r6 = r6.f292u
            if (r6 == 0) goto Ld3
            android.content.Context r6 = r5.f5037m
            android.view.ViewConfiguration r6 = android.view.ViewConfiguration.get(r6)
            boolean r6 = r6.hasPermanentMenuKey()
            if (r6 == 0) goto L4a
            l.d1 r6 = r5.f5044t
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m209k()
            l.e1 r6 = r6.f266g
            l.k3 r6 = (p087l.C1274k3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f6324a
            androidx.appcompat.widget.ActionMenuView r6 = r6.f516c
            if (r6 == 0) goto Ld3
            l.k r6 = r6.f293v
            if (r6 == 0) goto Ld3
            l.h r2 = r6.f6319x
            if (r2 != 0) goto L4a
            boolean r6 = r6.m3189h()
            if (r6 == 0) goto Ld3
        L4a:
            android.view.Window r6 = r5.f5038n
            android.view.Window$Callback r6 = r6.getCallback()
            l.d1 r2 = r5.f5044t
            androidx.appcompat.widget.ActionBarOverlayLayout r2 = (androidx.appcompat.widget.ActionBarOverlayLayout) r2
            r2.m209k()
            l.e1 r2 = r2.f266g
            l.k3 r2 = (p087l.C1274k3) r2
            androidx.appcompat.widget.Toolbar r2 = r2.f6324a
            boolean r2 = r2.m261p()
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 == 0) goto L8c
            l.d1 r0 = r5.f5044t
            androidx.appcompat.widget.ActionBarOverlayLayout r0 = (androidx.appcompat.widget.ActionBarOverlayLayout) r0
            r0.m209k()
            l.e1 r0 = r0.f266g
            l.k3 r0 = (p087l.C1274k3) r0
            androidx.appcompat.widget.Toolbar r0 = r0.f6324a
            androidx.appcompat.widget.ActionMenuView r0 = r0.f516c
            if (r0 == 0) goto L7e
            l.k r0 = r0.f293v
            if (r0 == 0) goto L7e
            boolean r0 = r0.m3188e()
        L7e:
            boolean r0 = r5.f5019S
            if (r0 != 0) goto Ld2
            f.y r0 = r5.m2420z(r1)
            k.m r0 = r0.f4988h
            r6.onPanelClosed(r3, r0)
            return
        L8c:
            if (r6 == 0) goto Ld2
            boolean r2 = r5.f5019S
            if (r2 != 0) goto Ld2
            boolean r2 = r5.f5027a0
            if (r2 == 0) goto La9
            int r2 = r5.f5028b0
            r0 = r0 & r2
            if (r0 == 0) goto La9
            android.view.Window r0 = r5.f5038n
            android.view.View r0 = r0.getDecorView()
            f.p r2 = r5.f5029c0
            r0.removeCallbacks(r2)
            r2.run()
        La9:
            f.y r0 = r5.m2420z(r1)
            k.m r2 = r0.f4988h
            if (r2 == 0) goto Ld2
            boolean r4 = r0.f4995o
            if (r4 != 0) goto Ld2
            android.view.View r4 = r0.f4987g
            boolean r1 = r6.onPreparePanel(r1, r4, r2)
            if (r1 == 0) goto Ld2
            k.m r0 = r0.f4988h
            r6.onMenuOpened(r3, r0)
            l.d1 r6 = r5.f5044t
            androidx.appcompat.widget.ActionBarOverlayLayout r6 = (androidx.appcompat.widget.ActionBarOverlayLayout) r6
            r6.m209k()
            l.e1 r6 = r6.f266g
            l.k3 r6 = (p087l.C1274k3) r6
            androidx.appcompat.widget.Toolbar r6 = r6.f6324a
            r6.m267v()
        Ld2:
            return
        Ld3:
            f.y r6 = r5.m2420z(r1)
            r6.f4994n = r0
            r5.m2414s(r6, r1)
            r0 = 0
            r5.m2405E(r6, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.mo88p(k.m):void");
    }

    /* renamed from: q */
    public final void m2412q(int i7, C0797y c0797y, MenuC1157m menuC1157m) {
        if (menuC1157m == null) {
            if (c0797y == null && i7 >= 0) {
                C0797y[] c0797yArr = this.f5014N;
                if (i7 < c0797yArr.length) {
                    c0797y = c0797yArr[i7];
                }
            }
            if (c0797y != null) {
                menuC1157m = c0797y.f4988h;
            }
        }
        if ((c0797y == null || c0797y.f4993m) && !this.f5019S) {
            WindowCallbackC0793u windowCallbackC0793u = this.f5039o;
            Window.Callback callback = this.f5038n.getCallback();
            windowCallbackC0793u.getClass();
            try {
                windowCallbackC0793u.f4974g = true;
                callback.onPanelClosed(i7, menuC1157m);
            } finally {
                windowCallbackC0793u.f4974g = false;
            }
        }
    }

    /* renamed from: r */
    public final void m2413r(MenuC1157m menuC1157m) {
        C1270k c1270k;
        if (this.f5013M) {
            return;
        }
        this.f5013M = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f5044t;
        actionBarOverlayLayout.m209k();
        ActionMenuView actionMenuView = ((C1274k3) actionBarOverlayLayout.f266g).f6324a.f516c;
        if (actionMenuView != null && (c1270k = actionMenuView.f293v) != null) {
            c1270k.m3188e();
            C1245f c1245f = c1270k.f6318w;
            if (c1245f != null && c1245f.m3055b()) {
                c1245f.f6073i.dismiss();
            }
        }
        Window.Callback callback = this.f5038n.getCallback();
        if (callback != null && !this.f5019S) {
            callback.onPanelClosed(108, menuC1157m);
        }
        this.f5013M = false;
    }

    /* renamed from: s */
    public final void m2414s(C0797y c0797y, boolean z6) {
        C0796x c0796x;
        InterfaceC1237d1 interfaceC1237d1;
        if (z6 && c0797y.f4981a == 0 && (interfaceC1237d1 = this.f5044t) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) interfaceC1237d1;
            actionBarOverlayLayout.m209k();
            if (((C1274k3) actionBarOverlayLayout.f266g).f6324a.m261p()) {
                m2413r(c0797y.f4988h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f5037m.getSystemService("window");
        if (windowManager != null && c0797y.f4993m && (c0796x = c0797y.f4985e) != null) {
            windowManager.removeView(c0796x);
            if (z6) {
                m2412q(c0797y.f4981a, c0797y, null);
            }
        }
        c0797y.f4991k = false;
        c0797y.f4992l = false;
        c0797y.f4993m = false;
        c0797y.f4986f = null;
        c0797y.f4994n = true;
        if (this.f5015O == c0797y) {
            this.f5015O = null;
        }
        if (c0797y.f4981a == 0) {
            m2409I();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011b  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m2415u(android.view.KeyEvent r7) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.LayoutInflaterFactory2C0798z.m2415u(android.view.KeyEvent):boolean");
    }

    /* renamed from: v */
    public final void m2416v(int i7) {
        C0797y c0797yM2420z = m2420z(i7);
        if (c0797yM2420z.f4988h != null) {
            Bundle bundle = new Bundle();
            c0797yM2420z.f4988h.m3038u(bundle);
            if (bundle.size() > 0) {
                c0797yM2420z.f4996p = bundle;
            }
            c0797yM2420z.f4988h.m3042y();
            c0797yM2420z.f4988h.clear();
        }
        c0797yM2420z.f4995o = true;
        c0797yM2420z.f4994n = true;
        if ((i7 == 108 || i7 == 0) && this.f5044t != null) {
            C0797y c0797yM2420z2 = m2420z(0);
            c0797yM2420z2.f4991k = false;
            m2407G(c0797yM2420z2, null);
        }
    }

    /* renamed from: w */
    public final void m2417w() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        ViewGroup viewGroup;
        if (this.f5002B) {
            return;
        }
        Context context = this.f5037m;
        int[] iArr = AbstractC0735a.f4721k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        int i7 = 0;
        int i8 = 1;
        if (typedArrayObtainStyledAttributes.getBoolean(WebSocketProtocol.PAYLOAD_SHORT, false)) {
            mo2381f(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            mo2381f(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            mo2381f(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            mo2381f(10);
        }
        this.f5011K = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        m2418x();
        this.f5038n.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.f5012L) {
            viewGroup = this.f5010J ? (ViewGroup) layoutInflaterFrom.inflate(com.sekolah.cbt.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.sekolah.cbt.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.f5011K) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.sekolah.cbt.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.f5009I = false;
            this.f5008H = false;
        } else if (this.f5008H) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.sekolah.cbt.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new C1088e(context, typedValue.resourceId) : context).inflate(com.sekolah.cbt.R.layout.abc_screen_toolbar, (ViewGroup) null);
            InterfaceC1237d1 interfaceC1237d1 = (InterfaceC1237d1) viewGroup.findViewById(com.sekolah.cbt.R.id.decor_content_parent);
            this.f5044t = interfaceC1237d1;
            interfaceC1237d1.setWindowCallback(this.f5038n.getCallback());
            if (this.f5009I) {
                ((ActionBarOverlayLayout) this.f5044t).m204f(109);
            }
            if (this.f5006F) {
                ((ActionBarOverlayLayout) this.f5044t).m204f(2);
            }
            if (this.f5007G) {
                ((ActionBarOverlayLayout) this.f5044t).m204f(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.f5008H + ", windowActionBarOverlay: " + this.f5009I + ", android:windowIsFloating: " + this.f5011K + ", windowActionModeOverlay: " + this.f5010J + ", windowNoTitle: " + this.f5012L + " }");
        }
        C0789q c0789q = new C0789q(this, i7);
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1909n0.m4358u(viewGroup, c0789q);
        if (this.f5044t == null) {
            this.f5004D = (TextView) viewGroup.findViewById(com.sekolah.cbt.R.id.title);
        }
        Method method = AbstractC1309r3.f6407a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.sekolah.cbt.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f5038n.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f5038n.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new C0789q(this, i8));
        this.f5003C = viewGroup;
        Object obj = this.f5036l;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f5043s;
        if (!TextUtils.isEmpty(title)) {
            InterfaceC1237d1 interfaceC1237d12 = this.f5044t;
            if (interfaceC1237d12 != null) {
                interfaceC1237d12.setWindowTitle(title);
            } else {
                AbstractC0759a abstractC0759a = this.f5041q;
                if (abstractC0759a != null) {
                    abstractC0759a.mo2335n(title);
                } else {
                    TextView textView = this.f5004D;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.f5003C.findViewById(R.id.content);
        View decorView = this.f5038n.getDecorView();
        contentFrameLayout2.setDecorPadding(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(122)) {
            typedArrayObtainStyledAttributes2.getValue(122, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(121)) {
            typedArrayObtainStyledAttributes2.getValue(121, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f5002B = true;
        C0797y c0797yM2420z = m2420z(0);
        if (this.f5019S || c0797yM2420z.f4988h != null) {
            return;
        }
        m2402B(108);
    }

    /* renamed from: x */
    public final void m2418x() {
        if (this.f5038n == null) {
            Object obj = this.f5036l;
            if (obj instanceof Activity) {
                m2411n(((Activity) obj).getWindow());
            }
        }
        if (this.f5038n == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    /* renamed from: y */
    public final AbstractC0109b m2419y(Context context) {
        if (this.f5025Y == null) {
            if (C0241u.f1447g == null) {
                Context applicationContext = context.getApplicationContext();
                C0241u.f1447g = new C0241u(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.f5025Y = new C0794v(this, C0241u.f1447g);
        }
        return this.f5025Y;
    }

    /* renamed from: z */
    public final C0797y m2420z(int i7) {
        C0797y[] c0797yArr = this.f5014N;
        if (c0797yArr == null || c0797yArr.length <= i7) {
            C0797y[] c0797yArr2 = new C0797y[i7 + 1];
            if (c0797yArr != null) {
                System.arraycopy(c0797yArr, 0, c0797yArr2, 0, c0797yArr.length);
            }
            this.f5014N = c0797yArr2;
            c0797yArr = c0797yArr2;
        }
        C0797y c0797y = c0797yArr[i7];
        if (c0797y != null) {
            return c0797y;
        }
        C0797y c0797y2 = new C0797y();
        c0797y2.f4981a = i7;
        c0797y2.f4994n = false;
        c0797yArr[i7] = c0797y2;
        return c0797y2;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
