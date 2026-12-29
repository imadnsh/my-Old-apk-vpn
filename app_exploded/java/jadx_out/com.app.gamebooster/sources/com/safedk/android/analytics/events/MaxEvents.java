package com.safedk.android.analytics.events;

import android.os.Bundle;
import com.safedk.android.utils.C5662d;
import com.safedk.android.utils.InterfaceC5664f;
import com.safedk.android.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MaxEvents extends ArrayList<C5640a> implements InterfaceC5664f {

    /* renamed from: a */
    private static final String f40721a = "MaxEvents";

    /* renamed from: b */
    private int f40722b;

    public MaxEvents() {
        this.f40722b = 10;
    }

    public MaxEvents(int capacity) {
        this.f40722b = 10;
        this.f40722b = capacity;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public boolean add(C5640a c5640a) {
        if (size() >= this.f40722b) {
            remove(0);
        }
        return super.add(c5640a);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i, C5640a c5640a) {
        super.add(i, c5640a);
    }

    /* renamed from: a */
    public ArrayList<Bundle> m26612a() {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        Iterator<C5640a> it = iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().m26628g());
        }
        Logger.m26788d(f40721a, "MaxEvents toBundle : ", arrayList.toString());
        return arrayList;
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        StringBuilder sb = new StringBuilder();
        Iterator<C5640a> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next().toString() + ",");
        }
        return sb.toString();
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: i */
    public JSONObject mo25502i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("capacity", this.f40722b);
        jSONObject.put("maxEvents", C5662d.m26836a(this));
        return jSONObject;
    }

    @Override // com.safedk.android.utils.InterfaceC5664f
    /* renamed from: a */
    public void mo25494a(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            this.f40722b = jSONObject.optInt("capacity", 10);
            JSONArray optJSONArray = jSONObject.optJSONArray("maxEvents");
            if (optJSONArray != null) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C5640a c5640a = new C5640a();
                    c5640a.mo25494a(optJSONArray.getJSONObject(i));
                    add(c5640a);
                }
            }
        }
    }
}
