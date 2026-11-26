package androidx.activity;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.AbstractC0082d;
import androidx.activity.result.AbstractC0087i;
import androidx.activity.result.InterfaceC0081c;
import androidx.lifecycle.AbstractC0303e0;
import androidx.lifecycle.AbstractC0311i0;
import androidx.lifecycle.AbstractC0322o;
import androidx.lifecycle.C0313j0;
import androidx.lifecycle.C0317l0;
import androidx.lifecycle.C0323o0;
import androidx.lifecycle.C0329r0;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.EnumC0320n;
import androidx.lifecycle.FragmentC0307g0;
import androidx.lifecycle.InterfaceC0310i;
import androidx.lifecycle.InterfaceC0327q0;
import androidx.lifecycle.InterfaceC0328r;
import androidx.lifecycle.InterfaceC0331s0;
import androidx.lifecycle.InterfaceC0332t;
import androidx.lifecycle.SavedStateHandleAttacher;
import com.sekolah.cbt.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;
import p009b.C0407a;
import p009b.InterfaceC0408b;
import p015b5.C0525f;
import p016c.AbstractC0547b;
import p076j3.AbstractC1124b;
import p076j3.C1123a;
import p076j3.C1125c;
import p101m5.AbstractC1445k;
import p107n3.C1498a;
import p107n3.C1501d;
import p107n3.C1502e;
import p107n3.InterfaceC1503f;
import p121p1.AbstractC1593j;
import p144s2.InterfaceC1840a;
import p151t2.C1911o;
import p151t2.C1914p;
import p151t2.InterfaceC1920r;
import p186y5.InterfaceC2208a;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ComponentActivity extends androidx.core.app.ComponentActivity implements InterfaceC0331s0, InterfaceC0310i, InterfaceC1503f {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";

    /* renamed from: c */
    public static final /* synthetic */ int f111c = 0;
    private final AbstractC0087i mActivityResultRegistry;
    private int mContentLayoutId;
    private InterfaceC0327q0 mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    final C0077q mFullyDrawnReporter;
    private final AtomicInteger mNextLocalRequestCode;
    private C0061a0 mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC1840a> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1840a> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1840a> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC1840a> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1840a> mOnTrimMemoryListeners;
    final InterfaceExecutorC0074n mReportFullyDrawnExecutor;
    final C1502e mSavedStateRegistryController;
    private C0329r0 mViewModelStore;
    final C0407a mContextAwareHelper = new C0407a();
    private final C1914p mMenuHostHelper = new C1914p(new RunnableC0064d(0, this));
    private final C0335v mLifecycleRegistry = new C0335v(this);

    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.activity.e] */
    public ComponentActivity() {
        C1502e c1502e = new C1502e(this);
        this.mSavedStateRegistryController = c1502e;
        this.mOnBackPressedDispatcher = null;
        ViewTreeObserverOnDrawListenerC0075o viewTreeObserverOnDrawListenerC0075o = new ViewTreeObserverOnDrawListenerC0075o(this);
        this.mReportFullyDrawnExecutor = viewTreeObserverOnDrawListenerC0075o;
        this.mFullyDrawnReporter = new C0077q(viewTreeObserverOnDrawListenerC0075o, new InterfaceC2208a() { // from class: androidx.activity.e
            @Override // p186y5.InterfaceC2208a
            public final Object invoke() {
                int i7 = ComponentActivity.f111c;
                this.f135c.reportFullyDrawn();
                return null;
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new C0070j(this);
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().mo1038a(new InterfaceC0328r() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                if (enumC0318m == EnumC0318m.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        viewPeekDecorView.cancelPendingInputEvents();
                    }
                }
            }
        });
        getLifecycle().mo1038a(new InterfaceC0328r() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                if (enumC0318m == EnumC0318m.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.f2313b = null;
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.getViewModelStore().m1041a();
                    }
                    ViewTreeObserverOnDrawListenerC0075o viewTreeObserverOnDrawListenerC0075o2 = (ViewTreeObserverOnDrawListenerC0075o) ComponentActivity.this.mReportFullyDrawnExecutor;
                    ComponentActivity componentActivity = viewTreeObserverOnDrawListenerC0075o2.f151f;
                    componentActivity.getWindow().getDecorView().removeCallbacks(viewTreeObserverOnDrawListenerC0075o2);
                    componentActivity.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(viewTreeObserverOnDrawListenerC0075o2);
                }
            }
        });
        getLifecycle().mo1038a(new InterfaceC0328r() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                ComponentActivity componentActivity = ComponentActivity.this;
                componentActivity.ensureViewModelStore();
                componentActivity.getLifecycle().mo1039b(this);
            }
        });
        c1502e.m3599a();
        EnumC0320n enumC0320n = ((C0335v) getLifecycle()).f1794c;
        if (enumC0320n != EnumC0320n.f1772d && enumC0320n != EnumC0320n.f1773e) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (getSavedStateRegistry().m3596b() == null) {
            C0313j0 c0313j0 = new C0313j0(getSavedStateRegistry(), this);
            getSavedStateRegistry().m3597c("androidx.lifecycle.internal.SavedStateHandlesProvider", c0313j0);
            getLifecycle().mo1038a(new SavedStateHandleAttacher(c0313j0));
        }
        getSavedStateRegistry().m3597c(ACTIVITY_RESULT_TAG, new C0066f(0, this));
        addOnContextAvailableListener(new InterfaceC0408b() { // from class: androidx.activity.g
            @Override // p009b.InterfaceC0408b
            /* renamed from: a */
            public final void mo140a(ComponentActivity componentActivity) {
                ComponentActivity.m127a(this.f138a);
            }
        });
    }

    /* renamed from: a */
    public static void m127a(ComponentActivity componentActivity) {
        Bundle bundleM3595a = componentActivity.getSavedStateRegistry().m3595a(ACTIVITY_RESULT_TAG);
        if (bundleM3595a != null) {
            AbstractC0087i abstractC0087i = componentActivity.mActivityResultRegistry;
            HashMap map = abstractC0087i.f170b;
            HashMap map2 = abstractC0087i.f169a;
            Bundle bundle = abstractC0087i.f175g;
            ArrayList<Integer> integerArrayList = bundleM3595a.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
            ArrayList<String> stringArrayList = bundleM3595a.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
            if (stringArrayList == null || integerArrayList == null) {
                return;
            }
            abstractC0087i.f172d = bundleM3595a.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
            bundle.putAll(bundleM3595a.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
            for (int i7 = 0; i7 < stringArrayList.size(); i7++) {
                String str = stringArrayList.get(i7);
                if (map.containsKey(str)) {
                    Integer num = (Integer) map.remove(str);
                    if (!bundle.containsKey(str)) {
                        map2.remove(num);
                    }
                }
                Integer num2 = integerArrayList.get(i7);
                num2.intValue();
                String str2 = stringArrayList.get(i7);
                map2.put(num2, str2);
                abstractC0087i.f170b.put(str2, num2);
            }
        }
    }

    /* renamed from: b */
    public static Bundle m128b(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        AbstractC0087i abstractC0087i = componentActivity.mActivityResultRegistry;
        abstractC0087i.getClass();
        HashMap map = abstractC0087i.f170b;
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(map.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(map.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(abstractC0087i.f172d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) abstractC0087i.f175g.clone());
        return bundle;
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo160m(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    public void addMenuProvider(InterfaceC1920r interfaceC1920r) {
        C1914p c1914p = this.mMenuHostHelper;
        c1914p.f7845b.add(null);
        c1914p.f7844a.run();
    }

    public final void addOnConfigurationChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnConfigurationChangedListeners.add(interfaceC1840a);
    }

    public final void addOnContextAvailableListener(InterfaceC0408b interfaceC0408b) {
        C0407a c0407a = this.mContextAwareHelper;
        c0407a.getClass();
        AbstractC2326h.m5099e("listener", interfaceC0408b);
        ComponentActivity componentActivity = c0407a.f2313b;
        if (componentActivity != null) {
            interfaceC0408b.mo140a(componentActivity);
        }
        c0407a.f2312a.add(interfaceC0408b);
    }

    public final void addOnMultiWindowModeChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnMultiWindowModeChangedListeners.add(interfaceC1840a);
    }

    public final void addOnNewIntentListener(InterfaceC1840a interfaceC1840a) {
        this.mOnNewIntentListeners.add(interfaceC1840a);
    }

    public final void addOnPictureInPictureModeChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnPictureInPictureModeChangedListeners.add(interfaceC1840a);
    }

    public final void addOnTrimMemoryListener(InterfaceC1840a interfaceC1840a) {
        this.mOnTrimMemoryListeners.add(interfaceC1840a);
    }

    public void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            C0073m c0073m = (C0073m) getLastNonConfigurationInstance();
            if (c0073m != null) {
                this.mViewModelStore = c0073m.f147b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new C0329r0();
            }
        }
    }

    public final AbstractC0087i getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC0310i
    public AbstractC1124b getDefaultViewModelCreationExtras() {
        C1125c c1125c = new C1125c(C1123a.f5874b);
        Application application = getApplication();
        LinkedHashMap linkedHashMap = c1125c.f5875a;
        if (application != null) {
            linkedHashMap.put(C0323o0.f1780c, getApplication());
        }
        linkedHashMap.put(AbstractC0311i0.f1755a, this);
        linkedHashMap.put(AbstractC0311i0.f1756b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            linkedHashMap.put(AbstractC0311i0.f1757c, getIntent().getExtras());
        }
        return c1125c;
    }

    public InterfaceC0327q0 getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new C0317l0(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    public C0077q getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        C0073m c0073m = (C0073m) getLastNonConfigurationInstance();
        if (c0073m != null) {
            return c0073m.f146a;
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.InterfaceC0332t
    public AbstractC0322o getLifecycle() {
        return this.mLifecycleRegistry;
    }

    public final C0061a0 getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new C0061a0(new RunnableC0071k(0, this));
            getLifecycle().mo1038a(new InterfaceC0328r() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.lifecycle.InterfaceC0328r
                /* renamed from: c */
                public final void mo129c(InterfaceC0332t interfaceC0332t, EnumC0318m enumC0318m) {
                    if (enumC0318m != EnumC0318m.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    C0061a0 c0061a0 = ComponentActivity.this.mOnBackPressedDispatcher;
                    OnBackInvokedDispatcher onBackInvokedDispatcherM159a = AbstractC0072l.m159a((ComponentActivity) interfaceC0332t);
                    c0061a0.getClass();
                    AbstractC2326h.m5099e("invoker", onBackInvokedDispatcherM159a);
                    c0061a0.f126e = onBackInvokedDispatcherM159a;
                    c0061a0.m137c(c0061a0.f128g);
                }
            });
        }
        return this.mOnBackPressedDispatcher;
    }

    @Override // p107n3.InterfaceC1503f
    public final C1501d getSavedStateRegistry() {
        return this.mSavedStateRegistryController.f6826b;
    }

    @Override // androidx.lifecycle.InterfaceC0331s0
    public C0329r0 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void initializeViewTreeOwners() {
        AbstractC0311i0.m1031e(getWindow().getDecorView(), this);
        View decorView = getWindow().getDecorView();
        AbstractC2326h.m5099e("<this>", decorView);
        decorView.setTag(R.id.view_tree_view_model_store_owner, this);
        AbstractC1445k.m3494M(getWindow().getDecorView(), this);
        View decorView2 = getWindow().getDecorView();
        AbstractC2326h.m5099e("<this>", decorView2);
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        View decorView3 = getWindow().getDecorView();
        AbstractC2326h.m5099e("<this>", decorView3);
        decorView3.setTag(R.id.report_drawn, this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    public void onActivityResult(int i7, int i8, Intent intent) {
        if (this.mActivityResultRegistry.m172a(i7, i8, intent)) {
            return;
        }
        super.onActivityResult(i7, i8, intent);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onBackPressed() {
        getOnBackPressedDispatcher().m136b();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC1840a> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.m3600b(bundle);
        C0407a c0407a = this.mContextAwareHelper;
        c0407a.getClass();
        c0407a.f2313b = this;
        Iterator it = c0407a.f2312a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0408b) it.next()).mo140a(this);
        }
        super.onCreate(bundle);
        int i7 = FragmentC0307g0.f1747d;
        AbstractC0303e0.m1024b(this);
        int i8 = this.mContentLayoutId;
        if (i8 != 0) {
            setContentView(i8);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i7, menu);
        C1914p c1914p = this.mMenuHostHelper;
        getMenuInflater();
        Iterator it = c1914p.f7845b.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        if (i7 != 0) {
            return false;
        }
        Iterator it = this.mMenuHostHelper.f7845b.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z6) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC1840a> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0525f(18));
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC1840a> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        Iterator it = this.mMenuHostHelper.f7845b.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        super.onPanelClosed(i7, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z6) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC1840a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C0525f(19));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i7, View view, Menu menu) {
        if (i7 != 0) {
            return true;
        }
        super.onPreparePanel(i7, view, menu);
        Iterator it = this.mMenuHostHelper.f7845b.iterator();
        if (it.hasNext()) {
            throw AbstractC0068h.m147g(it);
        }
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.m172a(i7, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C0073m c0073m;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C0329r0 c0329r0 = this.mViewModelStore;
        if (c0329r0 == null && (c0073m = (C0073m) getLastNonConfigurationInstance()) != null) {
            c0329r0 = c0073m.f147b;
        }
        if (c0329r0 == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C0073m c0073m2 = new C0073m();
        c0073m2.f146a = objOnRetainCustomNonConfigurationInstance;
        c0073m2.f147b = c0329r0;
        return c0073m2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        AbstractC0322o lifecycle = getLifecycle();
        if (lifecycle instanceof C0335v) {
            ((C0335v) lifecycle).m1047g();
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m3601c(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i7) {
        super.onTrimMemory(i7);
        Iterator<InterfaceC1840a> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i7));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.f2313b;
    }

    public final <I, O> AbstractC0082d registerForActivityResult(AbstractC0547b abstractC0547b, AbstractC0087i abstractC0087i, InterfaceC0081c interfaceC0081c) {
        return abstractC0087i.m173c("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, abstractC0547b, interfaceC0081c);
    }

    public void removeMenuProvider(InterfaceC1920r interfaceC1920r) {
        this.mMenuHostHelper.m4373a();
    }

    public final void removeOnConfigurationChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnConfigurationChangedListeners.remove(interfaceC1840a);
    }

    public final void removeOnContextAvailableListener(InterfaceC0408b interfaceC0408b) {
        C0407a c0407a = this.mContextAwareHelper;
        c0407a.getClass();
        AbstractC2326h.m5099e("listener", interfaceC0408b);
        c0407a.f2312a.remove(interfaceC0408b);
    }

    public final void removeOnMultiWindowModeChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnMultiWindowModeChangedListeners.remove(interfaceC1840a);
    }

    public final void removeOnNewIntentListener(InterfaceC1840a interfaceC1840a) {
        this.mOnNewIntentListeners.remove(interfaceC1840a);
    }

    public final void removeOnPictureInPictureModeChangedListener(InterfaceC1840a interfaceC1840a) {
        this.mOnPictureInPictureModeChangedListeners.remove(interfaceC1840a);
    }

    public final void removeOnTrimMemoryListener(InterfaceC1840a interfaceC1840a) {
        this.mOnTrimMemoryListeners.remove(interfaceC1840a);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC1593j.m3758P()) {
                Trace.beginSection("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            C0077q c0077q = this.mFullyDrawnReporter;
            synchronized (c0077q.f152a) {
                try {
                    c0077q.f153b = true;
                    ArrayList arrayList = c0077q.f154c;
                    int size = arrayList.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList.get(i7);
                        i7++;
                        ((InterfaceC2208a) obj).invoke();
                    }
                    c0077q.f154c.clear();
                } finally {
                }
            }
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i7) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo160m(getWindow().getDecorView());
        super.setContentView(i7);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i7) {
        super.startActivityForResult(intent, i7);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i7, Intent intent, int i8, int i9, int i10) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i7, intent, i8, i9, i10);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i7, Bundle bundle) {
        super.startActivityForResult(intent, i7, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i7, Intent intent, int i8, int i9, int i10, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i7, intent, i8, i9, i10, bundle);
    }

    public final <I, O> AbstractC0082d registerForActivityResult(AbstractC0547b abstractC0547b, InterfaceC0081c interfaceC0081c) {
        return registerForActivityResult(abstractC0547b, this.mActivityResultRegistry, interfaceC0081c);
    }

    @Override // android.app.Activity
    public void setContentView(@SuppressLint({"UnknownNullness", "MissingNullability"}) View view) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo160m(getWindow().getDecorView());
        super.setContentView(view);
    }

    public void addMenuProvider(InterfaceC1920r interfaceC1920r, InterfaceC0332t interfaceC0332t) {
        C1914p c1914p = this.mMenuHostHelper;
        c1914p.f7845b.add(null);
        c1914p.f7844a.run();
        AbstractC0322o lifecycle = interfaceC0332t.getLifecycle();
        HashMap map = c1914p.f7846c;
        C1911o c1911o = (C1911o) map.remove(interfaceC1920r);
        if (c1911o != null) {
            c1911o.f7841a.mo1039b(c1911o.f7842b);
            c1911o.f7842b = null;
        }
        map.put(interfaceC1920r, new C1911o(lifecycle, new C1498a(1, c1914p)));
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z6, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z6, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC1840a> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C0525f(18));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z6, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z6, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC1840a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C0525f(19));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo160m(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }

    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(InterfaceC1920r interfaceC1920r, InterfaceC0332t interfaceC0332t, final EnumC0320n enumC0320n) {
        final C1914p c1914p = this.mMenuHostHelper;
        c1914p.getClass();
        AbstractC0322o lifecycle = interfaceC0332t.getLifecycle();
        HashMap map = c1914p.f7846c;
        C1911o c1911o = (C1911o) map.remove(interfaceC1920r);
        if (c1911o != null) {
            c1911o.f7841a.mo1039b(c1911o.f7842b);
            c1911o.f7842b = null;
        }
        map.put(interfaceC1920r, new C1911o(lifecycle, new InterfaceC0328r() { // from class: t2.n
            @Override // androidx.lifecycle.InterfaceC0328r
            /* renamed from: c */
            public final void mo129c(InterfaceC0332t interfaceC0332t2, EnumC0318m enumC0318m) {
                C1914p c1914p2 = c1914p;
                c1914p2.getClass();
                Runnable runnable = c1914p2.f7844a;
                CopyOnWriteArrayList copyOnWriteArrayList = c1914p2.f7845b;
                EnumC0318m.Companion.getClass();
                EnumC0320n enumC0320n2 = enumC0320n;
                AbstractC2326h.m5099e("state", enumC0320n2);
                int iOrdinal = enumC0320n2.ordinal();
                if (enumC0318m == (iOrdinal != 2 ? iOrdinal != 3 ? iOrdinal != 4 ? null : EnumC0318m.ON_RESUME : EnumC0318m.ON_START : EnumC0318m.ON_CREATE)) {
                    copyOnWriteArrayList.add(null);
                    runnable.run();
                    return;
                }
                EnumC0318m enumC0318m2 = EnumC0318m.ON_DESTROY;
                if (enumC0318m == enumC0318m2) {
                    c1914p2.m4373a();
                    return;
                }
                int iOrdinal2 = enumC0320n2.ordinal();
                if (iOrdinal2 != 2) {
                    enumC0318m2 = iOrdinal2 != 3 ? iOrdinal2 != 4 ? null : EnumC0318m.ON_PAUSE : EnumC0318m.ON_STOP;
                }
                if (enumC0318m == enumC0318m2) {
                    copyOnWriteArrayList.remove((Object) null);
                    runnable.run();
                }
            }
        }));
    }
}
