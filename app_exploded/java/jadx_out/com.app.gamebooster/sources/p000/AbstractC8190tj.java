package p000;

import java.util.ArrayList;
import java.util.Iterator;
import kotlin.enums.EnumEntries;

/* renamed from: tj */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class AbstractC8190tj {

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC12711qF0[] f57952a;

    /* renamed from: b */
    public static final C7473jU f57953b;

    /* renamed from: c */
    public static final C11197gz2 f57954c;

    static {
        L31 l31 = new L31(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmClass;)Z", 1);
        JF1 jf1 = IF1.f6249a;
        f57952a = new InterfaceC12711qF0[]{jf1.mo3772f(l31), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmConstructor;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmValueParameter;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasAnnotations", "getHasAnnotations(Lkotlin/metadata/KmTypeAlias;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "modality", "getModality(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Modality;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmClass;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "kind", "getKind(Lkotlin/metadata/KmClass;)Lkotlin/metadata/ClassKind;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isInner", "isInner(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isData", "isData(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExternal", "isExternal(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExpect", "isExpect(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isValue", "isValue(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isFunInterface", "isFunInterface(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasEnumEntries", "getHasEnumEntries(Lkotlin/metadata/KmClass;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmConstructor;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isSecondary", "isSecondary(Lkotlin/metadata/KmConstructor;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmConstructor;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "kind", "getKind(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/MemberKind;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "modality", "getModality(Lkotlin/metadata/KmFunction;)Lkotlin/metadata/Modality;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isOperator", "isOperator(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isInfix", "isInfix(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isInline", "isInline(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isTailrec", "isTailrec(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExternal", "isExternal(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExpect", "isExpect(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasNonStableParameterNames", "getHasNonStableParameterNames(Lkotlin/metadata/KmFunction;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "modality", "getModality(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/Modality;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "kind", "getKind(Lkotlin/metadata/KmProperty;)Lkotlin/metadata/MemberKind;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isVar", "isVar(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isConst", "isConst(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isLateinit", "isLateinit(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "hasConstant", "getHasConstant(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExternal", "isExternal(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isDelegated", "isDelegated(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExpect", "isExpect(Lkotlin/metadata/KmProperty;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "modality", "getModality(Lkotlin/metadata/KmPropertyAccessorAttributes;)Lkotlin/metadata/Modality;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isNotDefault", "isNotDefault(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isExternal", "isExternal(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isInline", "isInline(Lkotlin/metadata/KmPropertyAccessorAttributes;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isNullable", "isNullable(Lkotlin/metadata/KmType;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isSuspend", "isSuspend(Lkotlin/metadata/KmType;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isDefinitelyNonNull", "isDefinitelyNonNull(Lkotlin/metadata/KmType;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isReified", "isReified(Lkotlin/metadata/KmTypeParameter;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "visibility", "getVisibility(Lkotlin/metadata/KmTypeAlias;)Lkotlin/metadata/Visibility;", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "declaresDefaultValue", "getDeclaresDefaultValue(Lkotlin/metadata/KmValueParameter;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isCrossinline", "isCrossinline(Lkotlin/metadata/KmValueParameter;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isNoinline", "isNoinline(Lkotlin/metadata/KmValueParameter;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isNegated", "isNegated(Lkotlin/metadata/KmEffectExpression;)Z", 1, jf1), AbstractC9327Mm1.m4801h(AbstractC8190tj.class, "isNullCheckPredicate", "isNullCheckPredicate(Lkotlin/metadata/KmEffectExpression;)Z", 1, jf1)};
        Q80 q80 = T80.f14467c;
        AbstractC10379bz0.m10864p(q80, "HAS_ANNOTATIONS");
        C8343w2 c8343w2 = new C8343w2(q80);
        I80 i80 = I80.f6203b;
        if (c8343w2.f59474b != 1 || c8343w2.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w2, " was passed").toString());
        }
        C8343w2 c8343w22 = new C8343w2(q80);
        int i = J80.f6849b;
        if (c8343w22.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w22, " was passed").toString());
        }
        AbstractC11188gw2.m29916t(new C8343w2(q80));
        C8343w2 c8343w23 = new C8343w2(q80);
        M80 m80 = M80.f9189b;
        if (c8343w23.f59474b != 1 || c8343w23.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w23, " was passed").toString());
        }
        AbstractC11188gw2.m29881O(new C8343w2(q80));
        AbstractC11188gw2.m29899e0(new C8343w2(q80));
        C8343w2 c8343w24 = new C8343w2(q80);
        int i2 = AbstractC6582fj.f45137e;
        if (c8343w24.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w24, " was passed").toString());
        }
        AbstractC11188gw2.m29878L(C7627lj.f51761b);
        AbstractC11188gw2.m29901f0(C8056rj.f56393b);
        C6712hj c6712hj = C6712hj.f46529b;
        R80 r80 = T80.f14470f;
        AbstractC10379bz0.m10864p(r80, "CLASS_KIND");
        C13486v10 c13486v10 = EnumC7644lx.f51973e;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(c13486v10, 10));
        Iterator<E> it = c13486v10.iterator();
        while (it.hasNext()) {
            arrayList.add(((EnumC7644lx) it.next()).f51974a);
        }
        f57953b = new C7473jU(c6712hj, r80, c13486v10, arrayList);
        Q80 q802 = T80.f14471g;
        AbstractC10379bz0.m10864p(q802, "IS_INNER");
        C8343w2 c8343w25 = new C8343w2(q802);
        I80 i802 = I80.f6203b;
        if (c8343w25.f59474b != 1 || c8343w25.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w25, " was passed").toString());
        }
        Q80 q803 = T80.f14472h;
        AbstractC10379bz0.m10864p(q803, "IS_DATA");
        C8343w2 c8343w26 = new C8343w2(q803);
        if (c8343w26.f59474b != 1 || c8343w26.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w26, " was passed").toString());
        }
        Q80 q804 = T80.f14473i;
        AbstractC10379bz0.m10864p(q804, "IS_EXTERNAL_CLASS");
        C8343w2 c8343w27 = new C8343w2(q804);
        if (c8343w27.f59474b != 1 || c8343w27.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w27, " was passed").toString());
        }
        Q80 q805 = T80.f14474j;
        AbstractC10379bz0.m10864p(q805, "IS_EXPECT_CLASS");
        C8343w2 c8343w28 = new C8343w2(q805);
        if (c8343w28.f59474b != 1 || c8343w28.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w28, " was passed").toString());
        }
        Q80 q806 = T80.f14475k;
        AbstractC10379bz0.m10864p(q806, "IS_VALUE_CLASS");
        f57954c = new C11197gz2(i802, new C8343w2(q806));
        Q80 q807 = T80.f14476l;
        AbstractC10379bz0.m10864p(q807, "IS_FUN_INTERFACE");
        C8343w2 c8343w29 = new C8343w2(q807);
        if (c8343w29.f59474b != 1 || c8343w29.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w29, " was passed").toString());
        }
        Q80 q808 = T80.f14477m;
        AbstractC10379bz0.m10864p(q808, "HAS_ENUM_ENTRIES");
        C8343w2 c8343w210 = new C8343w2(q808);
        if (c8343w210.f59474b != 1 || c8343w210.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w210, " was passed").toString());
        }
        AbstractC11188gw2.m29901f0(C8119sj.f57175b);
        Q80 q809 = T80.f14478n;
        AbstractC10379bz0.m10864p(q809, "IS_SECONDARY");
        C8343w2 c8343w211 = new C8343w2(q809);
        int i3 = J80.f6849b;
        if (c8343w211.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w211, " was passed").toString());
        }
        Q80 q8010 = T80.f14479o;
        AbstractC10379bz0.m10864p(q8010, "IS_CONSTRUCTOR_WITH_NON_STABLE_PARAMETER_NAMES");
        C8343w2 c8343w212 = new C8343w2(q8010);
        if (c8343w212.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w212, " was passed").toString());
        }
        AbstractC11188gw2.m29877K(C6776ij.f47276b);
        AbstractC11188gw2.m29901f0(C7756nj.f53405b);
        AbstractC11188gw2.m29878L(C7693mj.f52653b);
        Q80 q8011 = T80.f14481q;
        AbstractC10379bz0.m10864p(q8011, "IS_OPERATOR");
        AbstractC11188gw2.m29916t(new C8343w2(q8011));
        Q80 q8012 = T80.f14482r;
        AbstractC10379bz0.m10864p(q8012, "IS_INFIX");
        AbstractC11188gw2.m29916t(new C8343w2(q8012));
        Q80 q8013 = T80.f14483s;
        AbstractC10379bz0.m10864p(q8013, "IS_INLINE");
        AbstractC11188gw2.m29916t(new C8343w2(q8013));
        Q80 q8014 = T80.f14484t;
        AbstractC10379bz0.m10864p(q8014, "IS_TAILREC");
        AbstractC11188gw2.m29916t(new C8343w2(q8014));
        Q80 q8015 = T80.f14485u;
        AbstractC10379bz0.m10864p(q8015, "IS_EXTERNAL_FUNCTION");
        AbstractC11188gw2.m29916t(new C8343w2(q8015));
        Q80 q8016 = T80.f14486v;
        AbstractC10379bz0.m10864p(q8016, "IS_SUSPEND");
        AbstractC11188gw2.m29916t(new C8343w2(q8016));
        Q80 q8017 = T80.f14487w;
        AbstractC10379bz0.m10864p(q8017, "IS_EXPECT_FUNCTION");
        AbstractC11188gw2.m29916t(new C8343w2(q8017));
        Q80 q8018 = T80.f14488x;
        AbstractC10379bz0.m10864p(q8018, "IS_FUNCTION_WITH_NON_STABLE_PARAMETER_NAMES");
        AbstractC11188gw2.m29916t(new C8343w2(q8018));
        AbstractC11188gw2.m29901f0(C7827oj.f54235b);
        AbstractC11188gw2.m29878L(C7488jj.f50278b);
        AbstractC11188gw2.m29877K(C6647gj.f45777b);
        Q80 q8019 = T80.f14489y;
        AbstractC10379bz0.m10864p(q8019, "IS_VAR");
        C8343w2 c8343w213 = new C8343w2(q8019);
        M80 m802 = M80.f9189b;
        if (c8343w213.f59474b != 1 || c8343w213.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w213, " was passed").toString());
        }
        Q80 q8020 = T80.f14450B;
        AbstractC10379bz0.m10864p(q8020, "IS_CONST");
        C8343w2 c8343w214 = new C8343w2(q8020);
        if (c8343w214.f59474b != 1 || c8343w214.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w214, " was passed").toString());
        }
        Q80 q8021 = T80.f14451C;
        AbstractC10379bz0.m10864p(q8021, "IS_LATEINIT");
        C8343w2 c8343w215 = new C8343w2(q8021);
        if (c8343w215.f59474b != 1 || c8343w215.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w215, " was passed").toString());
        }
        Q80 q8022 = T80.f14452D;
        AbstractC10379bz0.m10864p(q8022, "HAS_CONSTANT");
        C8343w2 c8343w216 = new C8343w2(q8022);
        if (c8343w216.f59474b != 1 || c8343w216.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w216, " was passed").toString());
        }
        Q80 q8023 = T80.f14453E;
        AbstractC10379bz0.m10864p(q8023, "IS_EXTERNAL_PROPERTY");
        C8343w2 c8343w217 = new C8343w2(q8023);
        if (c8343w217.f59474b != 1 || c8343w217.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w217, " was passed").toString());
        }
        Q80 q8024 = T80.f14454F;
        AbstractC10379bz0.m10864p(q8024, "IS_DELEGATED");
        C8343w2 c8343w218 = new C8343w2(q8024);
        if (c8343w218.f59474b != 1 || c8343w218.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w218, " was passed").toString());
        }
        Q80 q8025 = T80.f14455G;
        AbstractC10379bz0.m10864p(q8025, "IS_EXPECT_PROPERTY");
        C8343w2 c8343w219 = new C8343w2(q8025);
        if (c8343w219.f59474b != 1 || c8343w219.f59475c != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w219, " was passed").toString());
        }
        AbstractC11188gw2.m29901f0(C7908pj.f55003b);
        AbstractC11188gw2.m29878L(C7553kj.f51080b);
        Q80 q8026 = T80.f14459K;
        AbstractC10379bz0.m10864p(q8026, "IS_NOT_DEFAULT");
        AbstractC11188gw2.m29881O(new C8343w2(q8026));
        Q80 q8027 = T80.f14460L;
        AbstractC10379bz0.m10864p(q8027, "IS_EXTERNAL_ACCESSOR");
        AbstractC11188gw2.m29881O(new C8343w2(q8027));
        Q80 q8028 = T80.f14461M;
        AbstractC10379bz0.m10864p(q8028, "IS_INLINE_ACCESSOR");
        AbstractC11188gw2.m29881O(new C8343w2(q8028));
        int i4 = N80.f9935b;
        Q80 q8029 = T80.f14465a;
        int i5 = q8029.f13696b + 1;
        int i6 = q8029.f13697c;
        C8343w2 c8343w220 = new C8343w2(i5, i6, 1);
        if (i6 != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w220, " was passed").toString());
        }
        Q80 q8030 = T80.f14466b;
        int i7 = q8030.f13696b + 1;
        int i8 = q8030.f13697c;
        C8343w2 c8343w221 = new C8343w2(i7, i8, 1);
        if (i8 != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w221, " was passed").toString());
        }
        int i9 = AbstractC6582fj.f45137e;
        AbstractC11188gw2.m29901f0(C7976qj.f55726b);
        Q80 q8031 = T80.f14456H;
        AbstractC10379bz0.m10864p(q8031, "DECLARES_DEFAULT_VALUE");
        AbstractC11188gw2.m29899e0(new C8343w2(q8031));
        Q80 q8032 = T80.f14457I;
        AbstractC10379bz0.m10864p(q8032, "IS_CROSSINLINE");
        AbstractC11188gw2.m29899e0(new C8343w2(q8032));
        Q80 q8033 = T80.f14458J;
        AbstractC10379bz0.m10864p(q8033, "IS_NOINLINE");
        AbstractC11188gw2.m29899e0(new C8343w2(q8033));
        int i10 = AbstractC6582fj.f45137e;
        Q80 q8034 = T80.f14462N;
        AbstractC10379bz0.m10864p(q8034, "IS_NEGATED");
        C8343w2 c8343w222 = new C8343w2(q8034);
        if (c8343w222.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w222, " was passed").toString());
        }
        int i11 = AbstractC6582fj.f45137e;
        Q80 q8035 = T80.f14463O;
        AbstractC10379bz0.m10864p(q8035, "IS_NULL_CHECK_PREDICATE");
        C8343w2 c8343w223 = new C8343w2(q8035);
        if (c8343w223.f59474b != 1) {
            throw new IllegalArgumentException(AbstractC0804Lz.m4592i("BooleanFlagDelegate can work only with boolean flags (bitWidth = 1 and value = 1), but ", c8343w223, " was passed").toString());
        }
    }

    /* renamed from: a */
    public static final EnumC7644lx m34736a(C13856xH0 c13856xH0) {
        InterfaceC12711qF0 interfaceC12711qF0 = f57952a[9];
        C7473jU c7473jU = f57953b;
        c7473jU.getClass();
        AbstractC10379bz0.m10865q(interfaceC12711qF0, "property");
        return (EnumC7644lx) ((Enum) ((EnumEntries) c7473jU.f50022d).get(((InterfaceC10213ay0) ((S80) c7473jU.f50021c).mo5911d(((Number) ((L31) c7473jU.f50020b).get(c13856xH0)).intValue())).getNumber()));
    }
}
