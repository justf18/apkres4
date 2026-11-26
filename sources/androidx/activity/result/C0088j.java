package androidx.activity.result;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: androidx.activity.result.j */
/* loaded from: classes.dex */
public final class C0088j implements Parcelable {
    public static final Parcelable.Creator<C0088j> CREATOR = new C0079a(1);

    /* renamed from: c */
    public final IntentSender f176c;

    /* renamed from: d */
    public final Intent f177d;

    /* renamed from: e */
    public final int f178e;

    /* renamed from: f */
    public final int f179f;

    public C0088j(IntentSender intentSender, Intent intent, int i7, int i8) {
        this.f176c = intentSender;
        this.f177d = intent;
        this.f178e = i7;
        this.f179f = i8;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        AbstractC2326h.m5099e("dest", parcel);
        parcel.writeParcelable(this.f176c, i7);
        parcel.writeParcelable(this.f177d, i7);
        parcel.writeInt(this.f178e);
        parcel.writeInt(this.f179f);
    }
}
