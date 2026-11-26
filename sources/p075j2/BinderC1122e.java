package p075j2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.core.content.UnusedAppRestrictionsBackportService;
import p067i2.C1003a;
import p067i2.InterfaceC1004b;
import p067i2.InterfaceC1005c;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: j2.e */
/* loaded from: classes.dex */
public final class BinderC1122e extends Binder implements InterfaceC1005c {

    /* renamed from: c */
    public final /* synthetic */ UnusedAppRestrictionsBackportService f5873c;

    public BinderC1122e(UnusedAppRestrictionsBackportService unusedAppRestrictionsBackportService) {
        this.f5873c = unusedAppRestrictionsBackportService;
        attachInterface(this, InterfaceC1005c.f5614b);
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i8) {
        InterfaceC1004b interfaceC1004b;
        String str = InterfaceC1005c.f5614b;
        if (i7 >= 1 && i7 <= 16777215) {
            parcel.enforceInterface(str);
        }
        if (i7 == 1598968902) {
            parcel2.writeString(str);
            return true;
        }
        if (i7 != 1) {
            return super.onTransact(i7, parcel, parcel2, i8);
        }
        IBinder strongBinder = parcel.readStrongBinder();
        if (strongBinder == null) {
            interfaceC1004b = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC1004b.f5613a);
            if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1004b)) {
                C1003a c1003a = new C1003a();
                c1003a.f5612c = strongBinder;
                interfaceC1004b = c1003a;
            } else {
                interfaceC1004b = (InterfaceC1004b) iInterfaceQueryLocalInterface;
            }
        }
        if (interfaceC1004b == null) {
            return true;
        }
        this.f5873c.m762a();
        return true;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
