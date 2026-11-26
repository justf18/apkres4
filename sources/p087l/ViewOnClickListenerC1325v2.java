package p087l;

import android.app.SearchableInfo;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.SearchView;
import androidx.compose.p008ui.platform.C0108a3;
import com.sekolah.cbt.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;
import java.util.WeakHashMap;
import okhttp3.HttpUrl;
import p075j2.AbstractC1119b;
import p183y2.AbstractC2194a;

/* compiled from: r8-map-id-8c42fa6ebb49f4ae781829577010768be49e748e9a200194610a472138b73108 */
/* renamed from: l.v2 */
/* loaded from: classes.dex */
public final class ViewOnClickListenerC1325v2 extends AbstractC2194a implements View.OnClickListener {

    /* renamed from: z */
    public static final /* synthetic */ int f6455z = 0;

    /* renamed from: j */
    public final int f6456j;

    /* renamed from: k */
    public final int f6457k;

    /* renamed from: l */
    public final LayoutInflater f6458l;

    /* renamed from: m */
    public final SearchView f6459m;

    /* renamed from: n */
    public final SearchableInfo f6460n;

    /* renamed from: o */
    public final Context f6461o;

    /* renamed from: p */
    public final WeakHashMap f6462p;

    /* renamed from: q */
    public final int f6463q;

    /* renamed from: r */
    public int f6464r;

    /* renamed from: s */
    public ColorStateList f6465s;

    /* renamed from: t */
    public int f6466t;

    /* renamed from: u */
    public int f6467u;

    /* renamed from: v */
    public int f6468v;

    /* renamed from: w */
    public int f6469w;

    /* renamed from: x */
    public int f6470x;

    /* renamed from: y */
    public int f6471y;

    public ViewOnClickListenerC1325v2(Context context, SearchView searchView, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = searchView.getSuggestionRowLayout();
        this.f9041d = true;
        this.f9042e = null;
        this.f9040c = false;
        this.f9043f = -1;
        this.f9044g = new C0108a3(this);
        this.f9045h = new C1328w1(1, this);
        this.f6457k = suggestionRowLayout;
        this.f6456j = suggestionRowLayout;
        this.f6458l = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f6464r = 1;
        this.f6466t = -1;
        this.f6467u = -1;
        this.f6468v = -1;
        this.f6469w = -1;
        this.f6470x = -1;
        this.f6471y = -1;
        this.f6459m = searchView;
        this.f6460n = searchableInfo;
        this.f6463q = searchView.getSuggestionCommitIconResId();
        this.f6461o = context;
        this.f6462p = weakHashMap;
    }

    /* renamed from: h */
    public static String m3255h(Cursor cursor, int i7) {
        if (i7 == -1) {
            return null;
        }
        try {
            return cursor.getString(i7);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    @Override // p183y2.AbstractC2194a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void mo3256a(android.view.View r21, android.database.Cursor r22) throws android.content.pm.PackageManager.NameNotFoundException, java.lang.NumberFormatException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 394
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p087l.ViewOnClickListenerC1325v2.mo3256a(android.view.View, android.database.Cursor):void");
    }

    @Override // p183y2.AbstractC2194a
    /* renamed from: b */
    public final void mo3257b(Cursor cursor) {
        try {
            super.mo3257b(cursor);
            if (cursor != null) {
                this.f6466t = cursor.getColumnIndex("suggest_text_1");
                this.f6467u = cursor.getColumnIndex("suggest_text_2");
                this.f6468v = cursor.getColumnIndex("suggest_text_2_url");
                this.f6469w = cursor.getColumnIndex("suggest_icon_1");
                this.f6470x = cursor.getColumnIndex("suggest_icon_2");
                this.f6471y = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception unused) {
        }
    }

    @Override // p183y2.AbstractC2194a
    /* renamed from: c */
    public final String mo3258c(Cursor cursor) {
        String strM3255h;
        String strM3255h2;
        if (cursor == null) {
            return null;
        }
        String strM3255h3 = m3255h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (strM3255h3 != null) {
            return strM3255h3;
        }
        SearchableInfo searchableInfo = this.f6460n;
        if (searchableInfo.shouldRewriteQueryFromData() && (strM3255h2 = m3255h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return strM3255h2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (strM3255h = m3255h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return strM3255h;
    }

    @Override // p183y2.AbstractC2194a
    /* renamed from: d */
    public final View mo3259d(ViewGroup viewGroup) {
        View viewInflate = this.f6458l.inflate(this.f6456j, viewGroup, false);
        viewInflate.setTag(new C1321u2(viewInflate));
        ((ImageView) viewInflate.findViewById(R.id.edit_query)).setImageResource(this.f6463q);
        return viewInflate;
    }

    /* renamed from: e */
    public final Drawable m3260e(Uri uri) throws PackageManager.NameNotFoundException, NumberFormatException, FileNotFoundException {
        int identifier;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException("No authority: " + uri);
        }
        try {
            Resources resourcesForApplication = this.f6461o.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException("No path: " + uri);
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    identifier = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException("Single path segment is not a resource ID: " + uri);
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException("More than two path segments: " + uri);
                }
                identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (identifier != 0) {
                return resourcesForApplication.getDrawable(identifier);
            }
            throw new FileNotFoundException("No resource found for: " + uri);
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException("No package found for authority: " + uri);
        }
    }

    /* renamed from: f */
    public final Drawable m3261f(String str) throws PackageManager.NameNotFoundException, NumberFormatException, IOException {
        WeakHashMap weakHashMap = this.f6462p;
        Context context = this.f6461o;
        Drawable drawableM3260e = null;
        if (str != null && !str.isEmpty() && !"0".equals(str)) {
            try {
                int i7 = Integer.parseInt(str);
                String str2 = "android.resource://" + context.getPackageName() + "/" + i7;
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakHashMap.get(str2);
                Drawable drawableNewDrawable = constantState == null ? null : constantState.newDrawable();
                if (drawableNewDrawable != null) {
                    return drawableNewDrawable;
                }
                Drawable drawableM2974b = AbstractC1119b.m2974b(context, i7);
                if (drawableM2974b != null) {
                    weakHashMap.put(str2, drawableM2974b.getConstantState());
                }
                return drawableM2974b;
            } catch (Resources.NotFoundException unused) {
            } catch (NumberFormatException unused2) {
                Drawable.ConstantState constantState2 = (Drawable.ConstantState) weakHashMap.get(str);
                Drawable drawableNewDrawable2 = constantState2 == null ? null : constantState2.newDrawable();
                if (drawableNewDrawable2 != null) {
                    return drawableNewDrawable2;
                }
                Uri uri = Uri.parse(str);
                try {
                    if ("android.resource".equals(uri.getScheme())) {
                        try {
                            drawableM3260e = m3260e(uri);
                        } catch (Resources.NotFoundException unused3) {
                            throw new FileNotFoundException("Resource does not exist: " + uri);
                        }
                    } else {
                        InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                        if (inputStreamOpenInputStream == null) {
                            throw new FileNotFoundException("Failed to open " + uri);
                        }
                        try {
                            drawableM3260e = Drawable.createFromStream(inputStreamOpenInputStream, null);
                        } finally {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (IOException unused4) {
                                uri.toString();
                            }
                        }
                    }
                } catch (FileNotFoundException e7) {
                    Objects.toString(uri);
                    e7.getMessage();
                }
                if (drawableM3260e != null) {
                    weakHashMap.put(str, drawableM3260e.getConstantState());
                }
            }
        }
        return drawableM3260e;
    }

    /* renamed from: g */
    public final Cursor m3262g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder builderFragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query(HttpUrl.FRAGMENT_ENCODE_SET).fragment(HttpUrl.FRAGMENT_ENCODE_SET);
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            builderFragment.appendEncodedPath(suggestPath);
        }
        builderFragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            builderFragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        builderFragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f6461o.getContentResolver().query(builderFragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // p183y2.AbstractC2194a, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i7, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i7, view, viewGroup);
        } catch (RuntimeException e7) {
            View viewInflate = this.f6458l.inflate(this.f6457k, viewGroup, false);
            if (viewInflate != null) {
                ((C1321u2) viewInflate.getTag()).f6445a.setText(e7.toString());
            }
            return viewInflate;
        }
    }

    @Override // p183y2.AbstractC2194a, android.widget.Adapter
    public final View getView(int i7, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i7, view, viewGroup);
        } catch (RuntimeException e7) {
            View viewMo3259d = mo3259d(viewGroup);
            ((C1321u2) viewMo3259d.getTag()).f6445a.setText(e7.toString());
            return viewMo3259d;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f9042e;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f9042e;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f6459m.m233p((CharSequence) tag);
        }
    }
}
