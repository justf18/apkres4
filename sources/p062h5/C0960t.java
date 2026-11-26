package p062h5;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;
import java.util.WeakHashMap;
import p090l2.AbstractC1351a;
import p098m2.AbstractC1428b;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: h5.t */
/* loaded from: classes.dex */
public final class C0960t extends ArrayAdapter {

    /* renamed from: c */
    public ColorStateList f5494c;

    /* renamed from: d */
    public ColorStateList f5495d;

    /* renamed from: e */
    public final /* synthetic */ MaterialAutoCompleteTextView f5496e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0960t(MaterialAutoCompleteTextView materialAutoCompleteTextView, Context context, int i7, String[] strArr) {
        super(context, i7, strArr);
        this.f5496e = materialAutoCompleteTextView;
        m2689a();
    }

    /* renamed from: a */
    public final void m2689a() {
        ColorStateList colorStateList;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f5496e;
        ColorStateList colorStateList2 = materialAutoCompleteTextView.f3856n;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f5495d = colorStateList;
        if (materialAutoCompleteTextView.f3855m != 0 && materialAutoCompleteTextView.f3856n != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{AbstractC1351a.m3327c(materialAutoCompleteTextView.f3856n.getColorForState(iArr3, 0), materialAutoCompleteTextView.f3855m), AbstractC1351a.m3327c(materialAutoCompleteTextView.f3856n.getColorForState(iArr2, 0), materialAutoCompleteTextView.f3855m), materialAutoCompleteTextView.f3855m});
        }
        this.f5494c = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i7, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f5496e;
            Drawable rippleDrawable = null;
            if (materialAutoCompleteTextView.getText().toString().contentEquals(textView.getText()) && materialAutoCompleteTextView.f3855m != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(materialAutoCompleteTextView.f3855m);
                if (this.f5495d != null) {
                    AbstractC1428b.m3424h(colorDrawable, this.f5494c);
                    rippleDrawable = new RippleDrawable(this.f5495d, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
            AbstractC1889h0.m4286q(textView, rippleDrawable);
        }
        return view2;
    }
}
