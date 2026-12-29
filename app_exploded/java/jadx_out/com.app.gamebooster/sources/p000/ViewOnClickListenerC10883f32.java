package p000;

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
import io.sentry.android.core.AbstractC6925S;
import java.io.FileNotFoundException;
import java.util.List;
import java.util.WeakHashMap;

/* renamed from: f32, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class ViewOnClickListenerC10883f32 extends AbstractC1608YH implements View.OnClickListener {

    /* renamed from: x */
    public static final /* synthetic */ int f44612x = 0;

    /* renamed from: h */
    public final int f44613h;

    /* renamed from: i */
    public final int f44614i;

    /* renamed from: j */
    public final LayoutInflater f44615j;

    /* renamed from: k */
    public final HO1 f44616k;

    /* renamed from: l */
    public final SearchableInfo f44617l;

    /* renamed from: m */
    public final Context f44618m;

    /* renamed from: n */
    public final WeakHashMap f44619n;

    /* renamed from: o */
    public final int f44620o;

    /* renamed from: p */
    public int f44621p;

    /* renamed from: q */
    public ColorStateList f44622q;

    /* renamed from: r */
    public int f44623r;

    /* renamed from: s */
    public int f44624s;

    /* renamed from: t */
    public int f44625t;

    /* renamed from: u */
    public int f44626u;

    /* renamed from: v */
    public int f44627v;

    /* renamed from: w */
    public int f44628w;

    public ViewOnClickListenerC10883f32(Context context, HO1 ho1, SearchableInfo searchableInfo, WeakHashMap weakHashMap) {
        int suggestionRowLayout = ho1.getSuggestionRowLayout();
        this.f18443b = true;
        this.f18444c = null;
        this.f18442a = false;
        this.f18445d = -1;
        this.f18446e = new C1478WH(this);
        this.f18447f = new C1543XH(this, 0);
        this.f44614i = suggestionRowLayout;
        this.f44613h = suggestionRowLayout;
        this.f44615j = (LayoutInflater) context.getSystemService("layout_inflater");
        this.f44621p = 1;
        this.f44623r = -1;
        this.f44624s = -1;
        this.f44625t = -1;
        this.f44626u = -1;
        this.f44627v = -1;
        this.f44628w = -1;
        this.f44616k = ho1;
        this.f44617l = searchableInfo;
        this.f44620o = ho1.getSuggestionCommitIconResId();
        this.f44618m = context;
        this.f44619n = weakHashMap;
    }

    /* renamed from: h */
    public static String m29289h(Cursor cursor, int i) {
        if (i == -1) {
            return null;
        }
        try {
            return cursor.getString(i);
        } catch (Exception e) {
            AbstractC6925S.m30752i("SuggestionsAdapter", "unexpected error retrieving valid column from cursor, did the remote process die?", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0134  */
    @Override // p000.AbstractC1608YH
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mo8488a(android.view.View r21, android.database.Cursor r22) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnClickListenerC10883f32.mo8488a(android.view.View, android.database.Cursor):void");
    }

    @Override // p000.AbstractC1608YH
    /* renamed from: b */
    public final void mo8489b(Cursor cursor) {
        try {
            super.mo8489b(cursor);
            if (cursor != null) {
                this.f44623r = cursor.getColumnIndex("suggest_text_1");
                this.f44624s = cursor.getColumnIndex("suggest_text_2");
                this.f44625t = cursor.getColumnIndex("suggest_text_2_url");
                this.f44626u = cursor.getColumnIndex("suggest_icon_1");
                this.f44627v = cursor.getColumnIndex("suggest_icon_2");
                this.f44628w = cursor.getColumnIndex("suggest_flags");
            }
        } catch (Exception e) {
            AbstractC6925S.m30752i("SuggestionsAdapter", "error changing cursor and caching columns", e);
        }
    }

    @Override // p000.AbstractC1608YH
    /* renamed from: c */
    public final String mo8490c(Cursor cursor) {
        String m29289h;
        String m29289h2;
        if (cursor == null) {
            return null;
        }
        String m29289h3 = m29289h(cursor, cursor.getColumnIndex("suggest_intent_query"));
        if (m29289h3 != null) {
            return m29289h3;
        }
        SearchableInfo searchableInfo = this.f44617l;
        if (searchableInfo.shouldRewriteQueryFromData() && (m29289h2 = m29289h(cursor, cursor.getColumnIndex("suggest_intent_data"))) != null) {
            return m29289h2;
        }
        if (!searchableInfo.shouldRewriteQueryFromText() || (m29289h = m29289h(cursor, cursor.getColumnIndex("suggest_text_1"))) == null) {
            return null;
        }
        return m29289h;
    }

    @Override // p000.AbstractC1608YH
    /* renamed from: d */
    public final View mo8491d(ViewGroup viewGroup) {
        View inflate = this.f44615j.inflate(this.f44613h, viewGroup, false);
        inflate.setTag(new C10720e32(inflate));
        ((ImageView) inflate.findViewById(2131362138)).setImageResource(this.f44620o);
        return inflate;
    }

    /* renamed from: e */
    public final Drawable m29290e(Uri uri) {
        int parseInt;
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "No authority: "));
        }
        try {
            Resources resourcesForApplication = this.f44618m.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments == null) {
                throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "No path: "));
            }
            int size = pathSegments.size();
            if (size == 1) {
                try {
                    parseInt = Integer.parseInt(pathSegments.get(0));
                } catch (NumberFormatException unused) {
                    throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "Single path segment is not a resource ID: "));
                }
            } else {
                if (size != 2) {
                    throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "More than two path segments: "));
                }
                parseInt = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
            }
            if (parseInt != 0) {
                return resourcesForApplication.getDrawable(parseInt);
            }
            throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "No resource found for: "));
        } catch (PackageManager.NameNotFoundException unused2) {
            throw new FileNotFoundException(AbstractC9327Mm1.m4807n(uri, "No package found for authority: "));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x010c  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable m29291f(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ViewOnClickListenerC10883f32.m29291f(java.lang.String):android.graphics.drawable.Drawable");
    }

    /* renamed from: g */
    public final Cursor m29292g(SearchableInfo searchableInfo, String str) {
        String suggestAuthority;
        String[] strArr = null;
        if (searchableInfo == null || (suggestAuthority = searchableInfo.getSuggestAuthority()) == null) {
            return null;
        }
        Uri.Builder fragment = new Uri.Builder().scheme("content").authority(suggestAuthority).query("").fragment("");
        String suggestPath = searchableInfo.getSuggestPath();
        if (suggestPath != null) {
            fragment.appendEncodedPath(suggestPath);
        }
        fragment.appendPath("search_suggest_query");
        String suggestSelection = searchableInfo.getSuggestSelection();
        if (suggestSelection != null) {
            strArr = new String[]{str};
        } else {
            fragment.appendPath(str);
        }
        String[] strArr2 = strArr;
        fragment.appendQueryParameter("limit", String.valueOf(50));
        return this.f44618m.getContentResolver().query(fragment.build(), null, suggestSelection, strArr2, null);
    }

    @Override // p000.AbstractC1608YH, android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public final View getDropDownView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getDropDownView(i, view, viewGroup);
        } catch (RuntimeException e) {
            AbstractC6925S.m30742A("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View inflate = this.f44615j.inflate(this.f44614i, viewGroup, false);
            if (inflate != null) {
                ((C10720e32) inflate.getTag()).f43779a.setText(e.toString());
            }
            return inflate;
        }
    }

    @Override // p000.AbstractC1608YH, android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        try {
            return super.getView(i, view, viewGroup);
        } catch (RuntimeException e) {
            AbstractC6925S.m30742A("SuggestionsAdapter", "Search suggestions cursor threw exception.", e);
            View mo8491d = mo8491d(viewGroup);
            ((C10720e32) mo8491d.getTag()).f43779a.setText(e.toString());
            return mo8491d;
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return false;
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        super.notifyDataSetChanged();
        Cursor cursor = this.f18444c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.widget.BaseAdapter
    public final void notifyDataSetInvalidated() {
        super.notifyDataSetInvalidated();
        Cursor cursor = this.f18444c;
        Bundle extras = cursor != null ? cursor.getExtras() : null;
        if (extras != null) {
            extras.getBoolean("in_progress");
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object tag = view.getTag();
        if (tag instanceof CharSequence) {
            this.f44616k.m3088p((CharSequence) tag);
        }
    }
}
