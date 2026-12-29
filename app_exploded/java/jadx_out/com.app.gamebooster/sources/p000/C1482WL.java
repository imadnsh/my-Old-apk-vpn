package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.Calendar;
import java.util.Locale;

/* renamed from: WL */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1482WL extends BaseAdapter {

    /* renamed from: a */
    public final Calendar f16854a;

    /* renamed from: b */
    public final int f16855b;

    /* renamed from: c */
    public final int f16856c;

    public C1482WL() {
        Calendar m6776c = Sk2.m6776c(null);
        this.f16854a = m6776c;
        this.f16855b = m6776c.getMaximum(7);
        this.f16856c = m6776c.getFirstDayOfWeek();
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f16855b;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        int i2 = this.f16855b;
        if (i >= i2) {
            return null;
        }
        int i3 = i + this.f16856c;
        if (i3 > i2) {
            i3 -= i2;
        }
        return Integer.valueOf(i3);
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(2131559111, viewGroup, false);
        }
        int i2 = i + this.f16856c;
        int i3 = this.f16855b;
        if (i2 > i3) {
            i2 -= i3;
        }
        Calendar calendar = this.f16854a;
        calendar.set(7, i2);
        textView.setText(calendar.getDisplayName(7, 4, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(2131952072), calendar.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public C1482WL(int i) {
        Calendar m6776c = Sk2.m6776c(null);
        this.f16854a = m6776c;
        this.f16855b = m6776c.getMaximum(7);
        this.f16856c = i;
    }
}
