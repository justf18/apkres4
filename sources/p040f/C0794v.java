package p040f;

import android.content.Context;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import androidx.compose.p008ui.platform.AbstractC0109b;
import androidx.emoji2.text.C0241u;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: f.v */
/* loaded from: classes.dex */
public final class C0794v extends AbstractC0109b {

    /* renamed from: c */
    public final /* synthetic */ int f4976c = 0;

    /* renamed from: d */
    public final /* synthetic */ LayoutInflaterFactory2C0798z f4977d;

    /* renamed from: e */
    public final Object f4978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0794v(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, C0241u c0241u) {
        super(layoutInflaterFactory2C0798z);
        this.f4977d = layoutInflaterFactory2C0798z;
        this.f4978e = c0241u;
    }

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: e */
    public final IntentFilter mo365e() {
        switch (this.f4976c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int mo367g() {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p040f.C0794v.mo367g():int");
    }

    @Override // androidx.compose.p008ui.platform.AbstractC0109b
    /* renamed from: k */
    public final void mo371k() throws IllegalAccessException, NoSuchFieldException, PackageManager.NameNotFoundException, SecurityException, IllegalArgumentException {
        switch (this.f4976c) {
            case 0:
                this.f4977d.m2410m(true, true);
                break;
            default:
                this.f4977d.m2410m(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0794v(LayoutInflaterFactory2C0798z layoutInflaterFactory2C0798z, Context context) {
        super(layoutInflaterFactory2C0798z);
        this.f4977d = layoutInflaterFactory2C0798z;
        this.f4978e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
