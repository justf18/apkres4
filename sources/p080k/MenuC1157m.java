package p080k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p075j2.AbstractC1119b;
import p151t2.AbstractC1866b1;
import p151t2.AbstractC1870c1;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.m */
/* loaded from: classes.dex */
public class MenuC1157m implements Menu {

    /* renamed from: y */
    public static final int[] f5997y = {1, 4, 5, 3, 2, 0};

    /* renamed from: a */
    public final Context f5998a;

    /* renamed from: b */
    public final Resources f5999b;

    /* renamed from: c */
    public boolean f6000c;

    /* renamed from: d */
    public final boolean f6001d;

    /* renamed from: e */
    public InterfaceC1155k f6002e;

    /* renamed from: f */
    public final ArrayList f6003f;

    /* renamed from: g */
    public final ArrayList f6004g;

    /* renamed from: h */
    public boolean f6005h;

    /* renamed from: i */
    public final ArrayList f6006i;

    /* renamed from: j */
    public final ArrayList f6007j;

    /* renamed from: k */
    public boolean f6008k;

    /* renamed from: m */
    public CharSequence f6010m;

    /* renamed from: n */
    public Drawable f6011n;

    /* renamed from: o */
    public View f6012o;

    /* renamed from: v */
    public C1159o f6019v;

    /* renamed from: x */
    public boolean f6021x;

    /* renamed from: l */
    public int f6009l = 0;

    /* renamed from: p */
    public boolean f6013p = false;

    /* renamed from: q */
    public boolean f6014q = false;

    /* renamed from: r */
    public boolean f6015r = false;

    /* renamed from: s */
    public boolean f6016s = false;

    /* renamed from: t */
    public final ArrayList f6017t = new ArrayList();

    /* renamed from: u */
    public final CopyOnWriteArrayList f6018u = new CopyOnWriteArrayList();

    /* renamed from: w */
    public boolean f6020w = false;

    public MenuC1157m(Context context) {
        boolean zM4219b;
        boolean z6 = false;
        this.f5998a = context;
        Resources resources = context.getResources();
        this.f5999b = resources;
        this.f6003f = new ArrayList();
        this.f6004g = new ArrayList();
        this.f6005h = true;
        this.f6006i = new ArrayList();
        this.f6007j = new ArrayList();
        this.f6008k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = AbstractC1870c1.f7800a;
            if (Build.VERSION.SDK_INT >= 28) {
                zM4219b = AbstractC1866b1.m4219b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zM4219b = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zM4219b) {
                z6 = true;
            }
        }
        this.f6001d = z6;
    }

    /* renamed from: a */
    public C1159o mo3026a(int i7, int i8, int i9, CharSequence charSequence) {
        int i10;
        int i11 = ((-65536) & i9) >> 16;
        if (i11 < 0 || i11 >= 6) {
            throw new IllegalArgumentException("order does not contain a valid category.");
        }
        int i12 = (f5997y[i11] << 16) | (65535 & i9);
        C1159o c1159o = new C1159o(this, i7, i8, i9, i12, charSequence, this.f6009l);
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size() - 1;
        while (true) {
            if (size < 0) {
                i10 = 0;
                break;
            }
            if (((C1159o) arrayList.get(size)).f6031d <= i12) {
                i10 = size + 1;
                break;
            }
            size--;
        }
        arrayList.add(i10, c1159o);
        mo3033p(true);
        return c1159o;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return mo3026a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i7, int i8, int i9, ComponentName componentName, Intent[] intentArr, Intent intent, int i10, MenuItem[] menuItemArr) {
        int i11;
        PackageManager packageManager = this.f5998a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i10 & 1) == 0) {
            removeGroup(i7);
        }
        for (int i12 = 0; i12 < size; i12++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i12);
            int i13 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i13 < 0 ? intent : intentArr[i13]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            C1159o c1159oMo3026a = mo3026a(i7, i8, i9, resolveInfo.loadLabel(packageManager));
            c1159oMo3026a.setIcon(resolveInfo.loadIcon(packageManager));
            c1159oMo3026a.f6034g = intent2;
            if (menuItemArr != null && (i11 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i11] = c1159oMo3026a;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    /* renamed from: b */
    public final void m3027b(InterfaceC1170z interfaceC1170z, Context context) {
        this.f6018u.add(new WeakReference(interfaceC1170z));
        interfaceC1170z.mo3023k(context, this);
        this.f6008k = true;
    }

    /* renamed from: c */
    public final void m3028c(boolean z6) {
        if (this.f6016s) {
            return;
        }
        this.f6016s = true;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
            if (interfaceC1170z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1170z.mo2995a(this, z6);
            }
        }
        this.f6016s = false;
    }

    @Override // android.view.Menu
    public final void clear() {
        C1159o c1159o = this.f6019v;
        if (c1159o != null) {
            mo3010d(c1159o);
        }
        this.f6003f.clear();
        mo3033p(true);
    }

    public final void clearHeader() {
        this.f6011n = null;
        this.f6010m = null;
        this.f6012o = null;
        mo3033p(false);
    }

    @Override // android.view.Menu
    public final void close() {
        m3028c(true);
    }

    /* renamed from: d */
    public boolean mo3010d(C1159o c1159o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        boolean zMo3022f = false;
        if (!copyOnWriteArrayList.isEmpty() && this.f6019v == c1159o) {
            m3042y();
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
                if (interfaceC1170z == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo3022f = interfaceC1170z.mo3022f(c1159o);
                    if (zMo3022f) {
                        break;
                    }
                }
            }
            m3041x();
            if (zMo3022f) {
                this.f6019v = null;
            }
        }
        return zMo3022f;
    }

    /* renamed from: e */
    public boolean mo3011e(MenuC1157m menuC1157m, MenuItem menuItem) {
        InterfaceC1155k interfaceC1155k = this.f6002e;
        return interfaceC1155k != null && interfaceC1155k.mo83k(menuC1157m, menuItem);
    }

    /* renamed from: f */
    public boolean mo3012f(C1159o c1159o) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        boolean zMo3021c = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        m3042y();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
            if (interfaceC1170z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                zMo3021c = interfaceC1170z.mo3021c(c1159o);
                if (zMo3021c) {
                    break;
                }
            }
        }
        m3041x();
        if (zMo3021c) {
            this.f6019v = c1159o;
        }
        return zMo3021c;
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i7) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C1159o c1159o = (C1159o) arrayList.get(i8);
            if (c1159o.f6028a == i7) {
                return c1159o;
            }
            if (c1159o.hasSubMenu() && (menuItemFindItem = c1159o.f6042o.findItem(i7)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    /* renamed from: g */
    public final C1159o m3029g(int i7, KeyEvent keyEvent) {
        ArrayList arrayList = this.f6017t;
        arrayList.clear();
        m3030h(arrayList, i7, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (C1159o) arrayList.get(0);
        }
        boolean zMo3016n = mo3016n();
        for (int i8 = 0; i8 < size; i8++) {
            C1159o c1159o = (C1159o) arrayList.get(i8);
            char c7 = zMo3016n ? c1159o.f6037j : c1159o.f6035h;
            char[] cArr = keyData.meta;
            if ((c7 == cArr[0] && (metaState & 2) == 0) || ((c7 == cArr[2] && (metaState & 2) != 0) || (zMo3016n && c7 == '\b' && i7 == 67))) {
                return c1159o;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i7) {
        return (MenuItem) this.f6003f.get(i7);
    }

    /* renamed from: h */
    public final void m3030h(List list, int i7, KeyEvent keyEvent) {
        boolean zMo3016n = mo3016n();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i7 == 67) {
            ArrayList arrayList = this.f6003f;
            int size = arrayList.size();
            for (int i8 = 0; i8 < size; i8++) {
                C1159o c1159o = (C1159o) arrayList.get(i8);
                if (c1159o.hasSubMenu()) {
                    c1159o.f6042o.m3030h(list, i7, keyEvent);
                }
                char c7 = zMo3016n ? c1159o.f6037j : c1159o.f6035h;
                if ((modifiers & 69647) == ((zMo3016n ? c1159o.f6038k : c1159o.f6036i) & 69647) && c7 != 0) {
                    char[] cArr = keyData.meta;
                    if ((c7 == cArr[0] || c7 == cArr[2] || (zMo3016n && c7 == '\b' && i7 == 67)) && c1159o.isEnabled()) {
                        list.add(c1159o);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.f6021x) {
            return true;
        }
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        for (int i7 = 0; i7 < size; i7++) {
            if (((C1159o) arrayList.get(i7)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public final void m3031i() {
        ArrayList arrayListM3032l = m3032l();
        if (this.f6008k) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
            Iterator it = copyOnWriteArrayList.iterator();
            boolean zMo3000l = false;
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
                if (interfaceC1170z == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zMo3000l |= interfaceC1170z.mo3000l();
                }
            }
            ArrayList arrayList = this.f6006i;
            ArrayList arrayList2 = this.f6007j;
            if (zMo3000l) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM3032l.size();
                for (int i7 = 0; i7 < size; i7++) {
                    C1159o c1159o = (C1159o) arrayListM3032l.get(i7);
                    if ((c1159o.f6051x & 32) == 32) {
                        arrayList.add(c1159o);
                    } else {
                        arrayList2.add(c1159o);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m3032l());
            }
            this.f6008k = false;
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i7, KeyEvent keyEvent) {
        return m3029g(i7, keyEvent) != null;
    }

    /* renamed from: j */
    public String mo3013j() {
        return "android:menu:actionviewstates";
    }

    /* renamed from: l */
    public final ArrayList m3032l() {
        boolean z6 = this.f6005h;
        ArrayList arrayList = this.f6004g;
        if (!z6) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f6003f;
        int size = arrayList2.size();
        for (int i7 = 0; i7 < size; i7++) {
            C1159o c1159o = (C1159o) arrayList2.get(i7);
            if (c1159o.isVisible()) {
                arrayList.add(c1159o);
            }
        }
        this.f6005h = false;
        this.f6008k = true;
        return arrayList;
    }

    /* renamed from: m */
    public boolean mo3015m() {
        return this.f6020w;
    }

    /* renamed from: n */
    public boolean mo3016n() {
        return this.f6000c;
    }

    /* renamed from: o */
    public boolean mo3017o() {
        return this.f6001d;
    }

    /* renamed from: p */
    public void mo3033p(boolean z6) {
        if (this.f6013p) {
            this.f6014q = true;
            if (z6) {
                this.f6015r = true;
                return;
            }
            return;
        }
        if (z6) {
            this.f6005h = true;
            this.f6008k = true;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        m3042y();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
            if (interfaceC1170z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                interfaceC1170z.mo2999j(z6);
            }
        }
        m3041x();
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i7, int i8) {
        return m3034q(findItem(i7), null, i8);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i7, KeyEvent keyEvent, int i8) {
        C1159o c1159oM3029g = m3029g(i7, keyEvent);
        boolean zM3034q = c1159oM3029g != null ? m3034q(c1159oM3029g, null, i8) : false;
        if ((i8 & 2) != 0) {
            m3028c(true);
        }
        return zM3034q;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m3034q(android.view.MenuItem r7, p080k.InterfaceC1170z r8, int r9) {
        /*
            r6 = this;
            k.o r7 = (p080k.C1159o) r7
            r0 = 0
            if (r7 == 0) goto Ld1
            boolean r1 = r7.isEnabled()
            if (r1 != 0) goto Ld
            goto Ld1
        Ld:
            k.m r1 = r7.f6041n
            android.view.MenuItem$OnMenuItemClickListener r2 = r7.f6043p
            r3 = 1
            if (r2 == 0) goto L1c
            boolean r2 = r2.onMenuItemClick(r7)
            if (r2 == 0) goto L1c
        L1a:
            r1 = r3
            goto L3d
        L1c:
            boolean r2 = r1.mo3011e(r1, r7)
            if (r2 == 0) goto L23
            goto L1a
        L23:
            android.content.Intent r2 = r7.f6034g
            if (r2 == 0) goto L2d
            android.content.Context r1 = r1.f5998a     // Catch: android.content.ActivityNotFoundException -> L2d
            r1.startActivity(r2)     // Catch: android.content.ActivityNotFoundException -> L2d
            goto L1a
        L2d:
            t2.d r1 = r7.f6025A
            if (r1 == 0) goto L3c
            k.p r1 = (p080k.ActionProviderVisibilityListenerC1160p) r1
            android.view.ActionProvider r1 = r1.f6054b
            boolean r1 = r1.onPerformDefaultAction()
            if (r1 == 0) goto L3c
            goto L1a
        L3c:
            r1 = r0
        L3d:
            t2.d r2 = r7.f6025A
            if (r2 == 0) goto L4e
            r4 = r2
            k.p r4 = (p080k.ActionProviderVisibilityListenerC1160p) r4
            android.view.ActionProvider r4 = r4.f6054b
            boolean r4 = r4.hasSubMenu()
            if (r4 == 0) goto L4e
            r4 = r3
            goto L4f
        L4e:
            r4 = r0
        L4f:
            boolean r5 = r7.m3045e()
            if (r5 == 0) goto L61
            boolean r7 = r7.expandActionView()
            r1 = r1 | r7
            if (r1 == 0) goto Ld0
            r6.m3028c(r3)
            goto Ld0
        L61:
            boolean r5 = r7.hasSubMenu()
            if (r5 != 0) goto L72
            if (r4 == 0) goto L6a
            goto L72
        L6a:
            r7 = r9 & 1
            if (r7 != 0) goto Ld0
            r6.m3028c(r3)
            goto Ld0
        L72:
            r9 = r9 & 4
            if (r9 != 0) goto L79
            r6.m3028c(r0)
        L79:
            boolean r9 = r7.hasSubMenu()
            if (r9 != 0) goto L8d
            k.f0 r9 = new k.f0
            android.content.Context r5 = r6.f5998a
            r9.<init>(r5, r6, r7)
            r7.f6042o = r9
            java.lang.CharSequence r5 = r7.f6032e
            r9.setHeaderTitle(r5)
        L8d:
            k.f0 r7 = r7.f6042o
            if (r4 == 0) goto L98
            k.p r2 = (p080k.ActionProviderVisibilityListenerC1160p) r2
            android.view.ActionProvider r9 = r2.f6054b
            r9.onPrepareSubMenu(r7)
        L98:
            java.util.concurrent.CopyOnWriteArrayList r9 = r6.f6018u
            boolean r2 = r9.isEmpty()
            if (r2 == 0) goto La1
            goto Lca
        La1:
            if (r8 == 0) goto La7
            boolean r0 = r8.mo2996d(r7)
        La7:
            java.util.Iterator r8 = r9.iterator()
        Lab:
            boolean r2 = r8.hasNext()
            if (r2 == 0) goto Lca
            java.lang.Object r2 = r8.next()
            java.lang.ref.WeakReference r2 = (java.lang.ref.WeakReference) r2
            java.lang.Object r4 = r2.get()
            k.z r4 = (p080k.InterfaceC1170z) r4
            if (r4 != 0) goto Lc3
            r9.remove(r2)
            goto Lab
        Lc3:
            if (r0 != 0) goto Lab
            boolean r0 = r4.mo2996d(r7)
            goto Lab
        Lca:
            r1 = r1 | r0
            if (r1 != 0) goto Ld0
            r6.m3028c(r3)
        Ld0:
            return r1
        Ld1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p080k.MenuC1157m.m3034q(android.view.MenuItem, k.z, int):boolean");
    }

    /* renamed from: r */
    public final void m3035r(InterfaceC1170z interfaceC1170z) {
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1170z interfaceC1170z2 = (InterfaceC1170z) weakReference.get();
            if (interfaceC1170z2 == null || interfaceC1170z2 == interfaceC1170z) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void removeGroup(int i7) {
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        int i8 = 0;
        int i9 = 0;
        while (true) {
            if (i9 >= size) {
                i9 = -1;
                break;
            } else if (((C1159o) arrayList.get(i9)).f6029b == i7) {
                break;
            } else {
                i9++;
            }
        }
        if (i9 >= 0) {
            int size2 = arrayList.size() - i9;
            while (true) {
                int i10 = i8 + 1;
                if (i8 >= size2 || ((C1159o) arrayList.get(i9)).f6029b != i7) {
                    break;
                }
                if (i9 >= 0 && i9 < arrayList.size()) {
                    arrayList.remove(i9);
                }
                i8 = i10;
            }
            mo3033p(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i7) {
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        int i8 = 0;
        while (true) {
            if (i8 >= size) {
                i8 = -1;
                break;
            } else if (((C1159o) arrayList.get(i8)).f6028a == i7) {
                break;
            } else {
                i8++;
            }
        }
        if (i8 < 0 || i8 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i8);
        mo3033p(true);
    }

    /* renamed from: s */
    public final void m3036s(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(mo3013j());
        int size = this.f6003f.size();
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = getItem(i7);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1150f0) item.getSubMenu()).m3036s(bundle);
            }
        }
        int i8 = bundle.getInt("android:menu:expandedactionview");
        if (i8 <= 0 || (menuItemFindItem = findItem(i8)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i7, boolean z6, boolean z7) {
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C1159o c1159o = (C1159o) arrayList.get(i8);
            if (c1159o.f6029b == i7) {
                c1159o.m3046f(z7);
                c1159o.setCheckable(z6);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z6) {
        this.f6020w = z6;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i7, boolean z6) {
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        for (int i8 = 0; i8 < size; i8++) {
            C1159o c1159o = (C1159o) arrayList.get(i8);
            if (c1159o.f6029b == i7) {
                c1159o.setEnabled(z6);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i7, boolean z6) {
        ArrayList arrayList = this.f6003f;
        int size = arrayList.size();
        boolean z7 = false;
        for (int i8 = 0; i8 < size; i8++) {
            C1159o c1159o = (C1159o) arrayList.get(i8);
            if (c1159o.f6029b == i7) {
                int i9 = c1159o.f6051x;
                int i10 = (i9 & (-9)) | (z6 ? 0 : 8);
                c1159o.f6051x = i10;
                if (i9 != i10) {
                    z7 = true;
                }
            }
        }
        if (z7) {
            mo3033p(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z6) {
        this.f6000c = z6;
        mo3033p(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f6003f.size();
    }

    /* renamed from: t */
    public final void m3037t(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            Iterator it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                WeakReference weakReference = (WeakReference) it.next();
                InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
                if (interfaceC1170z == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = interfaceC1170z.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        interfaceC1170z.mo2997g(parcelable);
                    }
                }
            }
        }
    }

    /* renamed from: u */
    public final void m3038u(Bundle bundle) {
        int size = this.f6003f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i7 = 0; i7 < size; i7++) {
            MenuItem item = getItem(i7);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((SubMenuC1150f0) item.getSubMenu()).m3038u(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(mo3013j(), sparseArray);
        }
    }

    /* renamed from: v */
    public final void m3039v(Bundle bundle) {
        Parcelable parcelableMo3001m;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f6018u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            WeakReference weakReference = (WeakReference) it.next();
            InterfaceC1170z interfaceC1170z = (InterfaceC1170z) weakReference.get();
            if (interfaceC1170z == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = interfaceC1170z.getId();
                if (id > 0 && (parcelableMo3001m = interfaceC1170z.mo3001m()) != null) {
                    sparseArray.put(id, parcelableMo3001m);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    /* renamed from: w */
    public final void m3040w(int i7, CharSequence charSequence, int i8, Drawable drawable, View view) {
        if (view != null) {
            this.f6012o = view;
            this.f6010m = null;
            this.f6011n = null;
        } else {
            if (i7 > 0) {
                this.f6010m = this.f5999b.getText(i7);
            } else if (charSequence != null) {
                this.f6010m = charSequence;
            }
            if (i8 > 0) {
                this.f6011n = AbstractC1119b.m2974b(this.f5998a, i8);
            } else if (drawable != null) {
                this.f6011n = drawable;
            }
            this.f6012o = null;
        }
        mo3033p(false);
    }

    /* renamed from: x */
    public final void m3041x() {
        this.f6013p = false;
        if (this.f6014q) {
            this.f6014q = false;
            mo3033p(this.f6015r);
        }
    }

    /* renamed from: y */
    public final void m3042y() {
        if (this.f6013p) {
            return;
        }
        this.f6013p = true;
        this.f6014q = false;
        this.f6015r = false;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7) {
        return mo3026a(0, 0, 0, this.f5999b.getString(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7) {
        return addSubMenu(0, 0, 0, this.f5999b.getString(i7));
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i8, int i9, CharSequence charSequence) {
        return mo3026a(i7, i8, i9, charSequence);
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i7, int i8, int i9, CharSequence charSequence) {
        C1159o c1159oMo3026a = mo3026a(i7, i8, i9, charSequence);
        SubMenuC1150f0 subMenuC1150f0 = new SubMenuC1150f0(this.f5998a, this, c1159oMo3026a);
        c1159oMo3026a.f6042o = subMenuC1150f0;
        subMenuC1150f0.setHeaderTitle(c1159oMo3026a.f6032e);
        return subMenuC1150f0;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i8, int i9, int i10) {
        return mo3026a(i7, i8, i9, this.f5999b.getString(i10));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i8, int i9, int i10) {
        return addSubMenu(i7, i8, i9, this.f5999b.getString(i10));
    }

    /* renamed from: k */
    public MenuC1157m mo3014k() {
        return this;
    }
}
