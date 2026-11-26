package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.sekolah.cbt.R;
import p070i5.AbstractC1018a;
import p121p1.AbstractC1593j;
import p173w3.AbstractC2085a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i7) throws Resources.NotFoundException {
        super.setTextAppearance(context, i7);
        if (AbstractC1593j.m3769d0(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i7, AbstractC2085a.f8240J);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iM3794x = -1;
            for (int i8 = 0; i8 < 2 && iM3794x < 0; i8++) {
                iM3794x = AbstractC1593j.m3794x(context2, typedArrayObtainStyledAttributes, iArr[i8], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iM3794x >= 0) {
                setLineHeight(iM3794x);
            }
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextView(Context context, AttributeSet attributeSet, int i7) throws Resources.NotFoundException {
        super(AbstractC1018a.m2840a(context, attributeSet, i7, 0), attributeSet, i7);
        Context context2 = getContext();
        if (AbstractC1593j.m3769d0(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = AbstractC2085a.f8241K;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i7, 0);
            int[] iArr2 = {1, 2};
            int iM3794x = -1;
            for (int i8 = 0; i8 < 2 && iM3794x < 0; i8++) {
                iM3794x = AbstractC1593j.m3794x(context2, typedArrayObtainStyledAttributes, iArr2[i8], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iM3794x != -1) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i7, 0);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, AbstractC2085a.f8240J);
                Context context3 = getContext();
                int[] iArr3 = {1, 2};
                int iM3794x2 = -1;
                for (int i9 = 0; i9 < 2 && iM3794x2 < 0; i9++) {
                    iM3794x2 = AbstractC1593j.m3794x(context3, typedArrayObtainStyledAttributes3, iArr3[i9], -1);
                }
                typedArrayObtainStyledAttributes3.recycle();
                if (iM3794x2 >= 0) {
                    setLineHeight(iM3794x2);
                }
            }
        }
    }
}
