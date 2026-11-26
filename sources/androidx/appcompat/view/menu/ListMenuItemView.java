package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.emoji2.text.C0241u;
import com.sekolah.cbt.R;
import java.util.WeakHashMap;
import p032e.AbstractC0735a;
import p080k.C1159o;
import p080k.InterfaceC1140a0;
import p080k.MenuC1157m;
import p151t2.AbstractC1889h0;
import p151t2.AbstractC1945z0;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* loaded from: classes.dex */
public class ListMenuItemView extends LinearLayout implements InterfaceC1140a0, AbsListView.SelectionBoundsAdjuster {

    /* renamed from: c */
    public C1159o f211c;

    /* renamed from: d */
    public ImageView f212d;

    /* renamed from: e */
    public RadioButton f213e;

    /* renamed from: f */
    public TextView f214f;

    /* renamed from: g */
    public CheckBox f215g;

    /* renamed from: h */
    public TextView f216h;

    /* renamed from: i */
    public ImageView f217i;

    /* renamed from: j */
    public ImageView f218j;

    /* renamed from: k */
    public LinearLayout f219k;

    /* renamed from: l */
    public final Drawable f220l;

    /* renamed from: m */
    public final int f221m;

    /* renamed from: n */
    public final Context f222n;

    /* renamed from: o */
    public boolean f223o;

    /* renamed from: p */
    public final Drawable f224p;

    /* renamed from: q */
    public final boolean f225q;

    /* renamed from: r */
    public LayoutInflater f226r;

    /* renamed from: s */
    public boolean f227s;

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listMenuViewStyle);
    }

    private LayoutInflater getInflater() {
        if (this.f226r == null) {
            this.f226r = LayoutInflater.from(getContext());
        }
        return this.f226r;
    }

    private void setSubMenuArrowVisible(boolean z6) {
        ImageView imageView = this.f217i;
        if (imageView != null) {
            imageView.setVisibility(z6 ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f218j;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f218j.getLayoutParams();
        rect.top = this.f218j.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    @Override // p080k.InterfaceC1140a0
    /* renamed from: b */
    public final void mo183b(C1159o c1159o) {
        this.f211c = c1159o;
        boolean zIsVisible = c1159o.isVisible();
        MenuC1157m menuC1157m = c1159o.f6041n;
        boolean z6 = false;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(c1159o.f6032e);
        setCheckable(c1159o.isCheckable());
        if (menuC1157m.mo3017o()) {
            if ((menuC1157m.mo3016n() ? c1159o.f6037j : c1159o.f6035h) != 0) {
                z6 = true;
            }
        }
        setShortcut(z6, menuC1157m.mo3016n() ? c1159o.f6037j : c1159o.f6035h);
        setIcon(c1159o.getIcon());
        setEnabled(c1159o.isEnabled());
        setSubMenuArrowVisible(c1159o.hasSubMenu());
        setContentDescription(c1159o.f6044q);
    }

    @Override // p080k.InterfaceC1140a0
    public C1159o getItemData() {
        return this.f211c;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        WeakHashMap weakHashMap = AbstractC1945z0.f7889a;
        AbstractC1889h0.m4286q(this, this.f220l);
        TextView textView = (TextView) findViewById(R.id.title);
        this.f214f = textView;
        int i7 = this.f221m;
        if (i7 != -1) {
            textView.setTextAppearance(this.f222n, i7);
        }
        this.f216h = (TextView) findViewById(R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(R.id.submenuarrow);
        this.f217i = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.f224p);
        }
        this.f218j = (ImageView) findViewById(R.id.group_divider);
        this.f219k = (LinearLayout) findViewById(R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i7, int i8) {
        if (this.f212d != null && this.f223o) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f212d.getLayoutParams();
            int i9 = layoutParams.height;
            if (i9 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i9;
            }
        }
        super.onMeasure(i7, i8);
    }

    public void setCheckable(boolean z6) {
        CompoundButton compoundButton;
        View view;
        if (!z6 && this.f213e == null && this.f215g == null) {
            return;
        }
        if ((this.f211c.f6051x & 4) != 0) {
            if (this.f213e == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f213e = radioButton;
                LinearLayout linearLayout = this.f219k;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f213e;
            view = this.f215g;
        } else {
            if (this.f215g == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f215g = checkBox;
                LinearLayout linearLayout2 = this.f219k;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f215g;
            view = this.f213e;
        }
        if (z6) {
            compoundButton.setChecked(this.f211c.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.f215g;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.f213e;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z6) {
        CompoundButton compoundButton;
        if ((this.f211c.f6051x & 4) != 0) {
            if (this.f213e == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.f213e = radioButton;
                LinearLayout linearLayout = this.f219k;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.f213e;
        } else {
            if (this.f215g == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.f215g = checkBox;
                LinearLayout linearLayout2 = this.f219k;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.f215g;
        }
        compoundButton.setChecked(z6);
    }

    public void setForceShowIcon(boolean z6) {
        this.f227s = z6;
        this.f223o = z6;
    }

    public void setGroupDividerEnabled(boolean z6) {
        ImageView imageView = this.f218j;
        if (imageView != null) {
            imageView.setVisibility((this.f225q || !z6) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        MenuC1157m menuC1157m = this.f211c.f6041n;
        boolean z6 = this.f227s;
        if (z6 || this.f223o) {
            ImageView imageView = this.f212d;
            if (imageView == null && drawable == null && !this.f223o) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.f212d = imageView2;
                LinearLayout linearLayout = this.f219k;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.f223o) {
                this.f212d.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.f212d;
            if (!z6) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.f212d.getVisibility() != 0) {
                this.f212d.setVisibility(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setShortcut(boolean r9, char r10) {
        /*
            r8 = this;
            r10 = 1
            r0 = 8
            if (r9 == 0) goto L23
            k.o r9 = r8.f211c
            k.m r1 = r9.f6041n
            boolean r2 = r1.mo3017o()
            r3 = 0
            if (r2 == 0) goto L1f
            boolean r1 = r1.mo3016n()
            if (r1 == 0) goto L19
            char r9 = r9.f6037j
            goto L1b
        L19:
            char r9 = r9.f6035h
        L1b:
            if (r9 == 0) goto L1f
            r9 = r10
            goto L20
        L1f:
            r9 = r3
        L20:
            if (r9 == 0) goto L23
            goto L24
        L23:
            r3 = r0
        L24:
            if (r3 != 0) goto Lde
            android.widget.TextView r9 = r8.f216h
            k.o r1 = r8.f211c
            k.m r2 = r1.f6041n
            android.content.Context r4 = r2.f5998a
            boolean r5 = r2.mo3016n()
            if (r5 == 0) goto L37
            char r5 = r1.f6037j
            goto L39
        L37:
            char r5 = r1.f6035h
        L39:
            if (r5 != 0) goto L3f
            java.lang.String r10 = ""
            goto Ldb
        L3f:
            android.content.res.Resources r6 = r4.getResources()
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            android.view.ViewConfiguration r4 = android.view.ViewConfiguration.get(r4)
            boolean r4 = r4.hasPermanentMenuKey()
            if (r4 == 0) goto L5c
            r4 = 2131755025(0x7f100011, float:1.9140918E38)
            java.lang.String r4 = r6.getString(r4)
            r7.append(r4)
        L5c:
            boolean r2 = r2.mo3016n()
            if (r2 == 0) goto L65
            int r1 = r1.f6038k
            goto L67
        L65:
            int r1 = r1.f6036i
        L67:
            r2 = 2131755021(0x7f10000d, float:1.914091E38)
            java.lang.String r2 = r6.getString(r2)
            r4 = 65536(0x10000, float:9.1835E-41)
            p080k.C1159o.m3043c(r1, r4, r2, r7)
            r2 = 2131755017(0x7f100009, float:1.9140901E38)
            java.lang.String r2 = r6.getString(r2)
            r4 = 4096(0x1000, float:5.74E-42)
            p080k.C1159o.m3043c(r1, r4, r2, r7)
            r2 = 2131755016(0x7f100008, float:1.91409E38)
            java.lang.String r2 = r6.getString(r2)
            r4 = 2
            p080k.C1159o.m3043c(r1, r4, r2, r7)
            r2 = 2131755022(0x7f10000e, float:1.9140912E38)
            java.lang.String r2 = r6.getString(r2)
            p080k.C1159o.m3043c(r1, r10, r2, r7)
            r10 = 2131755024(0x7f100010, float:1.9140916E38)
            java.lang.String r10 = r6.getString(r10)
            r2 = 4
            p080k.C1159o.m3043c(r1, r2, r10, r7)
            r10 = 2131755020(0x7f10000c, float:1.9140907E38)
            java.lang.String r10 = r6.getString(r10)
            p080k.C1159o.m3043c(r1, r0, r10, r7)
            if (r5 == r0) goto Lcd
            r10 = 10
            if (r5 == r10) goto Lc2
            r10 = 32
            if (r5 == r10) goto Lb7
            r7.append(r5)
            goto Ld7
        Lb7:
            r10 = 2131755023(0x7f10000f, float:1.9140914E38)
            java.lang.String r10 = r6.getString(r10)
            r7.append(r10)
            goto Ld7
        Lc2:
            r10 = 2131755019(0x7f10000b, float:1.9140905E38)
            java.lang.String r10 = r6.getString(r10)
            r7.append(r10)
            goto Ld7
        Lcd:
            r10 = 2131755018(0x7f10000a, float:1.9140903E38)
            java.lang.String r10 = r6.getString(r10)
            r7.append(r10)
        Ld7:
            java.lang.String r10 = r7.toString()
        Ldb:
            r9.setText(r10)
        Lde:
            android.widget.TextView r9 = r8.f216h
            int r9 = r9.getVisibility()
            if (r9 == r3) goto Leb
            android.widget.TextView r9 = r8.f216h
            r9.setVisibility(r3)
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.view.menu.ListMenuItemView.setShortcut(boolean, char):void");
    }

    public void setTitle(CharSequence charSequence) {
        if (charSequence == null) {
            if (this.f214f.getVisibility() != 8) {
                this.f214f.setVisibility(8);
            }
        } else {
            this.f214f.setText(charSequence);
            if (this.f214f.getVisibility() != 0) {
                this.f214f.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet);
        C0241u c0241uM845P = C0241u.m845P(getContext(), attributeSet, AbstractC0735a.f4730t, i7);
        this.f220l = c0241uM845P.m847A(5);
        TypedArray typedArray = (TypedArray) c0241uM845P.f1450e;
        this.f221m = typedArray.getResourceId(1, -1);
        this.f223o = typedArray.getBoolean(7, false);
        this.f222n = context;
        this.f224p = c0241uM845P.m847A(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{android.R.attr.divider}, R.attr.dropDownListViewStyle, 0);
        this.f225q = typedArrayObtainStyledAttributes.hasValue(0);
        c0241uM845P.m863S();
        typedArrayObtainStyledAttributes.recycle();
    }
}
