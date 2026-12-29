package com.ironsource;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.ironsource.mediationsdk.logger.IronLog;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
/* renamed from: com.ironsource.i1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5044i1 implements Parcelable {
    public static final Parcelable.Creator<C5044i1> CREATOR = new a();

    /* renamed from: a */
    private String f35199a;

    /* renamed from: b */
    private String f35200b;

    /* renamed from: c */
    private String f35201c;

    /* renamed from: d */
    private boolean f35202d;

    /* renamed from: e */
    private int f35203e;

    /* renamed from: f */
    private ArrayList<String> f35204f;

    /* renamed from: g */
    private ArrayList<String> f35205g;

    /* renamed from: h */
    private ArrayList<String> f35206h;

    /* renamed from: i */
    private ArrayList<String> f35207i;

    /* renamed from: j */
    private String f35208j;

    /* renamed from: k */
    private String f35209k;

    /* renamed from: l */
    private Map<String, String> f35210l;

    /* renamed from: com.ironsource.i1$a */
    public class a implements Parcelable.Creator<C5044i1> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5044i1 createFromParcel(Parcel parcel) {
            return new C5044i1(parcel, 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C5044i1[] newArray(int i) {
            return new C5044i1[i];
        }
    }

    public /* synthetic */ C5044i1(Parcel parcel, int i) {
        this(parcel);
    }

    /* renamed from: i */
    private void m21938i() {
        this.f35202d = false;
        this.f35203e = -1;
        this.f35204f = new ArrayList<>();
        this.f35205g = new ArrayList<>();
        this.f35206h = new ArrayList<>();
        this.f35207i = new ArrayList<>();
        this.f35209k = "";
        this.f35208j = "";
        this.f35210l = new HashMap();
    }

    /* renamed from: a */
    public void m21941a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            this.f35205g.remove(str);
        } else if (this.f35205g.indexOf(str) == -1) {
            this.f35205g.add(str);
        }
    }

    /* renamed from: b */
    public boolean m21946b(String str) {
        return !TextUtils.isEmpty(str) && this.f35205g.indexOf(str) > -1;
    }

    /* renamed from: c */
    public boolean m21949c(String str) {
        return !TextUtils.isEmpty(str) && this.f35207i.indexOf(str) > -1;
    }

    /* renamed from: d */
    public String m21950d() {
        return this.f35208j;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public Map<String, String> m21953e() {
        return this.f35210l;
    }

    /* renamed from: f */
    public String m21955f() {
        return this.f35209k;
    }

    /* renamed from: g */
    public void m21958g(String str) {
        this.f35208j = str;
    }

    /* renamed from: h */
    public void m21960h(String str) {
        this.f35209k = str;
    }

    /* renamed from: j */
    public boolean m21963j() {
        return this.f35202d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("shouldRestore:");
            sb.append(this.f35202d);
            sb.append(", ");
            sb.append("displayedProduct:");
            sb.append(this.f35203e);
            sb.append(", ");
            sb.append("ISReportInit:");
            sb.append(this.f35204f);
            sb.append(", ");
            sb.append("ISInitSuccess:");
            sb.append(this.f35205g);
            sb.append(", ");
            sb.append("ISAppKey");
            sb.append(this.f35208j);
            sb.append(", ");
            sb.append("ISUserId");
            sb.append(this.f35209k);
            sb.append(", ");
            sb.append("ISExtraParams");
            sb.append(this.f35210l);
            sb.append(", ");
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        try {
            parcel.writeByte(this.f35202d ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.f35203e);
            parcel.writeString(this.f35199a);
            parcel.writeString(this.f35200b);
            parcel.writeString(this.f35201c);
            parcel.writeString(this.f35208j);
            parcel.writeString(this.f35209k);
            parcel.writeString(new JSONObject(this.f35210l).toString());
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
        }
    }

    public C5044i1() {
        m21938i();
    }

    /* renamed from: d */
    public boolean m21952d(String str) {
        return !TextUtils.isEmpty(str) && this.f35204f.indexOf(str) > -1;
    }

    /* renamed from: e */
    public boolean m21954e(String str) {
        return !TextUtils.isEmpty(str) && this.f35206h.indexOf(str) > -1;
    }

    /* renamed from: f */
    public void m21956f(String str) {
        this.f35201c = str;
    }

    /* renamed from: g */
    public String m21957g() {
        return this.f35199a;
    }

    /* renamed from: h */
    public String m21959h() {
        return this.f35200b;
    }

    /* renamed from: j */
    public void m21962j(String str) {
        this.f35200b = str;
    }

    /* renamed from: b */
    public String m21944b() {
        return this.f35201c;
    }

    /* renamed from: c */
    public int m21947c() {
        return this.f35203e;
    }

    private C5044i1(Parcel parcel) {
        m21938i();
        try {
            this.f35202d = parcel.readByte() != 0;
            this.f35203e = parcel.readInt();
            this.f35199a = parcel.readString();
            this.f35200b = parcel.readString();
            this.f35201c = parcel.readString();
            this.f35208j = parcel.readString();
            this.f35209k = parcel.readString();
            this.f35210l = m21937a(parcel.readString());
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            m21938i();
        }
    }

    /* renamed from: b */
    public void m21945b(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            if (this.f35207i.indexOf(str) == -1) {
                this.f35207i.add(str);
                return;
            }
            return;
        }
        this.f35207i.remove(str);
    }

    /* renamed from: c */
    public void m21948c(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            if (this.f35204f.indexOf(str) == -1) {
                this.f35204f.add(str);
                return;
            }
            return;
        }
        this.f35204f.remove(str);
    }

    /* renamed from: d */
    public void m21951d(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (z) {
            if (this.f35206h.indexOf(str) == -1) {
                this.f35206h.add(str);
                return;
            }
            return;
        }
        this.f35206h.remove(str);
    }

    /* renamed from: a */
    public void m21942a(Map<String, String> map) {
        this.f35210l = map;
    }

    /* renamed from: a */
    public void m21943a(boolean z) {
        this.f35202d = z;
    }

    /* renamed from: a */
    public void m21940a(int i) {
        this.f35203e = i;
    }

    /* renamed from: a */
    public void m21939a() {
        this.f35203e = -1;
    }

    /* renamed from: a */
    private Map<String, String> m21937a(String str) {
        HashMap hashMap = new HashMap();
        try {
            JSONObject jsonObjectInit = IronSourceNetworkBridge.jsonObjectInit(str);
            Iterator<String> keys = jsonObjectInit.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                hashMap.put(next, jsonObjectInit.getString(next));
            }
        } catch (JSONException e) {
            C3327C4.m17884d().m17887a(e);
            IronLog.INTERNAL.error(e.toString());
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            IronLog.INTERNAL.error(th.toString());
        }
        return hashMap;
    }

    /* renamed from: i */
    public void m21961i(String str) {
        this.f35199a = str;
    }
}
