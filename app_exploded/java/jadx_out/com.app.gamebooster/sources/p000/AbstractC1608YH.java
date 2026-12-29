package p000;

import android.database.Cursor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;

/* renamed from: YH */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC1608YH extends BaseAdapter implements Filterable {

    /* renamed from: a */
    public boolean f18442a;

    /* renamed from: b */
    public boolean f18443b;

    /* renamed from: c */
    public Cursor f18444c;

    /* renamed from: d */
    public int f18445d;

    /* renamed from: e */
    public C1478WH f18446e;

    /* renamed from: f */
    public C1543XH f18447f;

    /* renamed from: g */
    public C6486eI f18448g;

    /* renamed from: a */
    public abstract void mo8488a(View view, Cursor cursor);

    /* renamed from: b */
    public void mo8489b(Cursor cursor) {
        Cursor cursor2 = this.f18444c;
        if (cursor == cursor2) {
            cursor2 = null;
        } else {
            if (cursor2 != null) {
                C1478WH c1478wh = this.f18446e;
                if (c1478wh != null) {
                    cursor2.unregisterContentObserver(c1478wh);
                }
                C1543XH c1543xh = this.f18447f;
                if (c1543xh != null) {
                    cursor2.unregisterDataSetObserver(c1543xh);
                }
            }
            this.f18444c = cursor;
            if (cursor != null) {
                C1478WH c1478wh2 = this.f18446e;
                if (c1478wh2 != null) {
                    cursor.registerContentObserver(c1478wh2);
                }
                C1543XH c1543xh2 = this.f18447f;
                if (c1543xh2 != null) {
                    cursor.registerDataSetObserver(c1543xh2);
                }
                this.f18445d = cursor.getColumnIndexOrThrow("_id");
                this.f18442a = true;
                notifyDataSetChanged();
            } else {
                this.f18445d = -1;
                this.f18442a = false;
                notifyDataSetInvalidated();
            }
        }
        if (cursor2 != null) {
            cursor2.close();
        }
    }

    /* renamed from: c */
    public abstract String mo8490c(Cursor cursor);

    /* renamed from: d */
    public abstract View mo8491d(ViewGroup viewGroup);

    @Override // android.widget.Adapter
    public final int getCount() {
        Cursor cursor;
        if (!this.f18442a || (cursor = this.f18444c) == null) {
            return 0;
        }
        return cursor.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int i, View view, ViewGroup viewGroup) {
        if (!this.f18442a) {
            return null;
        }
        this.f18444c.moveToPosition(i);
        if (view == null) {
            ViewOnClickListenerC10883f32 viewOnClickListenerC10883f32 = (ViewOnClickListenerC10883f32) this;
            view = viewOnClickListenerC10883f32.f44615j.inflate(viewOnClickListenerC10883f32.f44614i, viewGroup, false);
        }
        mo8488a(view, this.f18444c);
        return view;
    }

    @Override // android.widget.Filterable
    public final Filter getFilter() {
        if (this.f18448g == null) {
            C6486eI c6486eI = new C6486eI();
            c6486eI.f44003a = this;
            this.f18448g = c6486eI;
        }
        return this.f18448g;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        Cursor cursor;
        if (!this.f18442a || (cursor = this.f18444c) == null) {
            return null;
        }
        cursor.moveToPosition(i);
        return this.f18444c;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        Cursor cursor;
        if (this.f18442a && (cursor = this.f18444c) != null && cursor.moveToPosition(i)) {
            return this.f18444c.getLong(this.f18445d);
        }
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (!this.f18442a) {
            throw new IllegalStateException("this should only be called when the cursor is valid");
        }
        if (!this.f18444c.moveToPosition(i)) {
            throw new IllegalStateException(AbstractC9327Mm1.m4805l(i, "couldn't move cursor to position "));
        }
        if (view == null) {
            view = mo8491d(viewGroup);
        }
        mo8488a(view, this.f18444c);
        return view;
    }
}
