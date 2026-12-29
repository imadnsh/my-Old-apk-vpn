package com.facebook.hermes.intl;

import android.icu.text.RuleBasedCollator;
import com.unity3d.ads.BuildConfig;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC13032sC2;
import p000.AbstractC9028Gz0;
import p000.C10987fk0;
import p000.C9460Oz0;
import p000.C9514Pz0;
import p000.EnumC10999fo0;
import p000.EnumC11162go0;
import p000.EnumC11325ho0;
import p000.InterfaceC7539kV;
import p000.K71;
import p000.LV1;
import p000.NQ0;
import p000.Oi2;
import p000.Pi2;

@InterfaceC7539kV
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public class Collator {

    /* renamed from: a */
    public final EnumC11325ho0 f26678a;

    /* renamed from: b */
    public final EnumC11162go0 f26679b;

    /* renamed from: c */
    public final boolean f26680c;

    /* renamed from: d */
    public final String f26681d;

    /* renamed from: e */
    public final boolean f26682e;

    /* renamed from: f */
    public final EnumC10999fo0 f26683f;

    /* renamed from: g */
    public final NQ0 f26684g;

    /* renamed from: h */
    public final NQ0 f26685h;

    /* renamed from: i */
    public final K71 f26686i;

    @InterfaceC7539kV
    public Collator(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        Object obj = BuildConfig.FLAVOR;
        this.f26681d = BuildConfig.FLAVOR;
        K71 k71 = new K71(23, false);
        k71.f7670b = null;
        this.f26686i = k71;
        Map<String, Object> map2 = map;
        this.f26678a = (EnumC11325ho0) C10987fk0.m29580n0(EnumC11325ho0.class, (String) C10987fk0.m29555b(map2, "usage", 2, LV1.f8721g, "sort"));
        HashMap hashMap = new HashMap();
        hashMap.put("localeMatcher", C10987fk0.m29555b(map2, "localeMatcher", 2, LV1.f8718d, "best fit"));
        C9514Pz0 c9514Pz0 = AbstractC13032sC2.f56799c;
        Object m29555b = C10987fk0.m29555b(map2, "numeric", 1, c9514Pz0, c9514Pz0);
        hashMap.put("kn", m29555b instanceof C9514Pz0 ? m29555b : String.valueOf(((Boolean) m29555b).booleanValue()));
        hashMap.put("kf", C10987fk0.m29555b(map2, "caseFirst", 2, LV1.f8720f, c9514Pz0));
        HashMap m29572j0 = C10987fk0.m29572j0(list, hashMap, Arrays.asList("co", "kf", "kn"));
        NQ0 nq0 = (NQ0) m29572j0.get("locale");
        this.f26684g = nq0;
        this.f26685h = nq0.m4975a();
        Object m34175b = AbstractC13032sC2.m34175b(m29572j0, "co");
        this.f26681d = (String) (m34175b instanceof C9460Oz0 ? obj : m34175b);
        Object m34175b2 = AbstractC13032sC2.m34175b(m29572j0, "kn");
        if (m34175b2 instanceof C9460Oz0) {
            this.f26682e = false;
        } else {
            this.f26682e = Boolean.parseBoolean((String) m34175b2);
        }
        String m34175b3 = AbstractC13032sC2.m34175b(m29572j0, "kf");
        this.f26683f = (EnumC10999fo0) C10987fk0.m29580n0(EnumC10999fo0.class, (String) (m34175b3 instanceof C9460Oz0 ? "false" : m34175b3));
        if (this.f26678a == EnumC11325ho0.f46607b) {
            NQ0 nq02 = this.f26684g;
            nq02.m4976b();
            Oi2 oi2 = Pi2.f11805a;
            String str = oi2.containsKey("collation") ? (String) oi2.get("collation") : "collation";
            ArrayList arrayList = new ArrayList();
            String keywordValue = nq02.f10121a.getKeywordValue(str);
            if (keywordValue != null && !keywordValue.isEmpty()) {
                Collections.addAll(arrayList, keywordValue.split("-|_"));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(Pi2.m5678b((String) it.next()));
            }
            arrayList2.add(Pi2.m5678b("search"));
            this.f26684g.m4979e("co", arrayList2);
        }
        Object m29555b2 = C10987fk0.m29555b(map2, "sensitivity", 2, LV1.f8719e, c9514Pz0);
        if (!(m29555b2 instanceof C9514Pz0)) {
            this.f26679b = (EnumC11162go0) C10987fk0.m29580n0(EnumC11162go0.class, (String) m29555b2);
        } else if (this.f26678a == EnumC11325ho0.f46606a) {
            this.f26679b = EnumC11162go0.f45846d;
        } else {
            this.f26679b = EnumC11162go0.f45847e;
        }
        this.f26680c = ((Boolean) C10987fk0.m29555b(map2, "ignorePunctuation", 1, c9514Pz0, Boolean.FALSE)).booleanValue();
        K71 k712 = this.f26686i;
        NQ0 nq03 = this.f26684g;
        nq03.m4976b();
        RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) android.icu.text.Collator.getInstance(nq03.f10121a);
        k712.f7670b = ruleBasedCollator;
        ruleBasedCollator.setDecomposition(17);
        if (this.f26682e) {
            ((RuleBasedCollator) k712.f7670b).setNumericCollation(true);
        }
        int ordinal = this.f26683f.ordinal();
        if (ordinal == 0) {
            ((RuleBasedCollator) k712.f7670b).setUpperCaseFirst(true);
        } else if (ordinal != 1) {
            ((RuleBasedCollator) k712.f7670b).setCaseFirstDefault();
        } else {
            ((RuleBasedCollator) k712.f7670b).setLowerCaseFirst(true);
        }
        int ordinal2 = this.f26679b.ordinal();
        if (ordinal2 == 0) {
            ((RuleBasedCollator) k712.f7670b).setStrength(0);
        } else if (ordinal2 == 1) {
            ((RuleBasedCollator) k712.f7670b).setStrength(1);
        } else if (ordinal2 == 2) {
            ((RuleBasedCollator) k712.f7670b).setStrength(0);
            ((RuleBasedCollator) k712.f7670b).setCaseLevel(true);
        } else if (ordinal2 == 3) {
            ((RuleBasedCollator) k712.f7670b).setStrength(2);
        }
        if (this.f26680c) {
            ((RuleBasedCollator) k712.f7670b).setAlternateHandlingShifted(true);
        }
    }

    @InterfaceC7539kV
    public static List<String> supportedLocalesOf(List<String> list, Map<String, Object> map) throws JSRangeErrorException {
        return ((String) C10987fk0.m29555b(map, "localeMatcher", 2, LV1.f8718d, "best fit")).equals("best fit") ? Arrays.asList(AbstractC9028Gz0.m2844B((String[]) list.toArray(new String[list.size()]))) : Arrays.asList(AbstractC9028Gz0.m2862T((String[]) list.toArray(new String[list.size()])));
    }

    @InterfaceC7539kV
    public double compare(String str, String str2) {
        return ((RuleBasedCollator) this.f26686i.f7670b).compare(str, str2);
    }

    @InterfaceC7539kV
    public Map<String, Object> resolvedOptions() throws JSRangeErrorException {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("locale", this.f26685h.m4980f().replace("-kn-true", "-kn"));
        linkedHashMap.put("usage", this.f26678a.toString());
        EnumC11162go0 enumC11162go0 = this.f26679b;
        EnumC11162go0 enumC11162go02 = EnumC11162go0.f45847e;
        if (enumC11162go0 == enumC11162go02) {
            K71 k71 = this.f26686i;
            RuleBasedCollator ruleBasedCollator = (RuleBasedCollator) k71.f7670b;
            if (ruleBasedCollator != null) {
                int strength = ruleBasedCollator.getStrength();
                enumC11162go02 = strength == 0 ? ((RuleBasedCollator) k71.f7670b).isCaseLevel() ? EnumC11162go0.f45845c : EnumC11162go0.f45843a : strength == 1 ? EnumC11162go0.f45844b : EnumC11162go0.f45846d;
            }
            linkedHashMap.put("sensitivity", enumC11162go02.toString());
        } else {
            linkedHashMap.put("sensitivity", enumC11162go0.toString());
        }
        linkedHashMap.put("ignorePunctuation", Boolean.valueOf(this.f26680c));
        linkedHashMap.put("collation", this.f26681d);
        linkedHashMap.put("numeric", Boolean.valueOf(this.f26682e));
        linkedHashMap.put("caseFirst", this.f26683f.toString());
        return linkedHashMap;
    }
}
