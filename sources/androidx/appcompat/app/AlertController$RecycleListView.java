package androidx.appcompat.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.ListView;
import p032e.AbstractC0735a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class AlertController$RecycleListView extends ListView {

    /* renamed from: c */
    public final int f195c;

    /* renamed from: d */
    public final int f196d;

    public AlertController$RecycleListView(Context context) {
        this(context, null);
    }

    public void setHasDecor(boolean z6, boolean z7) {
        if (z7 && z6) {
            return;
        }
        setPadding(getPaddingLeft(), z6 ? getPaddingTop() : this.f195c, getPaddingRight(), z7 ? getPaddingBottom() : this.f196d);
    }

    public AlertController$RecycleListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC0735a.f4732v);
        this.f196d = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, -1);
        this.f195c = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, -1);
    }
}
