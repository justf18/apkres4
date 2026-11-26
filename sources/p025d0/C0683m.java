package p025d0;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.util.Xml;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;
import p027d2.AbstractC0714r;
import p027d2.C0717u;
import p027d2.C0718v;
import p040f.C0763c;
import p040f.C0765d;
import p040f.C0769f;
import p040f.C0771g;
import p040f.DialogC0773h;
import p080k.DialogInterfaceOnKeyListenerC1158n;
import p129q2.C1701g;
import p158u2.InterfaceC2005y;
import p193z5.AbstractC2326h;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: d0.m */
/* loaded from: classes.dex */
public final class C0683m implements InterfaceC2005y {

    /* renamed from: c */
    public int f4316c;

    /* renamed from: d */
    public Object f4317d;

    public /* synthetic */ C0683m(int i7, Object obj) {
        this.f4317d = obj;
        this.f4316c = i7;
    }

    /* renamed from: a */
    public void m2191a(long j7) {
        int i7 = this.f4316c;
        for (int i8 = 0; i8 < i7; i8++) {
            if (((long[]) this.f4317d)[i8] == j7) {
                return;
            }
        }
        int i9 = this.f4316c;
        long[] jArr = (long[]) this.f4317d;
        if (i9 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i9 + 1, jArr.length * 2));
            AbstractC2326h.m5098d("copyOf(this, newSize)", jArrCopyOf);
            this.f4317d = jArrCopyOf;
        }
        ((long[]) this.f4317d)[i9] = j7;
        if (i9 >= this.f4316c) {
            this.f4316c = i9 + 1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [android.widget.ListAdapter] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* renamed from: b */
    public DialogC0773h m2192b() {
        C0765d c0765d = (C0765d) this.f4317d;
        DialogC0773h dialogC0773h = new DialogC0773h(c0765d.f4840a, this.f4316c);
        View view = c0765d.f4845f;
        C0771g c0771g = dialogC0773h.f4901h;
        if (view != null) {
            c0771g.f4893x = view;
        } else {
            CharSequence charSequence = c0765d.f4844e;
            if (charSequence != null) {
                c0771g.f4873d = charSequence;
                TextView textView = c0771g.f4891v;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = c0765d.f4843d;
            if (drawable != null) {
                c0771g.f4889t = drawable;
                c0771g.f4888s = 0;
                ImageView imageView = c0771g.f4890u;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    c0771g.f4890u.setImageDrawable(drawable);
                }
            }
            int i7 = c0765d.f4842c;
            if (i7 != 0) {
                c0771g.f4889t = null;
                c0771g.f4888s = i7;
                ImageView imageView2 = c0771g.f4890u;
                if (imageView2 != null) {
                    if (i7 != 0) {
                        imageView2.setVisibility(0);
                        c0771g.f4890u.setImageResource(c0771g.f4888s);
                    } else {
                        imageView2.setVisibility(8);
                    }
                }
            }
        }
        String str = c0765d.f4846g;
        if (str != null) {
            c0771g.f4874e = str;
            TextView textView2 = c0771g.f4892w;
            if (textView2 != null) {
                textView2.setText(str);
            }
        }
        CharSequence charSequence2 = c0765d.f4847h;
        if (charSequence2 != null) {
            c0771g.m2342c(-1, charSequence2, c0765d.f4848i);
        }
        String str2 = c0765d.f4849j;
        if (str2 != null) {
            c0771g.m2342c(-2, str2, c0765d.f4850k);
        }
        if (c0765d.f4853n != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) c0765d.f4841b.inflate(c0771g.f4864B, (ViewGroup) null);
            int i8 = c0765d.f4856q ? c0771g.f4865C : c0771g.f4866D;
            Object obj = c0765d.f4853n;
            ?? c0769f = obj;
            if (obj == null) {
                c0769f = new C0769f(c0765d.f4840a, i8, R.id.text1, null);
            }
            c0771g.f4894y = c0769f;
            c0771g.f4895z = c0765d.f4857r;
            if (c0765d.f4854o != null) {
                alertController$RecycleListView.setOnItemClickListener(new C0763c(c0765d, c0771g));
            }
            if (c0765d.f4856q) {
                alertController$RecycleListView.setChoiceMode(1);
            }
            c0771g.f4875f = alertController$RecycleListView;
        }
        View view2 = c0765d.f4855p;
        if (view2 != null) {
            c0771g.f4876g = view2;
            c0771g.f4877h = false;
        }
        dialogC0773h.setCancelable(c0765d.f4851l);
        if (c0765d.f4851l) {
            dialogC0773h.setCanceledOnTouchOutside(true);
        }
        dialogC0773h.setOnCancelListener(null);
        dialogC0773h.setOnDismissListener(null);
        DialogInterfaceOnKeyListenerC1158n dialogInterfaceOnKeyListenerC1158n = c0765d.f4852m;
        if (dialogInterfaceOnKeyListenerC1158n != null) {
            dialogC0773h.setOnKeyListener(dialogInterfaceOnKeyListenerC1158n);
        }
        return dialogC0773h;
    }

    /* renamed from: c */
    public void m2193c(int i7) {
        int i8 = this.f4316c;
        if (i7 < i8) {
            int i9 = i8 - 1;
            while (i7 < i9) {
                long[] jArr = (long[]) this.f4317d;
                int i10 = i7 + 1;
                jArr[i7] = jArr[i10];
                i7 = i10;
            }
            this.f4316c--;
        }
    }

    @Override // p158u2.InterfaceC2005y
    /* renamed from: d */
    public boolean mo77d(View view) {
        ((BottomSheetBehavior) this.f4317d).m1861I(this.f4316c);
        return true;
    }

    /* renamed from: e */
    public int m2194e(int i7) {
        float f7 = -1;
        SparseArray sparseArray = (SparseArray) this.f4317d;
        int i8 = 0;
        if (-1 == i7) {
            C0717u c0717u = i7 == -1 ? (C0717u) sparseArray.valueAt(0) : (C0717u) sparseArray.get(-1);
            if (c0717u != null) {
                ArrayList arrayList = c0717u.f4609b;
                while (true) {
                    if (i8 >= arrayList.size()) {
                        i8 = -1;
                        break;
                    }
                    if (((C0718v) arrayList.get(i8)).m2284a(f7, f7)) {
                        break;
                    }
                    i8++;
                }
                if (-1 != i8) {
                    return i8 == -1 ? c0717u.f4610c : ((C0718v) arrayList.get(i8)).f4615e;
                }
            }
        } else {
            C0717u c0717u2 = (C0717u) sparseArray.get(i7);
            if (c0717u2 != null) {
                ArrayList arrayList2 = c0717u2.f4609b;
                while (true) {
                    if (i8 >= arrayList2.size()) {
                        i8 = -1;
                        break;
                    }
                    if (((C0718v) arrayList2.get(i8)).m2284a(f7, f7)) {
                        break;
                    }
                    i8++;
                }
                return i8 == -1 ? c0717u2.f4610c : ((C0718v) arrayList2.get(i8)).f4615e;
            }
        }
        return -1;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public C0683m(Context context, XmlResourceParser xmlResourceParser) throws XmlPullParserException, IOException {
        this.f4316c = -1;
        this.f4317d = new SparseArray();
        new SparseArray();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(xmlResourceParser), AbstractC0714r.f4605y);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i7 = 0; i7 < indexCount; i7++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i7);
            if (index == 0) {
                this.f4316c = typedArrayObtainStyledAttributes.getResourceId(index, this.f4316c);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = xmlResourceParser.getEventType();
            C0717u c0717u = null;
            while (eventType != 1) {
                if (eventType == 0) {
                    xmlResourceParser.getName();
                } else if (eventType == 2) {
                    String name = xmlResourceParser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                c0717u = new C0717u(context, xmlResourceParser);
                                ((SparseArray) this.f4317d).put(c0717u.f4608a, c0717u);
                                break;
                            } else {
                                break;
                            }
                        case 1301459538:
                            name.equals("LayoutDescription");
                            break;
                        case 1382829617:
                            name.equals("StateSet");
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                C0718v c0718v = new C0718v(context, xmlResourceParser);
                                if (c0717u != null) {
                                    c0717u.f4609b.add(c0718v);
                                    break;
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                    }
                } else if (eventType != 3) {
                    continue;
                } else if ("StateSet".equals(xmlResourceParser.getName())) {
                    return;
                }
                eventType = xmlResourceParser.next();
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } catch (XmlPullParserException e8) {
            e8.printStackTrace();
        }
    }

    public C0683m(Context context) {
        this(context, DialogC0773h.m2345f(context, 0));
    }

    public C0683m(Context context, int i7) {
        this.f4317d = new C0765d(new ContextThemeWrapper(context, DialogC0773h.m2345f(context, i7)));
        this.f4316c = i7;
    }

    public C0683m(int i7, C1701g[] c1701gArr) {
        this.f4316c = i7;
        this.f4317d = c1701gArr;
    }
}
