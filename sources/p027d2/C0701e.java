package p027d2;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Xml;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d2.e */
/* loaded from: classes.dex */
public final class C0701e {

    /* renamed from: a */
    public final int f4417a;

    /* renamed from: b */
    public final ArrayList f4418b = new ArrayList();

    /* renamed from: c */
    public final int f4419c;

    /* renamed from: d */
    public final C0710n f4420d;

    public C0701e(Context context, XmlResourceParser xmlResourceParser) throws Resources.NotFoundException {
        this.f4419c = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4604x);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                this.f4417a = typedArrayObtainStyledAttributes.getResourceId(index, this.f4417a);
            } else if (index == 1) {
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, this.f4419c);
                this.f4419c = resourceId;
                String resourceTypeName = context.getResources().getResourceTypeName(resourceId);
                context.getResources().getResourceName(resourceId);
                if ("layout".equals(resourceTypeName)) {
                    C0710n c0710n = new C0710n();
                    this.f4420d = c0710n;
                    c0710n.m2278e((ConstraintLayout) LayoutInflater.from(context).inflate(resourceId, (ViewGroup) null));
                }
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
