package com.ironsource.mediationsdk.metadata;

import java.util.ArrayList;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class MetaData {

    /* renamed from: a */
    private String f36460a;

    /* renamed from: b */
    private List<String> f36461b;

    /* renamed from: c */
    private List<MetaDataValueTypes> f36462c;

    public enum MetaDataValueTypes {
        META_DATA_VALUE_STRING,
        META_DATA_VALUE_BOOLEAN,
        META_DATA_VALUE_INT,
        META_DATA_VALUE_LONG,
        META_DATA_VALUE_DOUBLE,
        META_DATA_VALUE_FLOAT
    }

    public MetaData(String str, List<String> list, List<MetaDataValueTypes> list2) {
        this.f36460a = str;
        this.f36461b = list;
        this.f36462c = list2;
    }

    public String getMetaDataKey() {
        return this.f36460a;
    }

    public List<String> getMetaDataValue() {
        return this.f36461b;
    }

    public List<MetaDataValueTypes> getMetaDataValueType() {
        return this.f36462c;
    }

    public MetaData(String str, List<String> list) {
        this.f36460a = str;
        this.f36461b = list;
        this.f36462c = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            this.f36462c.add(MetaDataValueTypes.META_DATA_VALUE_STRING);
        }
    }
}
