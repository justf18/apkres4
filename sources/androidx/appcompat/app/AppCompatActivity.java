package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.AbstractC0311i0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p000a.AbstractC0000a;
import p015b5.C0525f;
import p040f.AbstractC0759a;
import p040f.AbstractC0787o;
import p040f.AbstractC0791s;
import p040f.C0775i;
import p040f.C0776i0;
import p040f.C0777j;
import p040f.C0786n0;
import p040f.ExecutorC0768e0;
import p040f.InterfaceC0761b;
import p040f.InterfaceC0779k;
import p040f.LayoutInflaterFactory2C0798z;
import p040f.RunnableC0781l;
import p048g.AbstractC0836a;
import p059h2.AbstractC0906a;
import p059h2.AbstractC0931s;
import p059h2.C0919g0;
import p059h2.InterfaceC0917f0;
import p072j.AbstractC1085b;
import p072j.C1088e;
import p072j.C1093j;
import p072j.InterfaceC1084a;
import p075j2.AbstractC1118a;
import p083k2.AbstractC1181b;
import p083k2.AbstractC1192m;
import p087l.AbstractC1299p3;
import p087l.C1253g2;
import p087l.C1322v;
import p101m5.AbstractC1445k;
import p122p2.AbstractC1599b;
import p122p2.C1607j;
import p126q.C1663j;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements InterfaceC0779k, InterfaceC0917f0 {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private AbstractC0787o mDelegate;
    private Resources mResources;

    public AppCompatActivity() {
        getSavedStateRegistry().m3597c(DELEGATE_TAG, new C0775i(this));
        addOnContextAvailableListener(new C0777j(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m181d();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.m2417w();
        ((ViewGroup) layoutInflaterFactory2C0798z.f5003C.findViewById(R.id.content)).addView(view, layoutParams);
        layoutInflaterFactory2C0798z.f5039o.m2395a(layoutInflaterFactory2C0798z.f5038n.getCallback());
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        Configuration configuration;
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.f5017Q = true;
        int i7 = layoutInflaterFactory2C0798z.f5021U;
        if (i7 == -100) {
            i7 = AbstractC0787o.f4956d;
        }
        int iM2403C = layoutInflaterFactory2C0798z.m2403C(context, i7);
        int i8 = 0;
        if (AbstractC0787o.m2376b(context) && AbstractC0787o.m2376b(context)) {
            if (!AbstractC1599b.m3823a()) {
                synchronized (AbstractC0787o.f4963k) {
                    try {
                        C1607j c1607j = AbstractC0787o.f4957e;
                        if (c1607j == null) {
                            if (AbstractC0787o.f4958f == null) {
                                AbstractC0787o.f4958f = C1607j.m3834a(AbstractC0000a.m22j0(context));
                            }
                            if (!AbstractC0787o.f4958f.f7020a.f7021a.isEmpty()) {
                                AbstractC0787o.f4957e = AbstractC0787o.f4958f;
                            }
                        } else if (!c1607j.equals(AbstractC0787o.f4958f)) {
                            C1607j c1607j2 = AbstractC0787o.f4957e;
                            AbstractC0787o.f4958f = c1607j2;
                            AbstractC0000a.m18h0(context, c1607j2.f7020a.f7021a.toLanguageTags());
                        }
                    } finally {
                    }
                }
            } else if (!AbstractC0787o.f4960h) {
                AbstractC0787o.f4955c.execute(new RunnableC0781l(context, i8));
            }
        }
        C1607j c1607jM2399o = LayoutInflaterFactory2C0798z.m2399o(context);
        if (LayoutInflaterFactory2C0798z.f5000m0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(LayoutInflaterFactory2C0798z.m2400t(context, iM2403C, c1607jM2399o, null, false));
            } catch (IllegalStateException unused) {
            }
        } else if (context instanceof C1088e) {
            try {
                ((C1088e) context).m2956a(LayoutInflaterFactory2C0798z.m2400t(context, iM2403C, c1607jM2399o, null, false));
            } catch (IllegalStateException unused2) {
            }
        } else if (LayoutInflaterFactory2C0798z.f4999l0) {
            int i9 = Build.VERSION.SDK_INT;
            Configuration configuration2 = new Configuration();
            configuration2.uiMode = -1;
            configuration2.fontScale = 0.0f;
            Configuration configuration3 = context.createConfigurationContext(configuration2).getResources().getConfiguration();
            Configuration configuration4 = context.getResources().getConfiguration();
            configuration3.uiMode = configuration4.uiMode;
            if (configuration3.equals(configuration4)) {
                configuration = null;
            } else {
                configuration = new Configuration();
                configuration.fontScale = 0.0f;
                if (configuration3.diff(configuration4) != 0) {
                    float f7 = configuration3.fontScale;
                    float f8 = configuration4.fontScale;
                    if (f7 != f8) {
                        configuration.fontScale = f8;
                    }
                    int i10 = configuration3.mcc;
                    int i11 = configuration4.mcc;
                    if (i10 != i11) {
                        configuration.mcc = i11;
                    }
                    int i12 = configuration3.mnc;
                    int i13 = configuration4.mnc;
                    if (i12 != i13) {
                        configuration.mnc = i13;
                    }
                    AbstractC0791s.m2388a(configuration3, configuration4, configuration);
                    int i14 = configuration3.touchscreen;
                    int i15 = configuration4.touchscreen;
                    if (i14 != i15) {
                        configuration.touchscreen = i15;
                    }
                    int i16 = configuration3.keyboard;
                    int i17 = configuration4.keyboard;
                    if (i16 != i17) {
                        configuration.keyboard = i17;
                    }
                    int i18 = configuration3.keyboardHidden;
                    int i19 = configuration4.keyboardHidden;
                    if (i18 != i19) {
                        configuration.keyboardHidden = i19;
                    }
                    int i20 = configuration3.navigation;
                    int i21 = configuration4.navigation;
                    if (i20 != i21) {
                        configuration.navigation = i21;
                    }
                    int i22 = configuration3.navigationHidden;
                    int i23 = configuration4.navigationHidden;
                    if (i22 != i23) {
                        configuration.navigationHidden = i23;
                    }
                    int i24 = configuration3.orientation;
                    int i25 = configuration4.orientation;
                    if (i24 != i25) {
                        configuration.orientation = i25;
                    }
                    int i26 = configuration3.screenLayout & 15;
                    int i27 = configuration4.screenLayout & 15;
                    if (i26 != i27) {
                        configuration.screenLayout |= i27;
                    }
                    int i28 = configuration3.screenLayout & 192;
                    int i29 = configuration4.screenLayout & 192;
                    if (i28 != i29) {
                        configuration.screenLayout |= i29;
                    }
                    int i30 = configuration3.screenLayout & 48;
                    int i31 = configuration4.screenLayout & 48;
                    if (i30 != i31) {
                        configuration.screenLayout |= i31;
                    }
                    int i32 = configuration3.screenLayout & 768;
                    int i33 = configuration4.screenLayout & 768;
                    if (i32 != i33) {
                        configuration.screenLayout |= i33;
                    }
                    if (i9 >= 26) {
                        if ((configuration3.colorMode & 3) != (configuration4.colorMode & 3)) {
                            configuration.colorMode |= configuration4.colorMode & 3;
                        }
                        if ((configuration3.colorMode & 12) != (configuration4.colorMode & 12)) {
                            configuration.colorMode |= configuration4.colorMode & 12;
                        }
                    }
                    int i34 = configuration3.uiMode & 15;
                    int i35 = configuration4.uiMode & 15;
                    if (i34 != i35) {
                        configuration.uiMode |= i35;
                    }
                    int i36 = configuration3.uiMode & 48;
                    int i37 = configuration4.uiMode & 48;
                    if (i36 != i37) {
                        configuration.uiMode |= i37;
                    }
                    int i38 = configuration3.screenWidthDp;
                    int i39 = configuration4.screenWidthDp;
                    if (i38 != i39) {
                        configuration.screenWidthDp = i39;
                    }
                    int i40 = configuration3.screenHeightDp;
                    int i41 = configuration4.screenHeightDp;
                    if (i40 != i41) {
                        configuration.screenHeightDp = i41;
                    }
                    int i42 = configuration3.smallestScreenWidthDp;
                    int i43 = configuration4.smallestScreenWidthDp;
                    if (i42 != i43) {
                        configuration.smallestScreenWidthDp = i43;
                    }
                    int i44 = configuration3.densityDpi;
                    int i45 = configuration4.densityDpi;
                    if (i44 != i45) {
                        configuration.densityDpi = i45;
                    }
                }
            }
            Configuration configurationM2400t = LayoutInflaterFactory2C0798z.m2400t(context, iM2403C, c1607jM2399o, configuration, true);
            C1088e c1088e = new C1088e(context, com.sekolah.cbt.R.style.Theme_AppCompat_Empty);
            c1088e.m2956a(configurationM2400t);
            try {
                if (context.getTheme() != null) {
                    Resources.Theme theme = c1088e.getTheme();
                    if (i9 >= 29) {
                        AbstractC1192m.m3087a(theme);
                    } else {
                        synchronized (AbstractC1181b.f6107e) {
                            if (!AbstractC1181b.f6109g) {
                                try {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    AbstractC1181b.f6108f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                } catch (NoSuchMethodException unused3) {
                                }
                                AbstractC1181b.f6109g = true;
                            }
                            Method method = AbstractC1181b.f6108f;
                            if (method != null) {
                                try {
                                    method.invoke(theme, null);
                                } catch (IllegalAccessException | InvocationTargetException unused4) {
                                    AbstractC1181b.f6108f = null;
                                }
                            }
                        }
                    }
                }
            } catch (NullPointerException unused5) {
            }
            context = c1088e;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC0759a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo2322a()) {
                super.closeOptionsMenu();
            }
        }
    }

    /* renamed from: d */
    public final void m181d() {
        AbstractC0311i0.m1031e(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        AbstractC2326h.m5099e("<this>", decorView);
        decorView.setTag(com.sekolah.cbt.R.id.view_tree_view_model_store_owner, this);
        AbstractC1445k.m3494M(getWindow().getDecorView(), this);
        View decorView2 = getWindow().getDecorView();
        AbstractC2326h.m5099e("<this>", decorView2);
        decorView2.setTag(com.sekolah.cbt.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int keyCode = keyEvent.getKeyCode();
        AbstractC0759a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.mo2331j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i7) {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.m2417w();
        return (T) layoutInflaterFactory2C0798z.f5038n.findViewById(i7);
    }

    public AbstractC0787o getDelegate() {
        if (this.mDelegate == null) {
            ExecutorC0768e0 executorC0768e0 = AbstractC0787o.f4955c;
            this.mDelegate = new LayoutInflaterFactory2C0798z(this, null, this, this);
        }
        return this.mDelegate;
    }

    public InterfaceC0761b getDrawerToggleDelegate() {
        ((LayoutInflaterFactory2C0798z) getDelegate()).getClass();
        return new C0525f(14);
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        if (layoutInflaterFactory2C0798z.f5042r == null) {
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            layoutInflaterFactory2C0798z.f5042r = new C1093j(abstractC0759a != null ? abstractC0759a.mo2326e() : layoutInflaterFactory2C0798z.f5037m);
        }
        return layoutInflaterFactory2C0798z.f5042r;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i7 = AbstractC1299p3.f6393a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public AbstractC0759a getSupportActionBar() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.m2401A();
        return layoutInflaterFactory2C0798z.f5041q;
    }

    @Override // p059h2.InterfaceC0917f0
    public Intent getSupportParentActivityIntent() {
        return AbstractC0836a.m2464J(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().mo2378a();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        if (layoutInflaterFactory2C0798z.f5008H && layoutInflaterFactory2C0798z.f5002B) {
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            if (abstractC0759a != null) {
                abstractC0759a.mo2328g();
            }
        }
        C1322v c1322vM3248a = C1322v.m3248a();
        Context context = layoutInflaterFactory2C0798z.f5037m;
        synchronized (c1322vM3248a) {
            C1253g2 c1253g2 = c1322vM3248a.f6452a;
            synchronized (c1253g2) {
                C1663j c1663j = (C1663j) c1253g2.f6257b.get(context);
                if (c1663j != null) {
                    c1663j.m3886a();
                }
            }
        }
        layoutInflaterFactory2C0798z.f5020T = new Configuration(layoutInflaterFactory2C0798z.f5037m.getResources().getConfiguration());
        layoutInflaterFactory2C0798z.m2410m(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(C0919g0 c0919g0) {
        ArrayList arrayList = c0919g0.f5362c;
        AppCompatActivity appCompatActivity = c0919g0.f5363d;
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = AbstractC0836a.m2464J(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(appCompatActivity.getPackageManager());
            }
            int size = arrayList.size();
            try {
                for (Intent intentM2465K = AbstractC0836a.m2465K(appCompatActivity, component); intentM2465K != null; intentM2465K = AbstractC0836a.m2465K(appCompatActivity, intentM2465K.getComponent())) {
                    arrayList.add(size, intentM2465K);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e7) {
                throw new IllegalArgumentException(e7);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().mo2380d();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i7, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i7, keyEvent);
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i7, MenuItem menuItem) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        AbstractC0759a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.mo2325d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i7, Menu menu) {
        return super.onMenuOpened(i7, menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        super.onPanelClosed(i7, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onPostCreate(bundle);
        ((LayoutInflaterFactory2C0798z) getDelegate()).m2417w();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.onPostResume();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.m2401A();
        AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
        if (abstractC0759a != null) {
            abstractC0759a.mo2334m(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        super.onStart();
        ((LayoutInflaterFactory2C0798z) getDelegate()).m2410m(true, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        layoutInflaterFactory2C0798z.m2401A();
        AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
        if (abstractC0759a != null) {
            abstractC0759a.mo2334m(false);
        }
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        C0919g0 c0919g0 = new C0919g0(this);
        onCreateSupportNavigateUpTaskStack(c0919g0);
        onPrepareSupportNavigateUpTaskStack(c0919g0);
        ArrayList arrayList = c0919g0.f5362c;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        AbstractC1118a.m2971a(c0919g0.f5363d, intentArr, null);
        try {
            AbstractC0906a.m2570a(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i7) {
        super.onTitleChanged(charSequence, i7);
        getDelegate().mo2385j(charSequence);
    }

    @Override // p040f.InterfaceC0779k
    public AbstractC1085b onWindowStartingSupportActionMode(InterfaceC1084a interfaceC1084a) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        AbstractC0759a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.mo2332k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i7) {
        m181d();
        getDelegate().mo2382g(i7);
    }

    public void setSupportActionBar(Toolbar toolbar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z = (LayoutInflaterFactory2C0798z) getDelegate();
        if (layoutInflaterFactory2C0798z.f5036l instanceof Activity) {
            layoutInflaterFactory2C0798z.m2401A();
            AbstractC0759a abstractC0759a = layoutInflaterFactory2C0798z.f5041q;
            if (abstractC0759a instanceof C0786n0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            layoutInflaterFactory2C0798z.f5042r = null;
            if (abstractC0759a != null) {
                abstractC0759a.mo2329h();
            }
            layoutInflaterFactory2C0798z.f5041q = null;
            if (toolbar != null) {
                Object obj = layoutInflaterFactory2C0798z.f5036l;
                C0776i0 c0776i0 = new C0776i0(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : layoutInflaterFactory2C0798z.f5043s, layoutInflaterFactory2C0798z.f5039o);
                layoutInflaterFactory2C0798z.f5041q = c0776i0;
                layoutInflaterFactory2C0798z.f5039o.f4971d = c0776i0.f4907c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                layoutInflaterFactory2C0798z.f5039o.f4971d = null;
            }
            layoutInflaterFactory2C0798z.mo2378a();
        }
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i7) {
        super.setTheme(i7);
        ((LayoutInflaterFactory2C0798z) getDelegate()).f5022V = i7;
    }

    public AbstractC1085b startSupportActionMode(InterfaceC1084a interfaceC1084a) {
        return getDelegate().mo2386l(interfaceC1084a);
    }

    @Override // androidx.core.app.ComponentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().mo2378a();
    }

    public void supportNavigateUpTo(Intent intent) {
        AbstractC0931s.m2608b(this, intent);
    }

    public boolean supportRequestWindowFeature(int i7) {
        return getDelegate().mo2381f(i7);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return AbstractC0931s.m2609c(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        m181d();
        getDelegate().mo2383h(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        m181d();
        getDelegate().mo2384i(view, layoutParams);
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public void onLocalesChanged(C1607j c1607j) {
    }

    public void onNightModeChanged(int i7) {
    }

    public void onPrepareSupportNavigateUpTaskStack(C0919g0 c0919g0) {
    }

    @Override // p040f.InterfaceC0779k
    public void onSupportActionModeFinished(AbstractC1085b abstractC1085b) {
    }

    @Override // p040f.InterfaceC0779k
    public void onSupportActionModeStarted(AbstractC1085b abstractC1085b) {
    }

    @Deprecated
    public void setSupportProgress(int i7) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z6) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z6) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z6) {
    }
}
