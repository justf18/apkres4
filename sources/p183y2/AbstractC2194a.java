package p183y2;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import androidx.activity.AbstractC0068h;
import androidx.compose.p008ui.platform.C0108a3;
import p087l.C1328w1;
import p087l.ViewOnClickListenerC1325v2;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: y2.a */
/* loaded from: classes.dex */
public abstract class AbstractC2194a extends BaseAdapter implements Filterable {

    /* renamed from: c */
    public boolean f9040c;

    /* renamed from: d */
    public boolean f9041d;

    /* renamed from: e */
    public Cursor f9042e;

    /* renamed from: f */
    public int f9043f;

    /* renamed from: g */
    public C0108a3 f9044g;

    /* renamed from: h */
    public C1328w1 f9045h;

    /* renamed from: i */
    public C2195b f9046i;

    /* renamed from: a */
    public abstract void mo3256a(View view, Cursor cursor);

    /* renamed from: b */
    public void mo3257b(Cursor cursor) {
        Cursor cursor2 = this.f9042e;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C0108a3 c0108a3 = this.f9044g;
                if (c0108a3 != null) {
                    cursor2.unregisterContentObserver(c0108a3);
                }
                C1328w1 c1328w1 = this.f9045h;
                if (c1328w1 != null) {
                    cursor2.unregisterDataSetObserver(c1328w1);
                }
            }
            this.f9042e = cursor;
            if (cursor != null) {
                C0108a3 c0108a32 = this.f9044g;
                if (c0108a32 != null) {
                    cursor.registerContentObserver(c0108a32);
                }
                C1328w1 c1328w12 = this.f9045h;
                if (c1328w12 != null) {
                    cursor.registerDataSetObserver(c1328w12);
                }
                this.f9043f = cursor.getColumnIndexOrThrow("_id");
                this.f9040c = true;
                notifyDataSetChanged();
            } else {
                this.f9043f = -1;
                this.f9040c = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* renamed from: c */
    public abstract String mo3258c(Cursor cursor);

    /* renamed from: d */
    public abstract View mo3259d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f9040c || (cursor = this.f9042e) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f9040c) {
            return null;
        }
        this.f9042e.moveToPosition(i7);
        if (view == null) {
            ViewOnClickListenerC1325v2 viewOnClickListenerC1325v2 = (ViewOnClickListenerC1325v2) this;
            view = viewOnClickListenerC1325v2.f6458l.inflate(viewOnClickListenerC1325v2.f6457k, viewGroup, false);
        }
        mo3256a(view, this.f9042e);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f9046i == null) {
            C2195b c2195b = new C2195b();
            c2195b.f9047a = this;
            this.f9046i = c2195b;
        }
        return this.f9046i;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i7) {
        Cursor cursor;
        if (!this.f9040c || (cursor = this.f9042e) == null) {
            return null;
        }
        cursor.moveToPosition(i7);
        return this.f9042e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i7) {
        Cursor cursor;
        if (this.f9040c && (cursor = this.f9042e) != null && cursor.moveToPosition(i7)) {
            return this.f9042e.getLong(this.f9043f);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) {
        if (!this.f9040c) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f9042e.moveToPosition(i7)) {
            throw new IllegalStateException(AbstractC0068h.m148h(i7, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = mo3259d(viewGroup);
        }
        mo3256a(view, this.f9042e);
        return view;
    }
}
