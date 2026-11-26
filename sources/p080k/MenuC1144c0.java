package p080k;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.compose.p008ui.platform.AbstractC0109b;
import p106n2.InterfaceMenuItemC1497a;
import p126q.C1673t;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: k.c0 */
/* loaded from: classes.dex */
public class MenuC1144c0 extends AbstractC0109b implements Menu {

    /* renamed from: c */
    public final MenuC1157m f5927c;

    public MenuC1144c0(Context context, MenuC1157m menuC1157m) {
        super(context);
        if (menuC1157m == null) {
            throw new IllegalArgumentException("Wrapped Object can not be null.");
        }
        this.f5927c = menuC1157m;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return m368h(this.f5927c.mo3026a(0, 0, 0, charSequence));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i7, int i8, int i9, ComponentName componentName, Intent[] intentArr, Intent intent, int i10, MenuItem[] menuItemArr) {
        MenuItem[] menuItemArr2 = menuItemArr != null ? new MenuItem[menuItemArr.length] : null;
        int iAddIntentOptions = this.f5927c.addIntentOptions(i7, i8, i9, componentName, intentArr, intent, i10, menuItemArr2);
        if (menuItemArr2 != null) {
            int length = menuItemArr2.length;
            for (int i11 = 0; i11 < length; i11++) {
                menuItemArr[i11] = m368h(menuItemArr2[i11]);
            }
        }
        return iAddIntentOptions;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return this.f5927c.addSubMenu(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final void clear() {
        C1673t c1673t = (C1673t) this.f729b;
        if (c1673t != null) {
            c1673t.clear();
        }
        this.f5927c.clear();
    }

    @Override // android.view.Menu
    public final void close() {
        this.f5927c.close();
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i7) {
        return m368h(this.f5927c.findItem(i7));
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i7) {
        return m368h(this.f5927c.getItem(i7));
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        return this.f5927c.hasVisibleItems();
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i7, KeyEvent keyEvent) {
        return this.f5927c.isShortcutKey(i7, keyEvent);
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i7, int i8) {
        return this.f5927c.performIdentifierAction(i7, i8);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i7, KeyEvent keyEvent, int i8) {
        return this.f5927c.performShortcut(i7, keyEvent, i8);
    }

    @Override // android.view.Menu
    public final void removeGroup(int i7) {
        if (((C1673t) this.f729b) != null) {
            int i8 = 0;
            while (true) {
                C1673t c1673t = (C1673t) this.f729b;
                if (i8 >= c1673t.f7234e) {
                    break;
                }
                if (((InterfaceMenuItemC1497a) c1673t.m3937f(i8)).getGroupId() == i7) {
                    ((C1673t) this.f729b).m3938g(i8);
                    i8--;
                }
                i8++;
            }
        }
        this.f5927c.removeGroup(i7);
    }

    @Override // android.view.Menu
    public final void removeItem(int i7) {
        if (((C1673t) this.f729b) != null) {
            int i8 = 0;
            while (true) {
                C1673t c1673t = (C1673t) this.f729b;
                if (i8 >= c1673t.f7234e) {
                    break;
                }
                if (((InterfaceMenuItemC1497a) c1673t.m3937f(i8)).getItemId() == i7) {
                    ((C1673t) this.f729b).m3938g(i8);
                    break;
                }
                i8++;
            }
        }
        this.f5927c.removeItem(i7);
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i7, boolean z6, boolean z7) {
        this.f5927c.setGroupCheckable(i7, z6, z7);
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i7, boolean z6) {
        this.f5927c.setGroupEnabled(i7, z6);
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i7, boolean z6) {
        this.f5927c.setGroupVisible(i7, z6);
    }

    @Override // android.view.Menu
    public final void setQwertyMode(boolean z6) {
        this.f5927c.setQwertyMode(z6);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f5927c.size();
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7) {
        return this.f5927c.addSubMenu(i7);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7) {
        return m368h(this.f5927c.add(i7));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i8, int i9, CharSequence charSequence) {
        return this.f5927c.addSubMenu(i7, i8, i9, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i8, int i9, CharSequence charSequence) {
        return m368h(this.f5927c.mo3026a(i7, i8, i9, charSequence));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i7, int i8, int i9, int i10) {
        return this.f5927c.addSubMenu(i7, i8, i9, i10);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i7, int i8, int i9, int i10) {
        return m368h(this.f5927c.add(i7, i8, i9, i10));
    }
}
