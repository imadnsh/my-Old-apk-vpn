package p000;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.regex.Pattern;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class PE1 extends BaseAdapter {

    /* renamed from: a */
    public final String f11429a;

    /* renamed from: b */
    public final C12425oZ1[] f11430b;

    public PE1(String str, C12425oZ1[] c12425oZ1Arr) {
        this.f11429a = str;
        this.f11430b = c12425oZ1Arr;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean areAllItemsEnabled() {
        return false;
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        return this.f11430b.length + 1;
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i) {
        if (i == 0) {
            return this.f11429a;
        }
        return this.f11430b[i - 1];
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getItemViewType(int i) {
        return i == 0 ? 0 : 1;
    }

    @Override // android.widget.Adapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView;
        AbstractC10379bz0.m10865q(viewGroup, "parent");
        if (i == 0) {
            if (view != null) {
                textView = (TextView) view;
            } else {
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(2131559242, viewGroup, false);
                AbstractC10379bz0.m10863o(inflate, "null cannot be cast to non-null type android.widget.TextView");
                textView = (TextView) inflate;
            }
            Pattern compile = Pattern.compile("\\x1b\\[[0-9;]*m");
            AbstractC10379bz0.m10864p(compile, "compile(...)");
            String str = this.f11429a;
            AbstractC10379bz0.m10865q(str, "input");
            String replaceAll = compile.matcher(str).replaceAll("");
            AbstractC10379bz0.m10864p(replaceAll, "replaceAll(...)");
            textView.setText(replaceAll);
            return textView;
        }
        if (view == null) {
            view = LayoutInflater.from(viewGroup.getContext()).inflate(2131559241, viewGroup, false);
            AbstractC10379bz0.m10862n(view);
            view.setTag(new OE1(view));
        }
        C12425oZ1 c12425oZ1 = this.f11430b[i - 1];
        Object tag = view.getTag();
        AbstractC10379bz0.m10863o(tag, "null cannot be cast to non-null type com.facebook.react.devsupport.RedBoxContentView.StackAdapter.FrameViewHolder");
        OE1 oe1 = (OE1) tag;
        TextView textView2 = oe1.f10740b;
        TextView textView3 = oe1.f10739a;
        textView3.setText(c12425oZ1.f54057c);
        int i2 = AbstractC12589pZ1.f54910a;
        StringBuilder sb = new StringBuilder();
        sb.append(c12425oZ1.f54056b);
        int i3 = c12425oZ1.f54058d;
        if (i3 > 0) {
            sb.append(":");
            sb.append(i3);
            int i4 = c12425oZ1.f54059e;
            if (i4 > 0) {
                sb.append(":");
                sb.append(i4);
            }
        }
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        textView2.setText(sb2);
        textView3.setTextColor(-1);
        textView2.setTextColor(-5000269);
        return view;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public final int getViewTypeCount() {
        return 2;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public final boolean isEnabled(int i) {
        return i > 0;
    }
}
