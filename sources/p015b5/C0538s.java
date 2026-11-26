package p015b5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import p006a5.C0050a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: b5.s */
/* loaded from: classes.dex */
public final class C0538s extends AbstractC0544y {

    /* renamed from: c */
    public final /* synthetic */ ArrayList f2985c;

    /* renamed from: d */
    public final /* synthetic */ Matrix f2986d;

    public C0538s(ArrayList arrayList, Matrix matrix) {
        this.f2985c = arrayList;
        this.f2986d = matrix;
    }

    @Override // p015b5.AbstractC0544y
    /* renamed from: a */
    public final void mo1780a(Matrix matrix, C0050a c0050a, int i7, Canvas canvas) {
        ArrayList arrayList = this.f2985c;
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((AbstractC0544y) obj).mo1780a(this.f2986d, c0050a, i7, canvas);
        }
    }
}
