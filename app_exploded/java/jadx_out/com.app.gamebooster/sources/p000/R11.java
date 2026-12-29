package p000;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class R11 extends BaseAdapter {

    /* renamed from: d */
    public static final int f12860d = Sk2.m6776c(null).getMaximum(4);

    /* renamed from: e */
    public static final int f12861e = (Sk2.m6776c(null).getMaximum(7) + Sk2.m6776c(null).getMaximum(5)) - 1;

    /* renamed from: a */
    public final Q11 f12862a;

    /* renamed from: b */
    public C9076Hw0 f12863b;

    /* renamed from: c */
    public final C6460dt f12864c;

    public R11(Q11 q11, C6460dt c6460dt) {
        this.f12862a = q11;
        this.f12864c = c6460dt;
        throw null;
    }

    /* renamed from: a */
    public final int m6158a(int i) {
        do {
            i++;
            if (i > m6163f()) {
                return -1;
            }
        } while (!m6162e(i));
        return i;
    }

    /* renamed from: b */
    public final int m6159b(int i) {
        do {
            i--;
            if (i < m6160c()) {
                return -1;
            }
        } while (!m6162e(i));
        return i;
    }

    /* renamed from: c */
    public final int m6160c() {
        int i = this.f12864c.f43682e;
        Q11 q11 = this.f12862a;
        Calendar calendar = q11.f12152a;
        int i2 = calendar.get(7);
        if (i <= 0) {
            i = calendar.getFirstDayOfWeek();
        }
        int i3 = i2 - i;
        return i3 < 0 ? i3 + q11.f12155d : i3;
    }

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public final Long getItem(int i) {
        if (i < m6160c() || i > m6163f()) {
            return null;
        }
        int m6160c = (i - m6160c()) + 1;
        Calendar m6774a = Sk2.m6774a(this.f12862a.f12152a);
        m6774a.set(5, m6160c);
        return Long.valueOf(m6774a.getTimeInMillis());
    }

    /* renamed from: e */
    public final boolean m6162e(int i) {
        Long item = getItem(i);
        if (item != null) {
            return item.longValue() >= this.f12864c.f43680c.f14659a;
        }
        return false;
    }

    /* renamed from: f */
    public final int m6163f() {
        return (m6160c() + this.f12862a.f12156e) - 1;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return f12861e;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i / this.f12862a.f12155d;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        Context context = viewGroup.getContext();
        if (this.f12863b == null) {
            this.f12863b = new C9076Hw0(context);
        }
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131559110, viewGroup, false);
        }
        int m6160c = i - m6160c();
        if (m6160c >= 0) {
            Q11 q11 = this.f12862a;
            if (m6160c < q11.f12156e) {
                textView.setTag(q11);
                textView.setText(String.format(textView.getResources().getConfiguration().locale, "%d", Integer.valueOf(m6160c + 1)));
                textView.setVisibility(0);
                textView.setEnabled(true);
                if (getItem(i) == null || textView == null) {
                    return textView;
                }
                textView.getContext();
                Sk2.m6775b().getTimeInMillis();
                throw null;
            }
        }
        textView.setVisibility(8);
        textView.setEnabled(false);
        if (getItem(i) == null) {
            textView.getContext();
            Sk2.m6775b().getTimeInMillis();
            throw null;
        }
        return textView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final boolean hasStableIds() {
        return true;
    }
}
