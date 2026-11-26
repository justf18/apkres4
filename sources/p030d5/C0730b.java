package p030d5;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import androidx.activity.result.C0079a;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d5.b */
/* loaded from: classes.dex */
public final class C0730b extends View.BaseSavedState {
    public static final Parcelable.Creator<C0730b> CREATOR = new C0079a(13);

    /* renamed from: c */
    public float f4643c;

    /* renamed from: d */
    public float f4644d;

    /* renamed from: e */
    public ArrayList f4645e;

    /* renamed from: f */
    public float f4646f;

    /* renamed from: g */
    public boolean f4647g;

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i7) {
        super.writeToParcel(parcel, i7);
        parcel.writeFloat(this.f4643c);
        parcel.writeFloat(this.f4644d);
        parcel.writeList(this.f4645e);
        parcel.writeFloat(this.f4646f);
        parcel.writeBooleanArray(new boolean[]{this.f4647g});
    }
}
