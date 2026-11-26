package p062h5;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import p004a3.AbstractC0046c;
import p004a3.C0045b;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.z */
/* loaded from: classes.dex */
public final class C0966z extends AbstractC0046c {
    public static final Parcelable.Creator<C0966z> CREATOR = new C0045b(9);

    /* renamed from: e */
    public CharSequence f5513e;

    /* renamed from: f */
    public boolean f5514f;

    public C0966z(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.f5513e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        this.f5514f = parcel.readInt() == 1;
    }

    public final String toString() {
        return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f5513e) + "}";
    }

    @Override // p004a3.AbstractC0046c, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        TextUtils.writeToParcel(this.f5513e, parcel, i7);
        parcel.writeInt(this.f5514f ? 1 : 0);
    }
}
