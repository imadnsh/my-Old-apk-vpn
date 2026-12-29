package androidx.media3.p004ui;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckedTextView;
import android.widget.LinearLayout;
import androidx.media3.common.TrackGroup;
import androidx.media3.common.TrackSelectionOverride;
import androidx.media3.common.Tracks;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import p000.C10642dd2;
import p000.C1750aQ;
import p000.ViewOnClickListenerC8212u3;
import p000.Wc2;

@UnstableApi
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class TrackSelectionView extends LinearLayout {

    /* renamed from: a */
    public final int f21310a;

    /* renamed from: b */
    public final LayoutInflater f21311b;

    /* renamed from: c */
    public final CheckedTextView f21312c;

    /* renamed from: d */
    public final CheckedTextView f21313d;

    /* renamed from: e */
    public final ViewOnClickListenerC8212u3 f21314e;

    /* renamed from: f */
    public final ArrayList f21315f;

    /* renamed from: g */
    public final HashMap f21316g;

    /* renamed from: h */
    public boolean f21317h;

    /* renamed from: i */
    public boolean f21318i;

    /* renamed from: j */
    public Wc2 f21319j;

    /* renamed from: k */
    public CheckedTextView[][] f21320k;

    /* renamed from: l */
    public boolean f21321l;

    public TrackSelectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setOrientation(1);
        setSaveFromParentEnabled(false);
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.selectableItemBackground});
        int resourceId = obtainStyledAttributes.getResourceId(0, 0);
        this.f21310a = resourceId;
        obtainStyledAttributes.recycle();
        LayoutInflater from = LayoutInflater.from(context);
        this.f21311b = from;
        ViewOnClickListenerC8212u3 viewOnClickListenerC8212u3 = new ViewOnClickListenerC8212u3(this, 6);
        this.f21314e = viewOnClickListenerC8212u3;
        this.f21319j = new C1750aQ(getResources());
        this.f21315f = new ArrayList();
        this.f21316g = new HashMap();
        CheckedTextView checkedTextView = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f21312c = checkedTextView;
        checkedTextView.setBackgroundResource(resourceId);
        checkedTextView.setText(2131951859);
        checkedTextView.setEnabled(false);
        checkedTextView.setFocusable(true);
        checkedTextView.setOnClickListener(viewOnClickListenerC8212u3);
        checkedTextView.setVisibility(8);
        addView(checkedTextView);
        addView(from.inflate(2131558745, (ViewGroup) this, false));
        CheckedTextView checkedTextView2 = (CheckedTextView) from.inflate(R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
        this.f21313d = checkedTextView2;
        checkedTextView2.setBackgroundResource(resourceId);
        checkedTextView2.setText(2131951858);
        checkedTextView2.setEnabled(false);
        checkedTextView2.setFocusable(true);
        checkedTextView2.setOnClickListener(viewOnClickListenerC8212u3);
        addView(checkedTextView2);
    }

    /* renamed from: a */
    public final void m10252a() {
        this.f21312c.setChecked(this.f21321l);
        boolean z = this.f21321l;
        HashMap hashMap = this.f21316g;
        this.f21313d.setChecked(!z && hashMap.size() == 0);
        for (int i = 0; i < this.f21320k.length; i++) {
            TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) hashMap.get(((Tracks.Group) this.f21315f.get(i)).getMediaTrackGroup());
            int i2 = 0;
            while (true) {
                CheckedTextView[] checkedTextViewArr = this.f21320k[i];
                if (i2 < checkedTextViewArr.length) {
                    if (trackSelectionOverride != null) {
                        this.f21320k[i][i2].setChecked(trackSelectionOverride.trackIndices.contains(Integer.valueOf(((C10642dd2) Assertions.checkNotNull(checkedTextViewArr[i2].getTag())).f43492b)));
                    } else {
                        checkedTextViewArr[i2].setChecked(false);
                    }
                    i2++;
                }
            }
        }
    }

    /* renamed from: b */
    public final void m10253b() {
        for (int childCount = getChildCount() - 1; childCount >= 3; childCount--) {
            removeViewAt(childCount);
        }
        ArrayList arrayList = this.f21315f;
        boolean isEmpty = arrayList.isEmpty();
        CheckedTextView checkedTextView = this.f21313d;
        CheckedTextView checkedTextView2 = this.f21312c;
        if (isEmpty) {
            checkedTextView2.setEnabled(false);
            checkedTextView.setEnabled(false);
            return;
        }
        checkedTextView2.setEnabled(true);
        checkedTextView.setEnabled(true);
        this.f21320k = new CheckedTextView[arrayList.size()][];
        boolean z = this.f21318i && arrayList.size() > 1;
        for (int i = 0; i < arrayList.size(); i++) {
            Tracks.Group group = (Tracks.Group) arrayList.get(i);
            boolean z2 = this.f21317h && group.isAdaptiveSupported();
            CheckedTextView[][] checkedTextViewArr = this.f21320k;
            int i2 = group.length;
            checkedTextViewArr[i] = new CheckedTextView[i2];
            C10642dd2[] c10642dd2Arr = new C10642dd2[i2];
            for (int i3 = 0; i3 < group.length; i3++) {
                c10642dd2Arr[i3] = new C10642dd2(group, i3);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                LayoutInflater layoutInflater = this.f21311b;
                if (i4 == 0) {
                    addView(layoutInflater.inflate(2131558745, (ViewGroup) this, false));
                }
                CheckedTextView checkedTextView3 = (CheckedTextView) layoutInflater.inflate((z2 || z) ? R.layout.simple_list_item_multiple_choice : R.layout.simple_list_item_single_choice, (ViewGroup) this, false);
                checkedTextView3.setBackgroundResource(this.f21310a);
                Wc2 wc2 = this.f21319j;
                C10642dd2 c10642dd2 = c10642dd2Arr[i4];
                checkedTextView3.setText(((C1750aQ) wc2).m9266c(c10642dd2.f43491a.getTrackFormat(c10642dd2.f43492b)));
                checkedTextView3.setTag(c10642dd2Arr[i4]);
                if (group.isTrackSupported(i4)) {
                    checkedTextView3.setFocusable(true);
                    checkedTextView3.setOnClickListener(this.f21314e);
                } else {
                    checkedTextView3.setFocusable(false);
                    checkedTextView3.setEnabled(false);
                }
                this.f21320k[i][i4] = checkedTextView3;
                addView(checkedTextView3);
            }
        }
        m10252a();
    }

    public boolean getIsDisabled() {
        return this.f21321l;
    }

    public Map<TrackGroup, TrackSelectionOverride> getOverrides() {
        return this.f21316g;
    }

    public void setAllowAdaptiveSelections(boolean z) {
        if (this.f21317h != z) {
            this.f21317h = z;
            m10253b();
        }
    }

    public void setAllowMultipleOverrides(boolean z) {
        if (this.f21318i != z) {
            this.f21318i = z;
            if (!z) {
                HashMap hashMap = this.f21316g;
                if (hashMap.size() > 1) {
                    HashMap hashMap2 = new HashMap();
                    int i = 0;
                    while (true) {
                        ArrayList arrayList = this.f21315f;
                        if (i >= arrayList.size()) {
                            break;
                        }
                        TrackSelectionOverride trackSelectionOverride = (TrackSelectionOverride) hashMap.get(((Tracks.Group) arrayList.get(i)).getMediaTrackGroup());
                        if (trackSelectionOverride != null && hashMap2.isEmpty()) {
                            hashMap2.put(trackSelectionOverride.mediaTrackGroup, trackSelectionOverride);
                        }
                        i++;
                    }
                    hashMap.clear();
                    hashMap.putAll(hashMap2);
                }
            }
            m10253b();
        }
    }

    public void setShowDisableOption(boolean z) {
        this.f21312c.setVisibility(z ? 0 : 8);
    }

    public void setTrackNameProvider(Wc2 wc2) {
        this.f21319j = (Wc2) Assertions.checkNotNull(wc2);
        m10253b();
    }
}
