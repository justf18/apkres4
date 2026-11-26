package androidx.fragment.app;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.activity.result.C0088j;
import androidx.emoji2.text.C0241u;
import androidx.lifecycle.C0335v;
import androidx.lifecycle.EnumC0318m;
import androidx.lifecycle.EnumC0320n;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Objects;
import p059h2.AbstractC0906a;
import p059h2.AbstractC0908b;
import p059h2.AbstractC0915e0;
import p059h2.InterfaceC0916f;
import p075j2.AbstractC1118a;
import p084k3.AbstractC1195a;
import p084k3.C1196b;
import p084k3.C1197c;
import p126q.C1674u;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class FragmentActivity extends ComponentActivity implements InterfaceC0916f {
    static final String FRAGMENTS_TAG = "android:support:fragments";
    boolean mCreated;
    boolean mResumed;
    final C0288v mFragments = new C0288v(new C0285t(this));
    final C0335v mFragmentLifecycleRegistry = new C0335v(this);
    boolean mStopped = true;

    public FragmentActivity() {
        getSavedStateRegistry().m3597c(FRAGMENTS_TAG, new C0281r(this));
        addOnContextAvailableListener(new C0283s(this));
    }

    /* renamed from: c */
    public static boolean m895c(AbstractC0258f0 abstractC0258f0) {
        boolean zM895c = false;
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : abstractC0258f0.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                C0285t c0285t = abstractComponentCallbacksC0279q.f1682u;
                if ((c0285t == null ? null : c0285t.f1706o) != null) {
                    zM895c |= m895c(abstractComponentCallbacksC0279q.m993c());
                }
                C0278p0 c0278p0 = abstractComponentCallbacksC0279q.f1660O;
                EnumC0320n enumC0320n = EnumC0320n.f1774f;
                if (c0278p0 != null) {
                    c0278p0.m991b();
                    if (c0278p0.f1643d.f1794c.compareTo(enumC0320n) >= 0) {
                        abstractComponentCallbacksC0279q.f1660O.f1643d.m1047g();
                        zM895c = true;
                    }
                }
                if (abstractComponentCallbacksC0279q.f1659N.f1794c.compareTo(enumC0320n) >= 0) {
                    abstractComponentCallbacksC0279q.f1659N.m1047g();
                    zM895c = true;
                }
            }
        }
        return zM895c;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f1712a.f1705n.f1541f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str2 = str + "  ";
        printWriter.print(str2);
        printWriter.print("mCreated=");
        printWriter.print(this.mCreated);
        printWriter.print(" mResumed=");
        printWriter.print(this.mResumed);
        printWriter.print(" mStopped=");
        printWriter.print(this.mStopped);
        if (getApplication() != null) {
            C0241u c0241u = new C0241u(getViewModelStore(), C1196b.f6141e);
            String canonicalName = C1196b.class.getCanonicalName();
            if (canonicalName == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            C1674u c1674u = ((C1196b) c0241u.m883u(C1196b.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName))).f6142d;
            if (c1674u.f7237e > 0) {
                printWriter.print(str2);
                printWriter.println("Loaders:");
                if (c1674u.f7237e > 0) {
                    if (c1674u.f7236d[0] != null) {
                        throw new ClassCastException();
                    }
                    printWriter.print(str2);
                    printWriter.print("  #");
                    printWriter.print(c1674u.f7235c[0]);
                    printWriter.print(": ");
                    throw null;
                }
            }
        }
        this.mFragments.f1712a.f1705n.m942q(str, fileDescriptor, printWriter, strArr);
    }

    public AbstractC0258f0 getSupportFragmentManager() {
        return this.mFragments.f1712a.f1705n;
    }

    @Deprecated
    public AbstractC1195a getSupportLoaderManager() {
        return new C1197c(this, getViewModelStore());
    }

    public void markFragmentsCreated() {
        while (m895c(getSupportFragmentManager())) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i7, int i8, Intent intent) {
        this.mFragments.m1010a();
        super.onActivityResult(i7, i8, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mFragments.m1010a();
        super.onConfigurationChanged(configuration);
        this.mFragments.f1712a.f1705n.m933h();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_CREATE);
        C0260g0 c0260g0 = this.mFragments.f1712a.f1705n;
        c0260g0.f1560y = false;
        c0260g0.f1561z = false;
        c0260g0.f1534F.f1584i = false;
        c0260g0.m941p(1);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i7, Menu menu) {
        if (i7 != 0) {
            super.onCreatePanelMenu(i7, menu);
            return true;
        }
        super.onCreatePanelMenu(i7, menu);
        C0288v c0288v = this.mFragments;
        getMenuInflater();
        c0288v.f1712a.f1705n.m935j();
        return true;
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f1712a.f1705n.m936k();
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_DESTROY);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onLowMemory() {
        super.onLowMemory();
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.mFragments.f1712a.f1705n.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m998r();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i7, MenuItem menuItem) {
        if (super.onMenuItemSelected(i7, menuItem)) {
            return true;
        }
        if (i7 == 0) {
            return this.mFragments.f1712a.f1705n.m937l();
        }
        if (i7 != 6) {
            return false;
        }
        return this.mFragments.f1712a.f1705n.m934i();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onMultiWindowModeChanged(boolean z6) {
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.mFragments.f1712a.f1705n.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m999s();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onNewIntent(@SuppressLint({"UnknownNullness"}) Intent intent) {
        this.mFragments.m1010a();
        super.onNewIntent(intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i7, Menu menu) {
        if (i7 == 0) {
            this.mFragments.f1712a.f1705n.m938m();
        }
        super.onPanelClosed(i7, menu);
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f1712a.f1705n.m941p(5);
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_PAUSE);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onPictureInPictureModeChanged(boolean z6) {
        for (AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q : this.mFragments.f1712a.f1705n.f1538c.m850D()) {
            if (abstractComponentCallbacksC0279q != null) {
                abstractComponentCallbacksC0279q.m1000t();
            }
        }
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Deprecated
    public boolean onPrepareOptionsPanel(View view, Menu menu) {
        super.onPreparePanel(0, view, menu);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i7, View view, Menu menu) {
        if (i7 == 0) {
            return onPrepareOptionsPanel(view, menu) | this.mFragments.f1712a.f1705n.m940o();
        }
        super.onPreparePanel(i7, view, menu);
        return true;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i7, String[] strArr, int[] iArr) {
        this.mFragments.m1010a();
        super.onRequestPermissionsResult(i7, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m1010a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f1712a.f1705n.m945t(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_RESUME);
        C0260g0 c0260g0 = this.mFragments.f1712a.f1705n;
        c0260g0.f1560y = false;
        c0260g0.f1561z = false;
        c0260g0.f1534F.f1584i = false;
        c0260g0.m941p(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m1010a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            C0260g0 c0260g0 = this.mFragments.f1712a.f1705n;
            c0260g0.f1560y = false;
            c0260g0.f1561z = false;
            c0260g0.f1534F.f1584i = false;
            c0260g0.m941p(4);
        }
        this.mFragments.f1712a.f1705n.m945t(true);
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_START);
        C0260g0 c0260g02 = this.mFragments.f1712a.f1705n;
        c0260g02.f1560y = false;
        c0260g02.f1561z = false;
        c0260g02.f1534F.f1584i = false;
        c0260g02.m941p(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m1010a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        C0260g0 c0260g0 = this.mFragments.f1712a.f1705n;
        c0260g0.f1561z = true;
        c0260g0.f1534F.f1584i = true;
        c0260g0.m941p(4);
        this.mFragmentLifecycleRegistry.m1045e(EnumC0318m.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC0915e0 abstractC0915e0) {
        AbstractC0908b.m2582c(this, null);
    }

    public void setExitSharedElementCallback(AbstractC0915e0 abstractC0915e0) {
        AbstractC0908b.m2583d(this, null);
    }

    public void startActivityFromFragment(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, @SuppressLint({"UnknownNullness"}) Intent intent, int i7, Bundle bundle) throws Exception {
        if (i7 == -1) {
            AbstractC0906a.m2571b(this, intent, -1, bundle);
            return;
        }
        if (abstractComponentCallbacksC0279q.f1682u == null) {
            throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0279q + " not attached to Activity");
        }
        AbstractC0258f0 abstractC0258f0M996f = abstractComponentCallbacksC0279q.m996f();
        if (abstractC0258f0M996f.f1555t == null) {
            C0285t c0285t = abstractC0258f0M996f.f1549n;
            if (i7 == -1) {
                AbstractC1118a.m2972b(c0285t.f1703l, intent, bundle);
                return;
            } else {
                c0285t.getClass();
                throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
            }
        }
        abstractC0258f0M996f.f1558w.addLast(new C0252c0(abstractComponentCallbacksC0279q.f1668g, i7));
        if (intent != null && bundle != null) {
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        abstractC0258f0M996f.f1555t.m171a(intent);
    }

    @Deprecated
    public void startIntentSenderFromFragment(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, @SuppressLint({"UnknownNullness"}) IntentSender intentSender, int i7, Intent intent, int i8, int i9, int i10, Bundle bundle) throws Exception {
        if (i7 == -1) {
            AbstractC0906a.m2572c(this, intentSender, i7, intent, i8, i9, i10, bundle);
            return;
        }
        if (abstractComponentCallbacksC0279q.f1682u == null) {
            throw new IllegalStateException("Fragment " + abstractComponentCallbacksC0279q + " not attached to Activity");
        }
        if (AbstractC0258f0.m910z(2)) {
            abstractComponentCallbacksC0279q.toString();
            Objects.toString(intentSender);
            Objects.toString(intent);
            Objects.toString(bundle);
        }
        AbstractC0258f0 abstractC0258f0M996f = abstractComponentCallbacksC0279q.m996f();
        if (abstractC0258f0M996f.f1556u == null) {
            C0285t c0285t = abstractC0258f0M996f.f1549n;
            if (i7 == -1) {
                AbstractC0906a.m2572c(c0285t.f1702k, intentSender, i7, intent, i8, i9, i10, bundle);
                return;
            } else {
                c0285t.getClass();
                throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
            }
        }
        if (bundle != null) {
            if (intent == null) {
                intent = new Intent();
                intent.putExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", true);
            }
            if (AbstractC0258f0.m910z(2)) {
                bundle.toString();
                intent.toString();
                Objects.toString(abstractComponentCallbacksC0279q);
            }
            intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundle);
        }
        AbstractC2326h.m5099e("intentSender", intentSender);
        C0088j c0088j = new C0088j(intentSender, intent, i8, i9);
        abstractC0258f0M996f.f1558w.addLast(new C0252c0(abstractComponentCallbacksC0279q.f1668g, i7));
        if (AbstractC0258f0.m910z(2)) {
            abstractComponentCallbacksC0279q.toString();
        }
        abstractC0258f0M996f.f1556u.m171a(c0088j);
    }

    public void supportFinishAfterTransition() {
        AbstractC0908b.m2580a(this);
    }

    public void supportPostponeEnterTransition() {
        AbstractC0908b.m2581b(this);
    }

    public void supportStartPostponedEnterTransition() {
        AbstractC0908b.m2584e(this);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    public void startActivityFromFragment(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q, @SuppressLint({"UnknownNullness"}) Intent intent, int i7) throws Exception {
        startActivityFromFragment(abstractComponentCallbacksC0279q, intent, i7, (Bundle) null);
    }

    @Deprecated
    public void onAttachFragment(AbstractComponentCallbacksC0279q abstractComponentCallbacksC0279q) {
    }

    @Override // p059h2.InterfaceC0916f
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i7) {
    }
}
