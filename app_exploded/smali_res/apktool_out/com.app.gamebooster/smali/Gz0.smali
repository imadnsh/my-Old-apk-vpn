.class public abstract LGz0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Z = false

.field public static final b:LPU;

.field public static final c:[Ljava/lang/String;

.field public static final d:[I

.field public static final e:[I

.field public static final f:[I

.field public static final g:[I

.field public static final h:[I

.field public static final i:[I

.field public static final j:Lr20;

.field public static volatile k:Z = true


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 3

    new-instance v0, LPU;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LGz0;->b:LPU;

    const-string v0, "audio/mpeg-L2"

    const-string v1, "audio/mpeg"

    const-string v2, "audio/mpeg-L1"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    sput-object v0, LGz0;->c:[Ljava/lang/String;

    const v0, 0xbb80

    const/16 v1, 0x7d00

    const v2, 0xac44

    filled-new-array {v2, v0, v1}, [I

    move-result-object v0

    sput-object v0, LGz0;->d:[I

    const/16 v0, 0xe

    new-array v1, v0, [I

    fill-array-data v1, :array_0

    sput-object v1, LGz0;->e:[I

    new-array v1, v0, [I

    fill-array-data v1, :array_1

    sput-object v1, LGz0;->f:[I

    new-array v1, v0, [I

    fill-array-data v1, :array_2

    sput-object v1, LGz0;->g:[I

    new-array v1, v0, [I

    fill-array-data v1, :array_3

    sput-object v1, LGz0;->h:[I

    new-array v0, v0, [I

    fill-array-data v0, :array_4

    sput-object v0, LGz0;->i:[I

    new-instance v0, Lr20;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LGz0;->j:Lr20;

    return-void

    :array_0
    .array-data 4
        0x7d00
        0xfa00
        0x17700
        0x1f400
        0x27100
        0x2ee00
        0x36b00
        0x3e800
        0x46500
        0x4e200
        0x55f00
        0x5dc00
        0x65900
        0x6d600
    .end array-data

    :array_1
    .array-data 4
        0x7d00
        0xbb80
        0xdac0
        0xfa00
        0x13880
        0x17700
        0x1b580
        0x1f400
        0x23280
        0x27100
        0x2af80
        0x2ee00
        0x36b00
        0x3e800
    .end array-data

    :array_2
    .array-data 4
        0x7d00
        0xbb80
        0xdac0
        0xfa00
        0x13880
        0x17700
        0x1b580
        0x1f400
        0x27100
        0x2ee00
        0x36b00
        0x3e800
        0x4e200
        0x5dc00
    .end array-data

    :array_3
    .array-data 4
        0x7d00
        0x9c40
        0xbb80
        0xdac0
        0xfa00
        0x13880
        0x17700
        0x1b580
        0x1f400
        0x27100
        0x2ee00
        0x36b00
        0x3e800
        0x4e200
    .end array-data

    :array_4
    .array-data 4
        0x1f40
        0x3e80
        0x5dc0
        0x7d00
        0x9c40
        0xbb80
        0xdac0
        0xfa00
        0x13880
        0x17700
        0x1b580
        0x1f400
        0x23280
        0x27100
    .end array-data
.end method

.method public static A([Ljava/lang/String;)LbA2;
    .locals 8

    new-instance v0, LbA2;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LbA2;-><init>(I)V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, p0, v3

    invoke-static {v4}, LQF0;->v(Ljava/lang/String;)LNQ0;

    move-result-object v4

    invoke-static {}, Landroid/icu/util/ULocale;->getAvailableLocales()[Landroid/icu/util/ULocale;

    move-result-object v5

    invoke-virtual {v4}, LNQ0;->b()V

    new-instance v6, Landroid/icu/util/ULocale$Builder;

    invoke-direct {v6}, Landroid/icu/util/ULocale$Builder;-><init>()V

    iget-object v7, v4, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v6, v7}, Landroid/icu/util/ULocale$Builder;->setLocale(Landroid/icu/util/ULocale;)Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v6}, Landroid/icu/util/ULocale$Builder;->clearExtensions()Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v6}, Landroid/icu/util/ULocale$Builder;->build()Landroid/icu/util/ULocale;

    move-result-object v6

    filled-new-array {v6}, [Landroid/icu/util/ULocale;

    move-result-object v6

    const/4 v7, 0x1

    new-array v7, v7, [Z

    invoke-static {v6, v5, v7}, Landroid/icu/util/ULocale;->acceptLanguage([Landroid/icu/util/ULocale;[Landroid/icu/util/ULocale;[Z)Landroid/icu/util/ULocale;

    move-result-object v5

    aget-boolean v6, v7, v2

    if-nez v6, :cond_0

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_1

    new-instance p0, LNQ0;

    invoke-direct {p0, v5}, LNQ0;-><init>(Landroid/icu/util/ULocale;)V

    iput-object p0, v0, LbA2;->b:Ljava/lang/Object;

    invoke-virtual {v4}, LNQ0;->d()Ljava/util/HashMap;

    move-result-object p0

    iput-object p0, v0, LbA2;->a:Ljava/lang/Object;

    return-object v0

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    new-instance p0, LNQ0;

    sget-object v1, Landroid/icu/util/ULocale$Category;->FORMAT:Landroid/icu/util/ULocale$Category;

    invoke-static {v1}, Landroid/icu/util/ULocale;->getDefault(Landroid/icu/util/ULocale$Category;)Landroid/icu/util/ULocale;

    move-result-object v1

    invoke-direct {p0, v1}, LNQ0;-><init>(Landroid/icu/util/ULocale;)V

    iput-object p0, v0, LbA2;->b:Ljava/lang/Object;

    return-object v0
.end method

.method public static B([Ljava/lang/String;)[Ljava/lang/String;
    .locals 8

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, p0, v3

    invoke-static {v4}, LQF0;->v(Ljava/lang/String;)LNQ0;

    move-result-object v5

    invoke-static {}, Landroid/icu/util/ULocale;->getAvailableLocales()[Landroid/icu/util/ULocale;

    move-result-object v6

    invoke-virtual {v5}, LNQ0;->b()V

    new-instance v7, Landroid/icu/util/ULocale$Builder;

    invoke-direct {v7}, Landroid/icu/util/ULocale$Builder;-><init>()V

    iget-object v5, v5, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v7, v5}, Landroid/icu/util/ULocale$Builder;->setLocale(Landroid/icu/util/ULocale;)Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v7}, Landroid/icu/util/ULocale$Builder;->clearExtensions()Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v7}, Landroid/icu/util/ULocale$Builder;->build()Landroid/icu/util/ULocale;

    move-result-object v5

    filled-new-array {v5}, [Landroid/icu/util/ULocale;

    move-result-object v5

    const/4 v7, 0x1

    new-array v7, v7, [Z

    invoke-static {v5, v6, v7}, Landroid/icu/util/ULocale;->acceptLanguage([Landroid/icu/util/ULocale;[Landroid/icu/util/ULocale;[Z)Landroid/icu/util/ULocale;

    move-result-object v5

    aget-boolean v6, v7, v2

    if-nez v6, :cond_0

    if-eqz v5, :cond_0

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_1
    if-eqz v5, :cond_1

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p0

    new-array p0, p0, [Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    return-object p0
.end method

.method public static final C(Ljava/lang/String;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;
    .locals 7

    invoke-static {p0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v6, Lrx;

    invoke-direct {v6, p0}, Lrx;-><init>(Ljava/lang/String;)V

    invoke-interface {p2, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LCQ1;

    sget-object v3, LH12;->f:LH12;

    iget-object p2, v6, Lrx;->c:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {p1}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LCQ1;-><init>(Ljava/lang/String;LQF0;ILjava/util/List;Lrx;)V

    return-object v1

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Blank serial names are prohibited"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final D(Ljava/lang/String;LQF0;[LAQ1;Lkotlin/jvm/functions/Function1;)LCQ1;
    .locals 7

    const-string v0, "serialName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LH12;->f:LH12;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v6, Lrx;

    invoke-direct {v6, p0}, Lrx;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LCQ1;

    iget-object p3, v6, Lrx;->c:Ljava/util/ArrayList;

    invoke-virtual {p3}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {p2}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, LCQ1;-><init>(Ljava/lang/String;LQF0;ILjava/util/List;Lrx;)V

    return-object v1

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "For StructureKind.CLASS please use \'buildClassSerialDescriptor\' instead"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Blank serial names are prohibited"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static E(Ljava/lang/String;LQF0;[LAQ1;)LCQ1;
    .locals 7

    const-string v0, "serialName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LH12;->f:LH12;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v6, Lrx;

    invoke-direct {v6, p0}, Lrx;-><init>(Ljava/lang/String;)V

    new-instance v1, LCQ1;

    iget-object v0, v6, Lrx;->c:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {p2}, Lli;->P0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v1 .. v6}, LCQ1;-><init>(Ljava/lang/String;LQF0;ILjava/util/List;Lrx;)V

    return-object v1

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "For StructureKind.CLASS please use \'buildClassSerialDescriptor\' instead"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Blank serial names are prohibited"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final F(F)I
    .locals 2

    float-to-double v0, p0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-float p0, v0

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    return p0
.end method

.method public static G(Landroid/content/res/AssetFileDescriptor;)V
    .locals 6

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_7

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v0

    const-wide/16 v4, -0x1

    cmp-long v0, v0, v4

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "AssetFileDescriptor should have valid length"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_1
    :goto_0
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    move-result-wide v0

    cmp-long v0, v0, v4

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getDeclaredLength()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-ltz v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "AssetFileDescriptor should have valid declared length"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    :goto_1
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v0

    cmp-long v0, v0, v4

    if-nez v0, :cond_5

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getStartOffset()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "AssetFileDescriptor offset should be 0 for unknown length"

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_5
    :goto_2
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v0

    cmp-long p0, v0, v4

    if-eqz p0, :cond_6

    return-void

    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string v0, "AssetFileDescriptor should have known length"

    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "AssetFileDescriptor offset should be >= 0"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final H(LXB;)LSG;
    .locals 1

    check-cast p0, LfC;

    iget-object p0, p0, LfC;->R:LHG;

    new-instance v0, LzG1;

    invoke-direct {v0, p0}, LzG1;-><init>(LHG;)V

    return-object v0
.end method

.method public static final I(Landroid/content/Context;)LJb0;
    .locals 4

    new-instance v0, LJb0;

    new-instance v1, LB9;

    invoke-direct {v1, p0}, LB9;-><init>(Landroid/content/Context;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_0

    sget-object v2, Lpc0;->a:Lpc0;

    invoke-virtual {v2, p0}, Lpc0;->a(Landroid/content/Context;)I

    move-result p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    new-instance v2, LC9;

    invoke-direct {v2, p0}, LC9;-><init>(I)V

    invoke-direct {v0, v1, v2}, LJb0;-><init>(LB9;LC9;)V

    return-object v0
.end method

.method public static J(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    const-string v0, "app_widget_event_ctx"

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    const-string v0, "base_url"

    const/4 v1, 0x0

    invoke-interface {p0, v0, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const-string v2, "auth_token"

    invoke-interface {p0, v2, v1}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    const-string v3, "global_props_json"

    const-string/jumbo v4, "{}"

    invoke-interface {p0, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_2

    goto :goto_0

    :cond_2
    move-object v4, p0

    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result p0

    if-nez p0, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result p0

    if-nez p0, :cond_4

    goto :goto_1

    :cond_4
    new-instance v1, LMs2;

    invoke-direct {v1, v0, v2, v4}, LMs2;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    if-nez v1, :cond_5

    return-void

    :cond_5
    iget-object p0, v1, LMs2;->c:Ljava/lang/String;

    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_2
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p0

    if-nez p0, :cond_6

    goto :goto_3

    :cond_6
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :goto_3
    check-cast v0, Lorg/json/JSONObject;

    const-string p0, "identifier"

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "emitter"

    const-string p1, "mobile_client"

    invoke-virtual {v0, p0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "widget_type"

    invoke-virtual {v0, p0, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    const-string p1, "group_name"

    const-string p2, "user_behaviors"

    invoke-virtual {p0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "name"

    const-string p2, "feature_used"

    invoke-virtual {p0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "timestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {p0, p1, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string p1, "props_ver"

    const-string p2, "v1"

    invoke-virtual {p0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "props"

    invoke-virtual {p0, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    new-instance p2, Lorg/json/JSONArray;

    invoke-direct {p2}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {p2, p0}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    move-result-object p0

    const-string p2, "events"

    invoke-virtual {p1, p2, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "toString(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lj72;

    const/4 p2, 0x5

    invoke-direct {p1, p2, v1, p0}, Lj72;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance p0, LFz0;

    invoke-direct {p0, p1}, LFz0;-><init>(Lte0;)V

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public static K(LFB1;)LcZ0;
    .locals 3

    instance-of v0, p0, LiD0;

    const-string v1, "desc"

    const-string v2, "name"

    if-eqz v0, :cond_0

    check-cast p0, LiD0;

    iget-object v0, p0, LiD0;->f:Ljava/lang/String;

    iget-object p0, p0, LiD0;->g:Ljava/lang/String;

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LcZ0;

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, LcZ0;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_0
    instance-of v0, p0, LhD0;

    if-eqz v0, :cond_1

    check-cast p0, LhD0;

    iget-object v0, p0, LhD0;->f:Ljava/lang/String;

    iget-object p0, p0, LhD0;->g:Ljava/lang/String;

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LcZ0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v0, 0x23

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, LcZ0;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_1
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static L()[Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, Ljava/util/Locale;->getAvailableLocales()[Ljava/util/Locale;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    invoke-virtual {v4}, Ljava/util/Locale;->toLanguageTag()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    return-object v0
.end method

.method public static M(Landroid/content/Context;Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
    .locals 1

    :try_start_0
    sget-boolean v0, LGz0;->k:Z

    if-eqz v0, :cond_1

    invoke-static {p1, p2, p3}, LGz0;->S(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/NoClassDefFoundError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroid/content/res/Resources$NotFoundException; {:try_start_0 .. :try_end_0} :catch_2

    return-object p0

    :catch_0
    move-exception p3

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_0

    invoke-virtual {p1, p2}, Landroid/content/Context;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0

    :cond_0
    throw p3

    :catch_1
    const/4 p0, 0x0

    sput-boolean p0, LGz0;->k:Z

    :catch_2
    :cond_1
    if-eqz p3, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p3

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    sget-object p1, LcI1;->a:Ljava/lang/ThreadLocal;

    invoke-virtual {p0, p2, p3}, Landroid/content/res/Resources;->getDrawable(ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method public static final N(Ls3;Lpe2;ILkotlin/jvm/functions/Function1;)Landroid/content/Intent;
    .locals 3

    instance-of v0, p0, LKZ1;

    const-string v1, ""

    if-eqz v0, :cond_1

    check-cast p0, LKZ1;

    iget-object v0, p0, LKZ1;->b:Li31;

    invoke-interface {p3, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Li31;

    invoke-static {p0, p3}, LGz0;->Q(LKZ1;Li31;)Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p3

    if-nez p3, :cond_0

    const/4 p3, 0x5

    invoke-static {p1, p2, p3, v1}, LZI;->q(Lpe2;IILjava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    :cond_0
    return-object p0

    :cond_1
    instance-of p3, p0, LFI0;

    if-eqz p3, :cond_3

    iget-object p0, p1, Lpe2;->n:Landroid/content/ComponentName;

    if-eqz p0, :cond_2

    iget p3, p1, Lpe2;->b:I

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v0, p0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "ACTION_TRIGGER_LAMBDA"

    invoke-virtual {p0, v0}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "EXTRA_ACTION_KEY"

    const/4 v2, 0x0

    invoke-virtual {p0, v0, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v0, "EXTRA_APPWIDGET_ID"

    invoke-virtual {p0, v0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p0

    new-instance p3, Landroid/content/Intent;

    iget-object v0, p1, Lpe2;->a:Landroid/content/Context;

    const-class v2, Landroidx/glance/appwidget/action/InvisibleActionTrampolineActivity;

    invoke-direct {p3, v0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/4 v0, 0x2

    invoke-static {p1, p2, v0, v1}, LZI;->q(Lpe2;IILjava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p3, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    const-string p1, "ACTION_TYPE"

    const-string p2, "BROADCAST"

    invoke-virtual {p3, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "ACTION_INTENT"

    invoke-virtual {p3, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    return-object p3

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "In order to use LambdaAction, actionBroadcastReceiver must be provided"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Cannot create fill-in Intent for action type: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static O(I)I
    .locals 7

    const/high16 v0, -0x200000

    and-int v1, p0, v0

    const/4 v2, -0x1

    if-ne v1, v0, :cond_c

    ushr-int/lit8 v0, p0, 0x13

    const/4 v1, 0x3

    and-int/2addr v0, v1

    const/4 v3, 0x1

    if-ne v0, v3, :cond_0

    goto/16 :goto_3

    :cond_0
    ushr-int/lit8 v4, p0, 0x11

    and-int/2addr v4, v1

    if-nez v4, :cond_1

    goto :goto_3

    :cond_1
    ushr-int/lit8 v5, p0, 0xc

    const/16 v6, 0xf

    and-int/2addr v5, v6

    if-eqz v5, :cond_c

    if-ne v5, v6, :cond_2

    goto :goto_3

    :cond_2
    ushr-int/lit8 v6, p0, 0xa

    and-int/2addr v6, v1

    if-ne v6, v1, :cond_3

    goto :goto_3

    :cond_3
    sget-object v2, LGz0;->d:[I

    aget v2, v2, v6

    const/4 v6, 0x2

    if-ne v0, v6, :cond_4

    div-int/lit8 v2, v2, 0x2

    goto :goto_0

    :cond_4
    if-nez v0, :cond_5

    div-int/lit8 v2, v2, 0x4

    :cond_5
    :goto_0
    ushr-int/lit8 p0, p0, 0x9

    and-int/2addr p0, v3

    if-ne v4, v1, :cond_7

    if-ne v0, v1, :cond_6

    sget-object v0, LGz0;->e:[I

    sub-int/2addr v5, v3

    aget v0, v0, v5

    goto :goto_1

    :cond_6
    sget-object v0, LGz0;->f:[I

    sub-int/2addr v5, v3

    aget v0, v0, v5

    :goto_1
    mul-int/lit8 v0, v0, 0xc

    div-int/2addr v0, v2

    add-int/2addr v0, p0

    mul-int/lit8 v0, v0, 0x4

    return v0

    :cond_7
    if-ne v0, v1, :cond_9

    if-ne v4, v6, :cond_8

    sget-object v6, LGz0;->g:[I

    sub-int/2addr v5, v3

    aget v5, v6, v5

    goto :goto_2

    :cond_8
    sget-object v6, LGz0;->h:[I

    sub-int/2addr v5, v3

    aget v5, v6, v5

    goto :goto_2

    :cond_9
    sget-object v6, LGz0;->i:[I

    sub-int/2addr v5, v3

    aget v5, v6, v5

    :goto_2
    const/16 v6, 0x90

    if-ne v0, v1, :cond_a

    invoke-static {v5, v6, v2, p0}, LMm1;->e(IIII)I

    move-result p0

    return p0

    :cond_a
    if-ne v4, v3, :cond_b

    const/16 v6, 0x48

    :cond_b
    invoke-static {v6, v5, v2, p0}, LMm1;->e(IIII)I

    move-result p0

    return p0

    :cond_c
    :goto_3
    return v2
.end method

.method public static final P(Ls3;Lpe2;ILkotlin/jvm/functions/Function1;)Landroid/app/PendingIntent;
    .locals 6

    iget-object v0, p1, Lpe2;->a:Landroid/content/Context;

    instance-of v1, p0, LKZ1;

    const/high16 v2, 0xc000000

    const/4 v3, 0x0

    const/4 v4, 0x5

    const/4 v5, 0x0

    if-eqz v1, :cond_1

    check-cast p0, LKZ1;

    iget-object v1, p0, LKZ1;->b:Li31;

    invoke-interface {p3, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Li31;

    invoke-static {p0, p3}, LGz0;->Q(LKZ1;Li31;)Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p3

    if-nez p3, :cond_0

    const-string p3, ""

    invoke-static {p1, p2, v4, p3}, LZI;->q(Lpe2;IILjava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    :cond_0
    invoke-static {v0, v5, p0, v2, v3}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;ILandroid/os/Bundle;)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0

    :cond_1
    instance-of p3, p0, LFI0;

    if-eqz p3, :cond_3

    iget-object p0, p1, Lpe2;->n:Landroid/content/ComponentName;

    if-eqz p0, :cond_2

    iget p3, p1, Lpe2;->b:I

    new-instance v1, Landroid/content/Intent;

    invoke-direct {v1}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v1, p0}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    move-result-object p0

    const-string v1, "ACTION_TRIGGER_LAMBDA"

    invoke-virtual {p0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v1, "EXTRA_ACTION_KEY"

    invoke-virtual {p0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p0

    const-string v1, "EXTRA_APPWIDGET_ID"

    invoke-virtual {p0, v1, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    move-result-object p0

    invoke-static {p1, p2, v4, v3}, LZI;->q(Lpe2;IILjava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Intent;->setData(Landroid/net/Uri;)Landroid/content/Intent;

    invoke-static {v0, v5, p0, v2}, Landroid/app/PendingIntent;->getBroadcast(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "In order to use LambdaAction, actionBroadcastReceiver must be provided"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Cannot create PendingIntent for action type: "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static final Q(LKZ1;Li31;)Landroid/content/Intent;
    .locals 4

    instance-of v0, p0, LKZ1;

    if-eqz v0, :cond_1

    iget-object p0, p0, LKZ1;->a:Landroid/content/Intent;

    iget-object p1, p1, Li31;->a:Ljava/util/LinkedHashMap;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-interface {p1}, Ljava/util/Map;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQ3;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, v2, LQ3;->a:Ljava/lang/String;

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, v2, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    new-array p1, p1, [Lkotlin/Pair;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkotlin/Pair;

    array-length v0, p1

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkotlin/Pair;

    invoke-static {p1}, Lfk0;->i([Lkotlin/Pair;)Landroid/os/Bundle;

    move-result-object p1

    invoke-virtual {p0, p1}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    return-object p0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Action type not defined in app widget package: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static R(Lhw;LoA0;)Ljava/lang/String;
    .locals 0

    invoke-interface {p0, p1}, Lhw;->b(LoA0;)Z

    move-result p1

    if-nez p1, :cond_0

    invoke-interface {p0}, Lhw;->getDescription()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static S(Landroid/content/Context;ILandroid/content/res/Resources$Theme;)Landroid/graphics/drawable/Drawable;
    .locals 1

    if-eqz p2, :cond_0

    new-instance v0, LvF;

    invoke-direct {v0, p0}, Landroid/content/ContextWrapper;-><init>(Landroid/content/Context;)V

    iput-object p2, v0, LvF;->b:Landroid/content/res/Resources$Theme;

    invoke-virtual {p2}, Landroid/content/res/Resources$Theme;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    invoke-virtual {v0, p0}, LvF;->a(Landroid/content/res/Configuration;)V

    move-object p0, v0

    :cond_0
    invoke-static {p1, p0}, Lpe0;->y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method public static T([Ljava/lang/String;)[Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, LGz0;->L()[Ljava/lang/String;

    move-result-object v1

    array-length v2, p0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, p0, v3

    invoke-static {v4}, LQF0;->v(Ljava/lang/String;)LNQ0;

    move-result-object v5

    invoke-virtual {v5}, LNQ0;->b()V

    new-instance v6, Landroid/icu/util/ULocale$Builder;

    invoke-direct {v6}, Landroid/icu/util/ULocale$Builder;-><init>()V

    iget-object v5, v5, LNQ0;->a:Landroid/icu/util/ULocale;

    invoke-virtual {v6, v5}, Landroid/icu/util/ULocale$Builder;->setLocale(Landroid/icu/util/ULocale;)Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v6}, Landroid/icu/util/ULocale$Builder;->clearExtensions()Landroid/icu/util/ULocale$Builder;

    invoke-virtual {v6}, Landroid/icu/util/ULocale$Builder;->build()Landroid/icu/util/ULocale;

    move-result-object v5

    invoke-virtual {v5}, Landroid/icu/util/ULocale;->toLanguageTag()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v1}, LGz0;->a(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_0

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_0

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result p0

    new-array p0, p0, [Ljava/lang/String;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p0

    check-cast p0, [Ljava/lang/String;

    return-object p0
.end method

.method public static final U(Lsr2;Ljava/lang/String;Ljava/lang/Boolean;)V
    .locals 3

    sget-object v0, LQB0;->a:Low0;

    if-nez p2, :cond_0

    sget-object p2, LbC0;->INSTANCE:LbC0;

    goto :goto_0

    :cond_0
    new-instance v0, LYB0;

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-direct {v0, p2, v1, v2}, LYB0;-><init>(Ljava/lang/Object;ZLAQ1;)V

    move-object p2, v0

    :goto_0
    invoke-virtual {p0, p1, p2}, Lsr2;->U(Ljava/lang/String;LkC0;)LOB0;

    return-void
.end method

.method public static final V(Lsr2;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, LQB0;->b(Ljava/lang/String;)LkC0;

    move-result-object p2

    invoke-virtual {p0, p1, p2}, Lsr2;->U(Ljava/lang/String;LkC0;)LOB0;

    return-void
.end method

.method public static W(Landroid/content/res/AssetFileDescriptor;IZ)Ljava/lang/String;
    .locals 6

    const-string v0, "AssetFileDescriptor.getLength() should be <= "

    :try_start_0
    invoke-static {p0}, LGz0;->G(Landroid/content/res/AssetFileDescriptor;)V

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v1

    long-to-int v1, v1

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getLength()J

    move-result-wide v2

    int-to-long v4, p1

    cmp-long v2, v2, v4

    if-lez v2, :cond_1

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, Landroidx/javascriptengine/common/LengthLimitExceededException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p2

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_1
    move p1, v1

    :goto_0
    new-array v0, p1, [B

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->getParcelFileDescriptor()Landroid/os/ParcelFileDescriptor;

    move-result-object v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    new-instance v2, Ljava/io/FileInputStream;

    invoke-virtual {v1}, Landroid/os/ParcelFileDescriptor;->getFileDescriptor()Ljava/io/FileDescriptor;

    move-result-object v3

    invoke-direct {v2, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/FileDescriptor;)V

    invoke-static {v2, v3}, Lio/sentry/config/a;->h(Ljava/io/FileInputStream;Ljava/io/FileDescriptor;)Ljava/io/FileInputStream;

    move-result-object v2

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    if-ge v4, p1, :cond_3

    sub-int v5, p1, v4

    invoke-virtual {v2, v0, v4, v5}, Ljava/io/InputStream;->read([BII)I

    move-result v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-gez v5, :cond_2

    goto :goto_2

    :cond_2
    add-int/2addr v4, v5

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_3
    :goto_2
    if-ne v4, p1, :cond_6

    :try_start_2
    invoke-virtual {v1}, Landroid/os/ParcelFileDescriptor;->close()V

    if-eqz p2, :cond_5

    add-int/lit8 p1, p1, -0x1

    :goto_3
    if-ltz p1, :cond_4

    aget-byte p2, v0, p1

    and-int/lit8 p2, p2, -0x40

    const/16 v1, -0x80

    if-ne p2, v1, :cond_5

    add-int/lit8 p1, p1, -0x1

    goto :goto_3

    :cond_4
    const/4 p1, -0x1

    :cond_5
    new-instance p2, Ljava/lang/String;

    sget-object v1, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {p2, v0, v3, p1, v1}, Ljava/lang/String;-><init>([BIILjava/nio/charset/Charset;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->close()V

    return-object p2

    :cond_6
    :try_start_3
    new-instance p2, Ljava/io/IOException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Couldn\'t read "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " bytes from the AssetFileDescriptor"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_4
    if-eqz v1, :cond_7

    :try_start_4
    invoke-virtual {v1}, Landroid/os/ParcelFileDescriptor;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception p2

    :try_start_5
    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_7
    :goto_5
    throw p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_6
    invoke-virtual {p0}, Landroid/content/res/AssetFileDescriptor;->close()V

    throw p1
.end method

.method public static X(Lh11;ZLHu0;ZLte0;)Lh11;
    .locals 7

    instance-of v0, p2, LNu0;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    move-object v4, p2

    check-cast v4, LNu0;

    new-instance v1, LkP1;

    move v2, p1

    move v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, LkP1;-><init>(ZLs31;LNu0;ZLte0;)V

    goto :goto_0

    :cond_0
    move v2, p1

    move v5, p3

    move-object v6, p4

    if-nez p2, :cond_1

    new-instance v1, LkP1;

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, LkP1;-><init>(ZLs31;LNu0;ZLte0;)V

    goto :goto_0

    :cond_1
    new-instance p1, LlP1;

    invoke-direct {p1, p2, v2, v5, v6}, LlP1;-><init>(LHu0;ZZLte0;)V

    sget-object p2, Le11;->a:Le11;

    invoke-static {p2, p1}, Luh0;->m(Lh11;LHe0;)Lh11;

    move-result-object v1

    :goto_0
    invoke-interface {p0, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final Y(Ljg1;ILjava/lang/Object;)V
    .locals 3

    iget-object v0, p0, Ljg1;->j:[Ljava/lang/Object;

    iget v1, p0, Ljg1;->k:I

    iget-object v2, p0, Ljg1;->f:[LS80;

    iget p0, p0, Ljg1;->g:I

    add-int/lit8 p0, p0, -0x1

    aget-object p0, v2, p0

    iget p0, p0, LS80;->c:I

    sub-int/2addr v1, p0

    add-int/2addr v1, p1

    aput-object p2, v0, v1

    return-void
.end method

.method public static final Z(Ljg1;ILjava/lang/Object;ILjava/lang/Object;)V
    .locals 3

    iget v0, p0, Ljg1;->k:I

    iget-object v1, p0, Ljg1;->f:[LS80;

    iget v2, p0, Ljg1;->g:I

    add-int/lit8 v2, v2, -0x1

    aget-object v1, v1, v2

    iget v1, v1, LS80;->c:I

    sub-int/2addr v0, v1

    iget-object p0, p0, Ljg1;->j:[Ljava/lang/Object;

    add-int/2addr p1, v0

    aput-object p2, p0, p1

    add-int/2addr v0, p3

    aput-object p4, p0, v0

    return-void
.end method

.method public static a(Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    :goto_0
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p0}, Ljava/util/List;->indexOf(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-le v0, v1, :cond_0

    return-object p0

    :cond_0
    const-string v0, "-"

    invoke-virtual {p0, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0

    if-gez v0, :cond_1

    const-string p0, ""

    return-object p0

    :cond_1
    const/4 v1, 0x2

    if-lt v0, v1, :cond_2

    add-int/lit8 v1, v0, -0x2

    invoke-virtual {p0, v1}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v2, 0x2d

    if-ne v1, v2, :cond_2

    add-int/lit8 v0, v0, -0x2

    :cond_2
    const/4 v1, 0x0

    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    goto :goto_0
.end method

.method public static final a0(IILAQ1;)V
    .locals 4

    const-string v0, "descriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    not-int p0, p0

    and-int/2addr p0, p1

    const/4 p1, 0x0

    move v1, p1

    :goto_0
    const/16 v2, 0x20

    if-ge v1, v2, :cond_1

    and-int/lit8 v2, p0, 0x1

    if-eqz v2, :cond_0

    invoke-interface {p2, v1}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    ushr-int/lit8 p0, p0, 0x1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    new-instance p0, Lkotlinx/serialization/MissingFieldException;

    invoke-interface {p2}, LAQ1;->i()Ljava/lang/String;

    move-result-object p2

    const-string v1, "serialName"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Field \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    const-string v2, "\' is required for type with serial name \'"

    const-string v3, "\', but it was missing"

    invoke-static {v1, p1, v2, p2, v3}, LxM;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Fields "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " are required for type with serial name \'"

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "\', but they were missing"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_1
    const/4 p2, 0x0

    invoke-direct {p0, v0, p1, p2}, Lkotlinx/serialization/MissingFieldException;-><init>(Ljava/util/List;Ljava/lang/String;Lkotlinx/serialization/MissingFieldException;)V

    throw p0
.end method

.method public static final b(Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 11

    check-cast p2, LfC;

    const v0, -0x8ed3d8b

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    iget-object v0, p2, LfC;->x:LHx0;

    invoke-virtual {p2}, LfC;->l()Lsn1;

    move-result-object v1

    const/16 v2, 0xc9

    sget-object v3, LgC;->b:Lhf1;

    invoke-virtual {p2, v2, v3}, LfC;->U(ILhf1;)V

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    sget-object v3, LWB;->a:LZ81;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    move-object v2, v4

    goto :goto_0

    :cond_0
    const-string v3, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LEl2;

    :goto_0
    iget-object v3, p0, Lfv1;->a:Ldv1;

    invoke-virtual {v3, p0, v2}, Ldv1;->c(Lfv1;LEl2;)LEl2;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {p2, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    iget-boolean v6, p2, LfC;->S:Z

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v6, :cond_5

    iget-boolean v2, p0, Lfv1;->f:Z

    if-nez v2, :cond_2

    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    :cond_2
    check-cast v1, Lrn1;

    invoke-virtual {v1, v3, v5}, Lrn1;->b(Ldv1;LEl2;)Lrn1;

    move-result-object v1

    :cond_3
    iput-boolean v7, p2, LfC;->J:Z

    :cond_4
    move v2, v8

    goto :goto_4

    :cond_5
    iget-object v6, p2, LfC;->G:LfW1;

    iget v9, v6, LfW1;->g:I

    iget-object v10, v6, LfW1;->b:[I

    invoke-virtual {v6, v9, v10}, LfW1;->b(I[I)Ljava/lang/Object;

    move-result-object v6

    const-string v9, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    invoke-static {v6, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lsn1;

    invoke-virtual {p2}, LfC;->A()Z

    move-result v9

    if-eqz v9, :cond_6

    if-nez v2, :cond_7

    :cond_6
    iget-boolean v9, p0, Lfv1;->f:Z

    if-nez v9, :cond_a

    invoke-interface {v1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_7

    goto :goto_2

    :cond_7
    if-eqz v2, :cond_8

    iget-boolean v2, p2, LfC;->w:Z

    if-nez v2, :cond_8

    goto :goto_1

    :cond_8
    iget-boolean v2, p2, LfC;->w:Z

    if-eqz v2, :cond_9

    goto :goto_3

    :cond_9
    :goto_1
    move-object v1, v6

    goto :goto_3

    :cond_a
    :goto_2
    check-cast v1, Lrn1;

    invoke-virtual {v1, v3, v5}, Lrn1;->b(Ldv1;LEl2;)Lrn1;

    move-result-object v1

    :goto_3
    iget-boolean v2, p2, LfC;->y:Z

    if-nez v2, :cond_b

    if-eq v6, v1, :cond_4

    :cond_b
    move v2, v7

    :goto_4
    if-eqz v2, :cond_c

    iget-boolean v3, p2, LfC;->S:Z

    if-nez v3, :cond_c

    invoke-virtual {p2, v1}, LfC;->J(Lsn1;)V

    :cond_c
    iget-boolean v3, p2, LfC;->w:Z

    invoke-virtual {v0, v3}, LHx0;->c(I)V

    iput-boolean v2, p2, LfC;->w:Z

    iput-object v1, p2, LfC;->K:Lsn1;

    const/16 v2, 0xca

    sget-object v3, LgC;->c:Lhf1;

    invoke-virtual {p2, v3, v2, v8, v1}, LfC;->S(Ljava/lang/Object;IILjava/lang/Object;)V

    shr-int/lit8 v1, p3, 0x3

    and-int/lit8 v1, v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p1, p2, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v8}, LfC;->p(Z)V

    invoke-virtual {p2, v8}, LfC;->p(Z)V

    invoke-virtual {v0}, LHx0;->b()I

    move-result v0

    if-eqz v0, :cond_d

    goto :goto_5

    :cond_d
    move v7, v8

    :goto_5
    iput-boolean v7, p2, LfC;->w:Z

    iput-object v4, p2, LfC;->K:Lsn1;

    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_e

    new-instance v0, Lyd;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, p3, v1}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final b0(LJQ;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 10

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitAncestors called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    :goto_0
    if-eqz p0, :cond_e

    iget-object v1, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {v1}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v1

    const/high16 v2, 0x40000

    and-int/2addr v1, v2

    const/4 v3, 0x0

    if-eqz v1, :cond_c

    :goto_1
    if-eqz v0, :cond_c

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v1

    and-int/2addr v1, v2

    if-eqz v1, :cond_b

    move-object v1, v0

    move-object v4, v3

    :goto_2
    if-eqz v1, :cond_b

    instance-of v5, v1, Lze2;

    const/4 v6, 0x1

    if-eqz v5, :cond_2

    check-cast v1, Lze2;

    invoke-interface {v1}, Lze2;->c()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {p1, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {p2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    :cond_1
    if-nez v6, :cond_a

    goto/16 :goto_7

    :cond_2
    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/2addr v5, v2

    const/4 v7, 0x0

    if-eqz v5, :cond_3

    move v5, v6

    goto :goto_3

    :cond_3
    move v5, v7

    :goto_3
    if-eqz v5, :cond_a

    instance-of v5, v1, LLQ;

    if-eqz v5, :cond_a

    move-object v5, v1

    check-cast v5, LLQ;

    iget-object v5, v5, LLQ;->b:Lg11;

    move v8, v7

    :goto_4
    if-eqz v5, :cond_9

    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v9

    and-int/2addr v9, v2

    if-eqz v9, :cond_4

    move v9, v6

    goto :goto_5

    :cond_4
    move v9, v7

    :goto_5
    if-eqz v9, :cond_8

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v6, :cond_5

    move-object v1, v5

    goto :goto_6

    :cond_5
    if-nez v4, :cond_6

    new-instance v4, LX31;

    const/16 v9, 0x10

    new-array v9, v9, [Lg11;

    invoke-direct {v4, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v1, :cond_7

    invoke-virtual {v4, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v3

    :cond_7
    invoke-virtual {v4, v5}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_6
    invoke-virtual {v5}, Lg11;->getChild$ui()Lg11;

    move-result-object v5

    goto :goto_4

    :cond_9
    if-ne v8, v6, :cond_a

    goto :goto_2

    :cond_a
    invoke-static {v4}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_2

    :cond_b
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto :goto_1

    :cond_c
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    if-eqz p0, :cond_d

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_d

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_d
    move-object v0, v3

    goto/16 :goto_0

    :cond_e
    :goto_7
    return-void
.end method

.method public static final c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V
    .locals 8

    check-cast p2, LfC;

    const v0, 0x18bf8a0a

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    iget-object v0, p2, LfC;->x:LHx0;

    invoke-virtual {p2}, LfC;->l()Lsn1;

    move-result-object v1

    const/16 v2, 0xc9

    sget-object v3, LgC;->b:Lhf1;

    invoke-virtual {p2, v2, v3}, LfC;->U(ILhf1;)V

    iget-boolean v2, p2, LfC;->S:Z

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    sget-object v2, Lrn1;->d:Lrn1;

    invoke-static {p0, v1, v2}, LQF0;->V([Lfv1;Lsn1;Lsn1;)Lrn1;

    move-result-object v2

    invoke-virtual {p2, v1, v2}, LfC;->i0(Lsn1;Lrn1;)Lrn1;

    move-result-object v1

    iput-boolean v3, p2, LfC;->J:Z

    :cond_0
    :goto_0
    move v2, v4

    goto :goto_2

    :cond_1
    iget-object v2, p2, LfC;->G:LfW1;

    iget v5, v2, LfW1;->g:I

    invoke-virtual {v2, v5, v4}, LfW1;->h(II)Ljava/lang/Object;

    move-result-object v2

    const-string v5, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap"

    invoke-static {v2, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lsn1;

    iget-object v6, p2, LfC;->G:LfW1;

    iget v7, v6, LfW1;->g:I

    invoke-virtual {v6, v7, v3}, LfW1;->h(II)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Lsn1;

    invoke-static {p0, v1, v6}, LQF0;->V([Lfv1;Lsn1;Lsn1;)Lrn1;

    move-result-object v5

    invoke-virtual {p2}, LfC;->A()Z

    move-result v7

    if-eqz v7, :cond_3

    iget-boolean v7, p2, LfC;->y:Z

    if-nez v7, :cond_3

    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_2

    goto :goto_1

    :cond_2
    iget v1, p2, LfC;->l:I

    iget-object v5, p2, LfC;->G:LfW1;

    invoke-virtual {v5}, LfW1;->s()I

    move-result v5

    add-int/2addr v5, v1

    iput v5, p2, LfC;->l:I

    move-object v1, v2

    goto :goto_0

    :cond_3
    :goto_1
    invoke-virtual {p2, v1, v5}, LfC;->i0(Lsn1;Lrn1;)Lrn1;

    move-result-object v1

    iget-boolean v5, p2, LfC;->y:Z

    if-nez v5, :cond_4

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    :cond_4
    move v2, v3

    :goto_2
    if-eqz v2, :cond_5

    iget-boolean v5, p2, LfC;->S:Z

    if-nez v5, :cond_5

    invoke-virtual {p2, v1}, LfC;->J(Lsn1;)V

    :cond_5
    iget-boolean v5, p2, LfC;->w:Z

    invoke-virtual {v0, v5}, LHx0;->c(I)V

    iput-boolean v2, p2, LfC;->w:Z

    iput-object v1, p2, LfC;->K:Lsn1;

    const/16 v2, 0xca

    sget-object v5, LgC;->c:Lhf1;

    invoke-virtual {p2, v5, v2, v4, v1}, LfC;->S(Ljava/lang/Object;IILjava/lang/Object;)V

    shr-int/lit8 v1, p3, 0x3

    and-int/lit8 v1, v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {p1, p2, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v4}, LfC;->p(Z)V

    invoke-virtual {p2, v4}, LfC;->p(Z)V

    invoke-virtual {v0}, LHx0;->b()I

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_3

    :cond_6
    move v3, v4

    :goto_3
    iput-boolean v3, p2, LfC;->w:Z

    const/4 v0, 0x0

    iput-object v0, p2, LfC;->K:Lsn1;

    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_7

    new-instance v0, Lyd;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, p3, v1}, Lyd;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void
.end method

.method public static final c0(Lze2;Lkotlin/jvm/functions/Function1;)V
    .locals 11

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitAncestors called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_e

    iget-object v2, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v2, v2, LqN;->g:Ljava/lang/Object;

    check-cast v2, Lg11;

    invoke-virtual {v2}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    const/high16 v3, 0x40000

    and-int/2addr v2, v3

    const/4 v4, 0x0

    if-eqz v2, :cond_c

    :goto_1
    if-eqz v0, :cond_c

    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result v2

    and-int/2addr v2, v3

    if-eqz v2, :cond_b

    move-object v2, v0

    move-object v5, v4

    :goto_2
    if-eqz v2, :cond_b

    instance-of v6, v2, Lze2;

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    check-cast v2, Lze2;

    invoke-interface {p0}, Lze2;->c()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v2}, Lze2;->c()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    if-ne v6, v8, :cond_1

    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    :cond_1
    if-nez v7, :cond_a

    goto/16 :goto_7

    :cond_2
    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v6

    and-int/2addr v6, v3

    const/4 v8, 0x0

    if-eqz v6, :cond_3

    move v6, v7

    goto :goto_3

    :cond_3
    move v6, v8

    :goto_3
    if-eqz v6, :cond_a

    instance-of v6, v2, LLQ;

    if-eqz v6, :cond_a

    move-object v6, v2

    check-cast v6, LLQ;

    iget-object v6, v6, LLQ;->b:Lg11;

    move v9, v8

    :goto_4
    if-eqz v6, :cond_9

    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v3

    if-eqz v10, :cond_4

    move v10, v7

    goto :goto_5

    :cond_4
    move v10, v8

    :goto_5
    if-eqz v10, :cond_8

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v7, :cond_5

    move-object v2, v6

    goto :goto_6

    :cond_5
    if-nez v5, :cond_6

    new-instance v5, LX31;

    const/16 v10, 0x10

    new-array v10, v10, [Lg11;

    invoke-direct {v5, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_6
    if-eqz v2, :cond_7

    invoke-virtual {v5, v2}, LX31;->b(Ljava/lang/Object;)V

    move-object v2, v4

    :cond_7
    invoke-virtual {v5, v6}, LX31;->b(Ljava/lang/Object;)V

    :cond_8
    :goto_6
    invoke-virtual {v6}, Lg11;->getChild$ui()Lg11;

    move-result-object v6

    goto :goto_4

    :cond_9
    if-ne v9, v7, :cond_a

    goto :goto_2

    :cond_a
    invoke-static {v5}, LIK1;->M(LX31;)Lg11;

    move-result-object v2

    goto :goto_2

    :cond_b
    invoke-virtual {v0}, Lg11;->getParent$ui()Lg11;

    move-result-object v0

    goto/16 :goto_1

    :cond_c
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v1

    if-eqz v1, :cond_d

    iget-object v0, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    if-eqz v0, :cond_d

    iget-object v0, v0, LqN;->f:Ljava/lang/Object;

    check-cast v0, Lw52;

    goto/16 :goto_0

    :cond_d
    move-object v0, v4

    goto/16 :goto_0

    :cond_e
    :goto_7
    return-void
.end method

.method public static final d(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V
    .locals 0

    check-cast p3, LfC;

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LWB;->a:LZ81;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LNU;

    invoke-direct {p1, p2}, LNU;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p3, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LNU;

    return-void
.end method

.method public static final d0(LJQ;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V
    .locals 11

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "visitSubtreeIf called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    new-instance v0, LX31;

    const/16 v1, 0x10

    new-array v2, v1, [Lg11;

    invoke-direct {v0, v2}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v2

    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    if-nez v2, :cond_1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object p0

    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v0, v2}, LX31;->b(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    iget p0, v0, LX31;->c:I

    if-eqz p0, :cond_e

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {v0, p0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lg11;

    invoke-virtual {p0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v2

    const/high16 v3, 0x40000

    and-int/2addr v2, v3

    if-eqz v2, :cond_d

    move-object v2, p0

    :goto_1
    if-eqz v2, :cond_d

    invoke-virtual {v2}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {v2}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/2addr v4, v3

    if-eqz v4, :cond_c

    const/4 v4, 0x0

    move-object v5, v2

    move-object v6, v4

    :goto_2
    if-eqz v5, :cond_c

    instance-of v7, v5, Lze2;

    if-eqz v7, :cond_5

    check-cast v5, Lze2;

    invoke-interface {v5}, Lze2;->c()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {p1, v7}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    invoke-interface {p2, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lye2;

    goto :goto_3

    :cond_3
    sget-object v5, Lye2;->a:Lye2;

    :goto_3
    sget-object v7, Lye2;->c:Lye2;

    if-ne v5, v7, :cond_4

    goto :goto_7

    :cond_4
    sget-object v7, Lye2;->b:Lye2;

    if-eq v5, v7, :cond_2

    goto :goto_6

    :cond_5
    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v3

    if-eqz v7, :cond_b

    instance-of v7, v5, LLQ;

    if-eqz v7, :cond_b

    move-object v7, v5

    check-cast v7, LLQ;

    iget-object v7, v7, LLQ;->b:Lg11;

    const/4 v8, 0x0

    :goto_4
    const/4 v9, 0x1

    if-eqz v7, :cond_a

    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v3

    if-eqz v10, :cond_9

    add-int/lit8 v8, v8, 0x1

    if-ne v8, v9, :cond_6

    move-object v5, v7

    goto :goto_5

    :cond_6
    if-nez v6, :cond_7

    new-instance v6, LX31;

    new-array v9, v1, [Lg11;

    invoke-direct {v6, v9}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v5, :cond_8

    invoke-virtual {v6, v5}, LX31;->b(Ljava/lang/Object;)V

    move-object v5, v4

    :cond_8
    invoke-virtual {v6, v7}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v7}, Lg11;->getChild$ui()Lg11;

    move-result-object v7

    goto :goto_4

    :cond_a
    if-ne v8, v9, :cond_b

    goto :goto_2

    :cond_b
    :goto_6
    invoke-static {v6}, LIK1;->M(LX31;)Lg11;

    move-result-object v5

    goto :goto_2

    :cond_c
    invoke-virtual {v2}, Lg11;->getChild$ui()Lg11;

    move-result-object v2

    goto :goto_1

    :cond_d
    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto/16 :goto_0

    :cond_e
    :goto_7
    return-void
.end method

.method public static final e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V
    .locals 1

    check-cast p2, LfC;

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez p0, :cond_0

    sget-object p0, LWB;->a:LZ81;

    if-ne v0, p0, :cond_1

    :cond_0
    new-instance v0, LNU;

    invoke-direct {v0, p1}, LNU;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, LNU;

    return-void
.end method

.method public static final e0(Lze2;Lkotlin/jvm/functions/Function1;)V
    .locals 12

    move-object v0, p0

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v1

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-nez v1, :cond_0

    const-string v1, "visitSubtreeIf called on an unattached node"

    invoke-static {v1}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    new-instance v1, LX31;

    const/16 v2, 0x10

    new-array v3, v2, [Lg11;

    invoke-direct {v1, v3}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    if-nez v3, :cond_1

    invoke-virtual {v0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-static {v1, v0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v1, v3}, LX31;->b(Ljava/lang/Object;)V

    :cond_2
    :goto_0
    iget v0, v1, LX31;->c:I

    if-eqz v0, :cond_e

    add-int/lit8 v0, v0, -0x1

    invoke-virtual {v1, v0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg11;

    invoke-virtual {v0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    const/high16 v4, 0x40000

    and-int/2addr v3, v4

    if-eqz v3, :cond_d

    move-object v3, v0

    :goto_1
    if-eqz v3, :cond_d

    invoke-virtual {v3}, Lg11;->isAttached()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-virtual {v3}, Lg11;->getKindSet$ui()I

    move-result v5

    and-int/2addr v5, v4

    if-eqz v5, :cond_c

    const/4 v5, 0x0

    move-object v6, v3

    move-object v7, v5

    :goto_2
    if-eqz v6, :cond_c

    instance-of v8, v6, Lze2;

    if-eqz v8, :cond_5

    check-cast v6, Lze2;

    invoke-interface {p0}, Lze2;->c()Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v6}, Lze2;->c()Ljava/lang/Object;

    move-result-object v9

    invoke-static {v8, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v8

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    if-ne v8, v9, :cond_3

    invoke-interface {p1, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lye2;

    goto :goto_3

    :cond_3
    sget-object v6, Lye2;->a:Lye2;

    :goto_3
    sget-object v8, Lye2;->c:Lye2;

    if-ne v6, v8, :cond_4

    goto :goto_7

    :cond_4
    sget-object v8, Lye2;->b:Lye2;

    if-eq v6, v8, :cond_2

    goto :goto_6

    :cond_5
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v4

    if-eqz v8, :cond_b

    instance-of v8, v6, LLQ;

    if-eqz v8, :cond_b

    move-object v8, v6

    check-cast v8, LLQ;

    iget-object v8, v8, LLQ;->b:Lg11;

    const/4 v9, 0x0

    :goto_4
    const/4 v10, 0x1

    if-eqz v8, :cond_a

    invoke-virtual {v8}, Lg11;->getKindSet$ui()I

    move-result v11

    and-int/2addr v11, v4

    if-eqz v11, :cond_9

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v10, :cond_6

    move-object v6, v8

    goto :goto_5

    :cond_6
    if-nez v7, :cond_7

    new-instance v7, LX31;

    new-array v10, v2, [Lg11;

    invoke-direct {v7, v10}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_7
    if-eqz v6, :cond_8

    invoke-virtual {v7, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_8
    invoke-virtual {v7, v8}, LX31;->b(Ljava/lang/Object;)V

    :cond_9
    :goto_5
    invoke-virtual {v8}, Lg11;->getChild$ui()Lg11;

    move-result-object v8

    goto :goto_4

    :cond_a
    if-ne v9, v10, :cond_b

    goto :goto_2

    :cond_b
    :goto_6
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_2

    :cond_c
    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    goto/16 :goto_1

    :cond_d
    invoke-static {v1, v0}, LIK1;->K(LX31;Lg11;)V

    goto/16 :goto_0

    :cond_e
    :goto_7
    return-void
.end method

.method public static final f([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V
    .locals 5

    array-length v0, p0

    invoke-static {p0, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v1, v0, :cond_0

    aget-object v3, p0, v1

    move-object v4, p2

    check-cast v4, LfC;

    invoke-virtual {v4, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    check-cast p2, LfC;

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p0

    if-nez v2, :cond_2

    sget-object v0, LWB;->a:LZ81;

    if-ne p0, v0, :cond_1

    goto :goto_1

    :cond_1
    return-void

    :cond_2
    :goto_1
    new-instance p0, LNU;

    invoke-direct {p0, p1}, LNU;-><init>(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p2, p0}, LfC;->j0(Ljava/lang/Object;)V

    return-void
.end method

.method public static final f0(II)V
    .locals 4

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-lez p0, :cond_0

    if-lez p1, :cond_0

    move v2, v1

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    if-nez v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "both minLines "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " and maxLines "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " must be greater than zero"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :cond_1
    if-gt p0, p1, :cond_2

    move v0, v1

    :cond_2
    if-nez v0, :cond_3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "minLines "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p0, " must be less than or equal to maxLines "

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lvw0;->a(Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public static final g(Lh11;Ljj1;LXB;I)V
    .locals 50

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v3, "overlayMetricsManager"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v11, p2

    check-cast v11, LfC;

    const v3, -0x56b30649

    invoke-virtual {v11, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v11, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/16 v3, 0x20

    goto :goto_0

    :cond_0
    const/16 v3, 0x10

    :goto_0
    or-int v3, p3, v3

    and-int/lit8 v4, v3, 0x13

    const/16 v5, 0x12

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eq v4, v5, :cond_1

    move v4, v7

    goto :goto_1

    :cond_1
    move v4, v6

    :goto_1
    and-int/2addr v3, v7

    invoke-virtual {v11, v3, v4}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_d

    sget-object v3, Llj1;->d:LuD1;

    invoke-static {v3, v11}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v3

    invoke-static {v11}, Lbz0;->V(LXB;)LN30;

    move-result-object v4

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    sget-object v10, LLh;->c:LW81;

    sget-object v12, LyV0;->n:LBn;

    invoke-static {v10, v12, v11, v6}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v13

    iget-wide v14, v11, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v11, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v6, v11, LfC;->S:Z

    if-eqz v6, :cond_2

    invoke-virtual {v11, v5}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v11}, LfC;->m0()V

    :goto_2
    sget-object v6, LTB;->f:LAb;

    invoke-static {v11, v13, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->e:LAb;

    invoke-static {v11, v15, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    sget-object v15, LTB;->g:LAb;

    invoke-static {v11, v14, v15}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v14, LTB;->h:Li3;

    invoke-static {v11, v14}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v17, v10

    sget-object v10, LTB;->d:LAb;

    invoke-static {v11, v9, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, Le11;->a:Le11;

    invoke-static {v9, v8}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v7

    sget-object v8, LLh;->f:LHh;

    move-object/from16 v26, v3

    sget-object v3, LyV0;->l:LCn;

    move-object/from16 v20, v9

    const/16 v9, 0x36

    invoke-static {v8, v3, v11, v9}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    iget-wide v8, v11, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v9

    invoke-static {v11, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    invoke-virtual {v11}, LfC;->c0()V

    move-object/from16 v21, v12

    iget-boolean v12, v11, LfC;->S:Z

    if-eqz v12, :cond_3

    invoke-virtual {v11, v5}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_3
    invoke-virtual {v11}, LfC;->m0()V

    :goto_3
    invoke-static {v11, v3, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v9, v13}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8, v11, v15, v11, v14}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v11, v7, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v3, 0x7f130239

    invoke-static {v11, v3}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v3

    move-object v8, v6

    sget-wide v6, Lzz;->c:J

    iget-object v9, v4, LN30;->d:LF92;

    const/16 v24, 0x0

    const v25, 0xfffa

    move-object v12, v5

    const/4 v5, 0x0

    move-object/from16 v22, v8

    move-object/from16 v23, v21

    move-object/from16 v21, v9

    const-wide/16 v8, 0x0

    move-object/from16 v27, v10

    const/4 v10, 0x0

    move-object/from16 v28, v12

    move-object/from16 v29, v22

    move-object/from16 v22, v11

    const-wide/16 v11, 0x0

    move-object/from16 v30, v13

    const/4 v13, 0x0

    move-object/from16 v31, v14

    const/4 v14, 0x0

    move-object/from16 v32, v15

    const/16 v33, 0x0

    const-wide/16 v15, 0x0

    move-object/from16 v34, v17

    const/16 v17, 0x0

    const/16 v35, 0x1

    const/16 v18, 0x0

    const/high16 v36, 0x3f800000    # 1.0f

    const/16 v19, 0x0

    move-object/from16 v37, v20

    const/16 v20, 0x0

    move-object/from16 v38, v23

    const/16 v23, 0x180

    move-object/from16 v39, v4

    move-object/from16 v47, v27

    move-object/from16 v42, v28

    move-object/from16 v43, v29

    move-object/from16 v44, v30

    move-object/from16 v46, v31

    move-object/from16 v45, v32

    move-object/from16 v40, v34

    move/from16 v0, v35

    move-object/from16 v41, v38

    move-object v4, v3

    move-object/from16 v3, v37

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v11, v22

    const/16 v4, 0x3e7

    int-to-float v4, v4

    invoke-static {v4}, LTJ1;->a(F)LSJ1;

    move-result-object v4

    sget-object v5, LRq;->Companion:LPq;

    const v8, 0x1affffff

    invoke-static {v8}, LyB2;->e(I)J

    move-result-wide v8

    new-instance v10, Lzz;

    invoke-direct {v10, v8, v9}, Lzz;-><init>(J)V

    const v8, 0xdb6b6b6

    invoke-static {v8}, LyB2;->e(I)J

    move-result-wide v8

    new-instance v12, Lzz;

    invoke-direct {v12, v8, v9}, Lzz;-><init>(J)V

    filled-new-array {v10, v12}, [Lzz;

    move-result-object v8

    invoke-static {v8}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    const/4 v9, 0x0

    const/16 v10, 0xe

    invoke-static {v5, v8, v9, v10}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    move-result-object v8

    const v12, 0x4dffffff    # 5.3687088E8f

    invoke-static {v12}, LyB2;->e(I)J

    move-result-wide v12

    new-instance v14, Lzz;

    invoke-direct {v14, v12, v13}, Lzz;-><init>(J)V

    const v12, 0x4d999999    # 3.22122528E8f

    invoke-static {v12}, LyB2;->e(I)J

    move-result-wide v12

    new-instance v15, Lzz;

    invoke-direct {v15, v12, v13}, Lzz;-><init>(J)V

    filled-new-array {v14, v15}, [Lzz;

    move-result-object v12

    invoke-static {v12}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    invoke-static {v5, v12, v9, v10}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    move-result-object v5

    const/16 v12, 0x24

    int-to-float v12, v12

    invoke-static {v3, v12}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v12

    invoke-static {v12, v4}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v12

    const/4 v13, 0x4

    invoke-static {v12, v8, v4, v13}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object v8

    int-to-float v12, v0

    invoke-static {v8, v12, v5, v4}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v4

    int-to-float v5, v10

    const/4 v8, 0x6

    int-to-float v10, v8

    invoke-static {v4, v5, v10}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v13

    invoke-virtual {v11, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v4, :cond_4

    sget-object v4, LWB;->a:LZ81;

    if-ne v5, v4, :cond_5

    :cond_4
    new-instance v5, LfG;

    const/4 v4, 0x5

    invoke-direct {v5, v1, v4}, LfG;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v11, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    move-object/from16 v17, v5

    check-cast v17, Lte0;

    const/16 v18, 0xf

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v4

    sget-object v5, LyV0;->f:LDn;

    const/4 v10, 0x0

    invoke-static {v10, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    iget-wide v13, v11, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v10

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v11, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v14, v11, LfC;->S:Z

    if-eqz v14, :cond_6

    move-object/from16 v14, v42

    invoke-virtual {v11, v14}, LfC;->k(Lte0;)V

    :goto_4
    move-object/from16 v15, v43

    goto :goto_5

    :cond_6
    move-object/from16 v14, v42

    invoke-virtual {v11}, LfC;->m0()V

    goto :goto_4

    :goto_5
    invoke-static {v11, v5, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v5, v44

    invoke-static {v11, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v13, v45

    move-object/from16 v0, v46

    invoke-static {v10, v11, v13, v11, v0}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v10, v47

    invoke-static {v11, v4, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v4, 0x7f130237

    invoke-static {v11, v4}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v8, v39

    iget-object v9, v8, LN30;->h:LF92;

    const/16 v24, 0x0

    const v25, 0xfff8

    move-object/from16 v21, v9

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    move-object/from16 v22, v11

    move/from16 v17, v12

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    move-object/from16 v28, v14

    const/4 v14, 0x0

    move-object/from16 v29, v15

    const/16 v18, 0x0

    const-wide/16 v15, 0x0

    move/from16 v19, v17

    const/16 v17, 0x0

    move/from16 v20, v18

    const/16 v18, 0x0

    move/from16 v23, v19

    const/16 v19, 0x0

    move/from16 v27, v20

    const/16 v20, 0x0

    move/from16 v30, v23

    const/16 v23, 0x1b0

    move-object v1, v5

    move-object v5, v3

    move-object v3, v1

    move-object/from16 v31, v0

    move-object/from16 v1, v28

    move-object/from16 v2, v29

    move/from16 v0, v30

    move-object/from16 v48, v45

    move-object/from16 v49, v47

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object v14, v5

    move-object/from16 v11, v22

    const/4 v4, 0x1

    invoke-virtual {v11, v4}, LfC;->p(Z)V

    invoke-virtual {v11, v4}, LfC;->p(Z)V

    const/16 v4, 0xc

    int-to-float v4, v4

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v5

    invoke-static {v11, v5}, LGz0;->q(LXB;Lh11;)V

    invoke-interface/range {v26 .. v26}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_8

    const v4, -0x57f309f5

    invoke-virtual {v11, v4}, LfC;->Y(I)V

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-static {v14, v4}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v5

    const/16 v4, 0x6c

    int-to-float v4, v4

    invoke-static {v5, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v4

    sget-object v5, Ln30;->a:LxO0;

    sget-object v8, Lr30;->d:LSJ1;

    invoke-static {v4, v0, v5, v8}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v0

    sget-wide v4, Li30;->g:J

    const v9, 0x3da3d70a    # 0.08f

    invoke-static {v9, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v4

    invoke-static {v0, v4, v5, v8}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    sget v4, Lv30;->g:F

    invoke-static {v0, v4}, LH02;->H(Lh11;F)Lh11;

    move-result-object v0

    sget-object v4, LyV0;->o:LBn;

    const/16 v5, 0x30

    move-object/from16 v8, v40

    invoke-static {v8, v4, v11, v5}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v4

    iget-wide v8, v11, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v11, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v9, v11, LfC;->S:Z

    if-eqz v9, :cond_7

    invoke-virtual {v11, v1}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_7
    invoke-virtual {v11}, LfC;->m0()V

    :goto_6
    invoke-static {v11, v4, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v9, v31

    move-object/from16 v13, v48

    invoke-static {v5, v11, v13, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v10, v49

    invoke-static {v11, v0, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f0801a9

    const/4 v10, 0x0

    invoke-static {v0, v11, v10}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v4

    const v0, 0x7f1300b5

    invoke-static {v11, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v5

    const/high16 v0, 0x3f000000    # 0.5f

    invoke-static {v0, v6, v7}, Lzz;->b(FJ)J

    move-result-wide v0

    new-instance v10, LPo;

    const/4 v2, 0x5

    invoke-direct {v10, v0, v1, v2}, LPo;-><init>(JI)V

    const/16 v6, 0x12

    int-to-float v0, v6

    invoke-static {v14, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v6

    const v12, 0x180188

    const/16 v13, 0x38

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v4 .. v13}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    const v0, 0x7f130238

    invoke-static {v11, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v4

    const-wide v0, 0xff8d8d8dL

    invoke-static {v0, v1}, LyB2;->f(J)J

    move-result-wide v6

    move-object/from16 v8, v39

    iget-object v0, v8, LN30;->f:LF92;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v14, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v15

    const/16 v1, 0x8

    int-to-float v1, v1

    const/16 v19, 0x0

    const/16 v20, 0xd

    const/16 v16, 0x0

    const/16 v18, 0x0

    move/from16 v17, v1

    invoke-static/range {v15 .. v20}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v5

    new-instance v14, LJ62;

    const/4 v1, 0x3

    invoke-direct {v14, v1}, LJ62;-><init>(I)V

    const/16 v24, 0x0

    const v25, 0xfdf8

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    move-object/from16 v22, v11

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x1b0

    move-object/from16 v21, v0

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v11, v22

    const/4 v5, 0x1

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    const/4 v7, 0x0

    invoke-virtual {v11, v7}, LfC;->p(Z)V

    move v0, v5

    goto/16 :goto_b

    :cond_8
    move-object/from16 v9, v31

    move-object/from16 v8, v40

    move-object/from16 v13, v48

    move-object/from16 v10, v49

    const/4 v5, 0x1

    const/16 v6, 0x12

    const/4 v7, 0x0

    const v12, -0x57e09845

    invoke-virtual {v11, v12}, LfC;->Y(I)V

    const/high16 v12, 0x3f800000    # 1.0f

    invoke-static {v14, v12}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v15

    int-to-float v6, v6

    const/4 v12, 0x0

    invoke-static {v15, v12, v6, v5}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v6

    move-object/from16 v5, v41

    invoke-static {v8, v5, v11, v7}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v7, v11, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v11, v6}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v15, v11, LfC;->S:Z

    if-eqz v15, :cond_9

    invoke-virtual {v11, v1}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_9
    invoke-virtual {v11}, LfC;->m0()V

    :goto_7
    invoke-static {v11, v5, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11, v8, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7, v11, v13, v11, v9}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v11, v6, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, 0x1f57e814    # 4.571999E-20f

    invoke-virtual {v11, v1}, LfC;->Y(I)V

    invoke-interface/range {v26 .. v26}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/List;

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v6, 0x0

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_c

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, v6, 0x1

    const/4 v5, 0x0

    if-ltz v6, :cond_b

    check-cast v2, Lkj1;

    const/4 v10, 0x0

    invoke-static {v2, v11, v10}, LGz0;->n(Lkj1;LXB;I)V

    invoke-interface/range {v26 .. v26}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-static {v2}, LUv2;->H(Ljava/util/List;)I

    move-result v2

    if-ge v6, v2, :cond_a

    const v2, -0x41666335    # -0.30002436f

    invoke-virtual {v11, v2}, LfC;->Y(I)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v14, v2}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v6

    const/4 v7, 0x1

    invoke-static {v6, v12, v4, v7}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v6

    invoke-static {v6, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v6

    sget-object v7, Ln30;->b:LxO0;

    const/4 v8, 0x6

    invoke-static {v6, v7, v5, v8}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object v5

    invoke-static {v5, v11, v8}, Lbq;->a(Lh11;LXB;I)V

    const/4 v10, 0x0

    :goto_9
    invoke-virtual {v11, v10}, LfC;->p(Z)V

    goto :goto_a

    :cond_a
    const/high16 v2, 0x3f800000    # 1.0f

    const/4 v8, 0x6

    const/4 v10, 0x0

    const v5, -0x41bd3fe5

    invoke-virtual {v11, v5}, LfC;->Y(I)V

    goto :goto_9

    :goto_a
    move v6, v3

    goto :goto_8

    :cond_b
    invoke-static {}, LUv2;->p0()V

    throw v5

    :cond_c
    const/4 v10, 0x0

    invoke-virtual {v11, v10}, LfC;->p(Z)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    invoke-virtual {v11, v10}, LfC;->p(Z)V

    :goto_b
    invoke-virtual {v11, v0}, LfC;->p(Z)V

    goto :goto_c

    :cond_d
    invoke-virtual {v11}, LfC;->R()V

    :goto_c
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v1, Lhq;

    const/4 v2, 0x7

    move-object/from16 v3, p0

    move-object/from16 v4, p1

    move/from16 v5, p3

    invoke-direct {v1, v3, v4, v5, v2}, Lhq;-><init>(Ljava/lang/Object;Ljava/lang/Object;II)V

    iput-object v1, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final g0(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;)V
    .locals 2

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    const-class v0, Lcom/facebook/react/util/RCTLog;

    invoke-virtual {p0, v0}, Lcom/facebook/react/bridge/ReactContext;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p0

    check-cast p0, Lcom/facebook/react/util/RCTLog;

    const-string v0, "warn"

    invoke-interface {p0, v0, p1}, Lcom/facebook/react/util/RCTLog;->logIfNoNativeHook(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    const-string p0, "ReactNative"

    invoke-static {p0, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static final h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V
    .locals 2

    check-cast p0, LfC;

    iget-object v0, p0, LfC;->R:LHG;

    invoke-virtual {p0, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    invoke-virtual {p0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez p1, :cond_0

    sget-object p1, LWB;->a:LZ81;

    if-ne v1, p1, :cond_1

    :cond_0
    new-instance v1, LJI0;

    invoke-direct {v1, v0, p2}, LJI0;-><init>(LHG;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p0, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v1, LJI0;

    return-void
.end method

.method public static final i(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V
    .locals 1

    check-cast p3, LfC;

    iget-object v0, p3, LfC;->R:LHG;

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result p1

    or-int/2addr p0, p1

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_0

    sget-object p0, LWB;->a:LZ81;

    if-ne p1, p0, :cond_1

    :cond_0
    new-instance p1, LJI0;

    invoke-direct {p1, v0, p2}, LJI0;-><init>(LHG;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p3, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast p1, LJI0;

    return-void
.end method

.method public static final j([Ljava/lang/Object;Lkotlin/jvm/functions/Function2;LXB;)V
    .locals 5

    check-cast p2, LfC;

    iget-object v0, p2, LfC;->R:LHG;

    array-length v1, p0

    invoke-static {p0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p0

    array-length v1, p0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, p0, v2

    invoke-virtual {p2, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object p0

    if-nez v3, :cond_2

    sget-object v1, LWB;->a:LZ81;

    if-ne p0, v1, :cond_1

    goto :goto_1

    :cond_1
    return-void

    :cond_2
    :goto_1
    new-instance p0, LJI0;

    invoke-direct {p0, v0, p1}, LJI0;-><init>(LHG;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {p2, p0}, LfC;->j0(Ljava/lang/Object;)V

    return-void
.end method

.method public static final k(Lh11;LxM0;Ltk1;LKh;Ll7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 27

    move/from16 v10, p10

    move-object/from16 v0, p9

    check-cast v0, LfC;

    const v1, 0x3335543

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v10, 0x6

    move-object/from16 v11, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v10

    goto :goto_1

    :cond_1
    move v1, v10

    :goto_1
    and-int/lit8 v2, v10, 0x30

    move-object/from16 v12, p1

    if-nez v2, :cond_3

    invoke-virtual {v0, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v10, 0x180

    move-object/from16 v13, p2

    if-nez v2, :cond_5

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    or-int/lit16 v2, v1, 0xc00

    and-int/lit16 v3, v10, 0x6000

    if-nez v3, :cond_6

    or-int/lit16 v2, v1, 0x2c00

    :cond_6
    const/high16 v1, 0x30000

    or-int/2addr v1, v2

    const/high16 v2, 0x180000

    and-int/2addr v2, v10

    move-object/from16 v6, p5

    if-nez v2, :cond_8

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    const/high16 v2, 0x100000

    goto :goto_4

    :cond_7
    const/high16 v2, 0x80000

    :goto_4
    or-int/2addr v1, v2

    :cond_8
    const/high16 v2, 0xc00000

    and-int/2addr v2, v10

    move/from16 v7, p6

    if-nez v2, :cond_a

    invoke-virtual {v0, v7}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_9

    const/high16 v2, 0x800000

    goto :goto_5

    :cond_9
    const/high16 v2, 0x400000

    :goto_5
    or-int/2addr v1, v2

    :cond_a
    const/high16 v2, 0x6000000

    and-int/2addr v2, v10

    if-nez v2, :cond_b

    const/high16 v2, 0x2000000

    or-int/2addr v1, v2

    :cond_b
    const/high16 v2, 0x30000000

    and-int/2addr v2, v10

    move-object/from16 v9, p8

    if-nez v2, :cond_d

    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    const/high16 v2, 0x20000000

    goto :goto_6

    :cond_c
    const/high16 v2, 0x10000000

    :goto_6
    or-int/2addr v1, v2

    :cond_d
    const v2, 0x12492493

    and-int/2addr v2, v1

    const v3, 0x12492492

    if-eq v2, v3, :cond_e

    const/4 v2, 0x1

    goto :goto_7

    :cond_e
    const/4 v2, 0x0

    :goto_7
    and-int/lit8 v3, v1, 0x1

    invoke-virtual {v0, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v2, v10, 0x1

    const v3, -0xe00e001

    if-eqz v2, :cond_10

    invoke-virtual {v0}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_f

    goto :goto_8

    :cond_f
    invoke-virtual {v0}, LfC;->R()V

    and-int/2addr v1, v3

    move-object/from16 v19, p3

    move-object/from16 v18, p4

    move-object/from16 v17, p7

    goto :goto_9

    :cond_10
    :goto_8
    sget-object v2, LLh;->c:LW81;

    sget-object v4, LyV0;->n:LBn;

    invoke-static {v0}, LEj1;->a(LXB;)Ls9;

    move-result-object v5

    and-int/2addr v1, v3

    move-object/from16 v19, v2

    move-object/from16 v18, v4

    move-object/from16 v17, v5

    :goto_9
    invoke-virtual {v0}, LfC;->q()V

    and-int/lit8 v2, v1, 0xe

    or-int/lit16 v2, v2, 0x6000

    and-int/lit8 v3, v1, 0x70

    or-int/2addr v2, v3

    and-int/lit16 v3, v1, 0x380

    or-int/2addr v2, v3

    and-int/lit16 v3, v1, 0x1c00

    or-int/2addr v2, v3

    shr-int/lit8 v3, v1, 0x3

    const/high16 v4, 0x70000

    and-int/2addr v4, v3

    or-int/2addr v2, v4

    const/high16 v4, 0x380000

    and-int/2addr v3, v4

    or-int/2addr v2, v3

    shl-int/lit8 v3, v1, 0xc

    const/high16 v4, 0x70000000

    and-int/2addr v3, v4

    or-int v24, v2, v3

    shr-int/lit8 v1, v1, 0x12

    and-int/lit16 v1, v1, 0x1c00

    const/16 v26, 0x1900

    const/4 v14, 0x1

    const/16 v20, 0x0

    const/16 v21, 0x0

    move-object/from16 v23, v0

    move/from16 v25, v1

    move-object v15, v6

    move/from16 v16, v7

    move-object/from16 v22, v9

    invoke-static/range {v11 .. v26}, LUv2;->f(Lh11;LxM0;Lrk1;ZLa90;ZLs9;Ll7;LKh;Ln7;LIh;Lkotlin/jvm/functions/Function1;LXB;III)V

    move-object/from16 v8, v17

    move-object/from16 v5, v18

    move-object/from16 v4, v19

    goto :goto_a

    :cond_11
    move-object/from16 v23, v0

    invoke-virtual/range {v23 .. v23}, LfC;->R()V

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v8, p7

    :goto_a
    invoke-virtual/range {v23 .. v23}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_12

    new-instance v0, LiK0;

    const/4 v11, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v11}, LiK0;-><init>(Lh11;LxM0;Lrk1;Ljava/lang/Object;Ljava/lang/Object;La90;ZLs9;Lkotlin/jvm/functions/Function1;II)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final l(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 27

    move/from16 v10, p10

    move-object/from16 v0, p9

    check-cast v0, LfC;

    const v1, -0x705086e1

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v10, 0x6

    move-object/from16 v11, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v10

    goto :goto_1

    :cond_1
    move v1, v10

    :goto_1
    and-int/lit8 v2, v10, 0x30

    move-object/from16 v12, p1

    if-nez v2, :cond_3

    invoke-virtual {v0, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit16 v2, v10, 0x180

    move-object/from16 v13, p2

    if-nez v2, :cond_5

    invoke-virtual {v0, v13}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x100

    goto :goto_3

    :cond_4
    const/16 v2, 0x80

    :goto_3
    or-int/2addr v1, v2

    :cond_5
    and-int/lit16 v2, v10, 0xc00

    const/4 v3, 0x0

    if-nez v2, :cond_7

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x800

    goto :goto_4

    :cond_6
    const/16 v2, 0x400

    :goto_4
    or-int/2addr v1, v2

    :cond_7
    and-int/lit16 v2, v10, 0x6000

    move-object/from16 v4, p3

    if-nez v2, :cond_9

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_8

    const/16 v2, 0x4000

    goto :goto_5

    :cond_8
    const/16 v2, 0x2000

    :goto_5
    or-int/2addr v1, v2

    :cond_9
    const/high16 v2, 0x30000

    and-int/2addr v2, v10

    move-object/from16 v5, p4

    if-nez v2, :cond_b

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a

    const/high16 v2, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v2, 0x10000

    :goto_6
    or-int/2addr v1, v2

    :cond_b
    const/high16 v2, 0x180000

    and-int/2addr v2, v10

    move-object/from16 v6, p5

    if-nez v2, :cond_d

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    const/high16 v2, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v2, 0x80000

    :goto_7
    or-int/2addr v1, v2

    :cond_d
    const/high16 v2, 0xc00000

    and-int/2addr v2, v10

    move/from16 v7, p6

    if-nez v2, :cond_f

    invoke-virtual {v0, v7}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_e

    const/high16 v2, 0x800000

    goto :goto_8

    :cond_e
    const/high16 v2, 0x400000

    :goto_8
    or-int/2addr v1, v2

    :cond_f
    const/high16 v2, 0x6000000

    and-int/2addr v2, v10

    move-object/from16 v8, p7

    if-nez v2, :cond_11

    invoke-virtual {v0, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    const/high16 v2, 0x4000000

    goto :goto_9

    :cond_10
    const/high16 v2, 0x2000000

    :goto_9
    or-int/2addr v1, v2

    :cond_11
    const/high16 v2, 0x30000000

    and-int/2addr v2, v10

    move-object/from16 v9, p8

    if-nez v2, :cond_13

    invoke-virtual {v0, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    const/high16 v2, 0x20000000

    goto :goto_a

    :cond_12
    const/high16 v2, 0x10000000

    :goto_a
    or-int/2addr v1, v2

    :cond_13
    const v2, 0x12492493

    and-int/2addr v2, v1

    const v14, 0x12492492

    if-eq v2, v14, :cond_14

    const/4 v3, 0x1

    :cond_14
    and-int/lit8 v2, v1, 0x1

    invoke-virtual {v0, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_17

    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v2, v10, 0x1

    if-eqz v2, :cond_16

    invoke-virtual {v0}, LfC;->y()Z

    move-result v2

    if-eqz v2, :cond_15

    goto :goto_b

    :cond_15
    invoke-virtual {v0}, LfC;->R()V

    :cond_16
    :goto_b
    invoke-virtual {v0}, LfC;->q()V

    and-int/lit8 v2, v1, 0xe

    or-int/lit16 v2, v2, 0x6000

    and-int/lit8 v3, v1, 0x70

    or-int/2addr v2, v3

    and-int/lit16 v3, v1, 0x380

    or-int/2addr v2, v3

    and-int/lit16 v3, v1, 0x1c00

    or-int/2addr v2, v3

    shr-int/lit8 v3, v1, 0x3

    const/high16 v14, 0x70000

    and-int/2addr v14, v3

    or-int/2addr v2, v14

    const/high16 v14, 0x380000

    and-int/2addr v14, v3

    or-int/2addr v2, v14

    const/high16 v14, 0x1c00000

    and-int/2addr v3, v14

    or-int v24, v2, v3

    shr-int/lit8 v2, v1, 0xc

    and-int/lit8 v2, v2, 0x70

    shr-int/lit8 v3, v1, 0x6

    and-int/lit16 v3, v3, 0x380

    or-int/2addr v2, v3

    shr-int/lit8 v1, v1, 0x12

    and-int/lit16 v1, v1, 0x1c00

    or-int v25, v2, v1

    const/16 v26, 0x700

    const/4 v14, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    move-object/from16 v23, v0

    move-object/from16 v21, v4

    move-object/from16 v20, v5

    move-object v15, v6

    move/from16 v16, v7

    move-object/from16 v17, v8

    move-object/from16 v22, v9

    invoke-static/range {v11 .. v26}, LUv2;->f(Lh11;LxM0;Lrk1;ZLa90;ZLs9;Ll7;LKh;Ln7;LIh;Lkotlin/jvm/functions/Function1;LXB;III)V

    goto :goto_c

    :cond_17
    move-object/from16 v23, v0

    invoke-virtual/range {v23 .. v23}, LfC;->R()V

    :goto_c
    invoke-virtual/range {v23 .. v23}, LfC;->r()LND1;

    move-result-object v12

    if-eqz v12, :cond_18

    new-instance v0, LiK0;

    const/4 v11, 0x1

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v0 .. v11}, LiK0;-><init>(Lh11;LxM0;Lrk1;Ljava/lang/Object;Ljava/lang/Object;La90;ZLs9;Lkotlin/jvm/functions/Function1;II)V

    iput-object v0, v12, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_18
    return-void
.end method

.method public static final m(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLkotlin/jvm/functions/Function1;LXB;I)V
    .locals 20

    move-object/from16 v9, p8

    check-cast v9, LfC;

    const v0, -0x66c6b0c5

    invoke-virtual {v9, v0}, LfC;->a0(I)LfC;

    move-object/from16 v11, p0

    invoke-virtual {v9, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p9, v0

    move-object/from16 v12, p1

    invoke-virtual {v9, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    const v1, 0x32d80

    or-int/2addr v0, v1

    move-object/from16 v5, p5

    invoke-virtual {v9, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/high16 v1, 0x100000

    goto :goto_2

    :cond_2
    const/high16 v1, 0x80000

    :goto_2
    or-int/2addr v0, v1

    const/high16 v1, 0xc00000

    or-int/2addr v0, v1

    move-object/from16 v8, p7

    invoke-virtual {v9, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/high16 v1, 0x4000000

    goto :goto_3

    :cond_3
    const/high16 v1, 0x2000000

    :goto_3
    or-int/2addr v0, v1

    const v1, 0x2492493

    and-int/2addr v1, v0

    const v2, 0x2492492

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_4

    move v1, v4

    goto :goto_4

    :cond_4
    move v1, v3

    :goto_4
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {v9, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-virtual {v9}, LfC;->T()V

    and-int/lit8 v1, p9, 0x1

    const v2, -0xe001

    if-eqz v1, :cond_6

    invoke-virtual {v9}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v9}, LfC;->R()V

    and-int/2addr v0, v2

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v6, p6

    goto :goto_6

    :cond_6
    :goto_5
    int-to-float v1, v3

    new-instance v3, Ltk1;

    invoke-direct {v3, v1, v1, v1, v1}, Ltk1;-><init>(FFFF)V

    sget-object v1, LLh;->a:LV81;

    and-int/2addr v0, v2

    sget-object v2, LyV0;->k:LCn;

    move v6, v4

    move-object v4, v2

    move-object v2, v3

    move-object v3, v1

    :goto_6
    invoke-virtual {v9}, LfC;->q()V

    invoke-static {v9}, LEj1;->a(LXB;)Ls9;

    move-result-object v7

    const v1, 0x1fffffe

    and-int/2addr v1, v0

    const/high16 v10, 0x70000000

    shl-int/lit8 v0, v0, 0x3

    and-int/2addr v0, v10

    or-int v10, v1, v0

    move-object v0, v11

    move-object v1, v12

    invoke-static/range {v0 .. v10}, LGz0;->l(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLs9;Lkotlin/jvm/functions/Function1;LXB;I)V

    move-object v13, v2

    move-object v14, v3

    move-object v15, v4

    move/from16 v17, v6

    goto :goto_7

    :cond_7
    invoke-virtual {v9}, LfC;->R()V

    move-object/from16 v13, p2

    move-object/from16 v14, p3

    move-object/from16 v15, p4

    move/from16 v17, p6

    :goto_7
    invoke-virtual {v9}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_8

    new-instance v10, LjK0;

    move-object/from16 v11, p0

    move-object/from16 v12, p1

    move-object/from16 v16, p5

    move-object/from16 v18, p7

    move/from16 v19, p9

    invoke-direct/range {v10 .. v19}, LjK0;-><init>(Lh11;LxM0;Lrk1;LIh;Ln7;La90;ZLkotlin/jvm/functions/Function1;I)V

    iput-object v10, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final n(Lkj1;LXB;I)V
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v6, p1

    check-cast v6, LfC;

    const v2, -0x31f7e3d3

    invoke-virtual {v6, v2}, LfC;->a0(I)LfC;

    invoke-virtual {v6, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    or-int v2, p2, v2

    and-int/lit8 v4, v2, 0x3

    const/4 v12, 0x1

    const/4 v5, 0x0

    if-eq v4, v3, :cond_1

    move v3, v12

    goto :goto_1

    :cond_1
    move v3, v5

    :goto_1
    and-int/2addr v2, v12

    invoke-virtual {v6, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-static {v6}, Lbz0;->V(LXB;)LN30;

    move-result-object v13

    sget-object v14, Le11;->a:Le11;

    const/high16 v15, 0x3f800000    # 1.0f

    invoke-static {v14, v15}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v2

    const/16 v3, 0xa

    int-to-float v3, v3

    invoke-static {v3}, LLh;->g(F)LJh;

    move-result-object v3

    sget-object v4, LyV0;->l:LCn;

    const/16 v7, 0x36

    invoke-static {v3, v4, v6, v7}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    iget-wide v7, v6, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v6}, LfC;->l()Lsn1;

    move-result-object v7

    invoke-static {v6, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v8, LUB;->S8:LTB;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v8, LTB;->b:LQC;

    invoke-virtual {v6}, LfC;->c0()V

    iget-boolean v9, v6, LfC;->S:Z

    if-eqz v9, :cond_2

    invoke-virtual {v6, v8}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_2
    invoke-virtual {v6}, LfC;->m0()V

    :goto_2
    sget-object v8, LTB;->f:LAb;

    invoke-static {v6, v3, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v6, v7, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    sget-object v4, LTB;->g:LAb;

    invoke-static {v6, v3, v4}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->h:Li3;

    invoke-static {v6, v3}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v3, LTB;->d:LAb;

    invoke-static {v6, v2, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v2, 0x7f0801a1

    invoke-static {v2, v6, v5}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v2

    const v3, 0x7f1300b5

    invoke-static {v6, v3}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v3

    sget-wide v4, Lzz;->c:J

    const/high16 v7, 0x3f000000    # 0.5f

    invoke-static {v7, v4, v5}, Lzz;->b(FJ)J

    move-result-wide v7

    new-instance v9, LPo;

    const/4 v10, 0x5

    invoke-direct {v9, v7, v8, v10}, LPo;-><init>(JI)V

    const/16 v7, 0x14

    int-to-float v7, v7

    invoke-static {v14, v7}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v7

    const v10, 0x180188

    const/16 v11, 0x38

    move-wide/from16 v16, v4

    const/4 v5, 0x0

    move-object/from16 v20, v6

    const/4 v6, 0x0

    move-object v4, v7

    const/4 v7, 0x0

    move-object v8, v9

    move-object/from16 v9, v20

    invoke-static/range {v2 .. v11}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    float-to-double v2, v15

    const-wide/16 v4, 0x0

    cmpl-double v2, v2, v4

    if-lez v2, :cond_3

    goto :goto_3

    :cond_3
    const-string v2, "invalid weight; must be greater than zero"

    invoke-static {v2}, Lqw0;->a(Ljava/lang/String;)V

    :goto_3
    new-instance v3, LeK0;

    invoke-direct {v3, v15, v12}, LeK0;-><init>(FZ)V

    iget-object v2, v0, Lkj1;->c:Ljava/lang/String;

    iget-wide v4, v0, Lkj1;->d:J

    iget-object v6, v0, Lkj1;->e:Ljava/lang/Long;

    iget-object v7, v13, LN30;->h:LF92;

    const/16 v22, 0x0

    const v23, 0xfff8

    move-object v8, v6

    move-object/from16 v19, v7

    const-wide/16 v6, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object v11, v9

    const-wide/16 v9, 0x0

    move-object v13, v11

    const/4 v11, 0x0

    move v15, v12

    const/4 v12, 0x0

    move-object/from16 v18, v13

    move-object/from16 v21, v14

    const-wide/16 v13, 0x0

    move/from16 v24, v15

    const/4 v15, 0x0

    move-wide/from16 v25, v4

    move-wide/from16 v4, v16

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-object/from16 v27, v18

    const/16 v18, 0x0

    move-object/from16 v28, v21

    const/16 v21, 0x180

    move-wide/from16 v29, v25

    move-object/from16 v1, v28

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    iget-object v2, v0, Lkj1;->f:Lmj1;

    sget-object v3, Lmj1;->b:Lmj1;

    if-ne v2, v3, :cond_4

    if-eqz v27, :cond_4

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    move-wide/from16 v4, v29

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v2

    invoke-virtual/range {v27 .. v27}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-static {v4, v5, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    goto :goto_4

    :cond_4
    move-wide/from16 v4, v29

    const/4 v2, 0x0

    move-wide/from16 v31, v4

    move-object v4, v2

    move-wide/from16 v2, v31

    :goto_4
    const/16 v5, 0x38

    int-to-float v5, v5

    invoke-static {v1, v5}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v5

    const/16 v7, 0x180

    move-object/from16 v6, v20

    invoke-static/range {v2 .. v7}, LGz0;->o(JLjava/lang/Long;Lh11;LXB;I)V

    const/4 v15, 0x1

    invoke-virtual {v6, v15}, LfC;->p(Z)V

    goto :goto_5

    :cond_5
    invoke-virtual {v6}, LfC;->R()V

    :goto_5
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v1

    if-eqz v1, :cond_6

    new-instance v2, Lca;

    const/4 v3, 0x5

    move/from16 v4, p2

    invoke-direct {v2, v0, v4, v3}, Lca;-><init>(Ljava/lang/Object;II)V

    iput-object v2, v1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final o(JLjava/lang/Long;Lh11;LXB;I)V
    .locals 53

    move-wide/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v4, -0x45a7f06a

    invoke-virtual {v0, v4}, LfC;->a0(I)LfC;

    invoke-virtual {v0, v1, v2}, LfC;->e(J)Z

    move-result v4

    const/4 v6, 0x4

    if-eqz v4, :cond_0

    move v4, v6

    goto :goto_0

    :cond_0
    const/4 v4, 0x2

    :goto_0
    or-int v4, p5, v4

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_1

    const/16 v7, 0x20

    goto :goto_1

    :cond_1
    const/16 v7, 0x10

    :goto_1
    or-int/2addr v4, v7

    and-int/lit16 v7, v4, 0x93

    const/16 v8, 0x92

    const/4 v10, 0x1

    if-eq v7, v8, :cond_2

    move v7, v10

    goto :goto_2

    :cond_2
    const/4 v7, 0x0

    :goto_2
    and-int/2addr v4, v10

    invoke-virtual {v0, v4, v7}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_9

    invoke-static {v0}, Lbz0;->V(LXB;)LN30;

    move-result-object v4

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v8, LWB;->a:LZ81;

    if-ne v7, v8, :cond_3

    new-instance v7, Ljava/text/SimpleDateFormat;

    const-string v8, "HH:mm"

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v11

    invoke-direct {v7, v8, v11}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_3
    check-cast v7, Ljava/text/SimpleDateFormat;

    const-wide v26, 0xff8d8d8dL

    const-string v8, "format(...)"

    if-eqz v3, :cond_8

    const v12, 0xdc22200

    invoke-virtual {v0, v12}, LfC;->Y(I)V

    sget-object v12, LyV0;->p:LBn;

    sget-object v13, LLh;->c:LW81;

    const/16 v14, 0x30

    invoke-static {v13, v12, v0, v14}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v12

    iget-wide v13, v0, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v14

    move-object/from16 v15, p3

    invoke-static {v0, v15}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v16, LUB;->S8:LTB;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_4

    invoke-virtual {v0, v9}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, LfC;->m0()V

    :goto_3
    sget-object v10, LTB;->f:LAb;

    invoke-static {v0, v12, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v12, LTB;->e:LAb;

    invoke-static {v0, v14, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    sget-object v14, LTB;->g:LAb;

    invoke-static {v0, v13, v14}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->h:Li3;

    invoke-static {v0, v13}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v11, LTB;->d:LAb;

    invoke-static {v0, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LyV0;->l:LCn;

    int-to-float v6, v6

    invoke-static {v6}, LLh;->g(F)LJh;

    move-result-object v3

    const/16 v15, 0x36

    invoke-static {v3, v5, v0, v15}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    move-object/from16 v19, v5

    move/from16 v20, v6

    iget-wide v5, v0, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v6

    sget-object v15, Le11;->a:Le11;

    move-object/from16 v22, v4

    invoke-static {v0, v15}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    invoke-virtual {v0}, LfC;->c0()V

    move-object/from16 v23, v15

    iget-boolean v15, v0, LfC;->S:Z

    if-eqz v15, :cond_5

    invoke-virtual {v0, v9}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_5
    invoke-virtual {v0}, LfC;->m0()V

    :goto_4
    invoke-static {v0, v3, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v6, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v5, v0, v14, v0, v13}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v0, v4, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3, v1, v2}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v7, v3}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v3, v7

    invoke-static/range {v26 .. v27}, LyB2;->f(J)J

    move-result-wide v6

    move-object/from16 v5, v22

    iget-object v15, v5, LN30;->h:LF92;

    const/16 v24, 0x0

    const v25, 0xfffa

    const/4 v5, 0x0

    move-object/from16 v29, v8

    move-object/from16 v28, v9

    const-wide/16 v8, 0x0

    move-object/from16 v30, v10

    const/4 v10, 0x0

    move-object/from16 v32, v11

    move-object/from16 v31, v12

    const-wide/16 v11, 0x0

    move-object/from16 v33, v13

    const/4 v13, 0x0

    move-object/from16 v34, v14

    const/4 v14, 0x0

    move-object/from16 v21, v15

    const/16 v35, 0x0

    const/16 v36, 0x36

    const-wide/16 v15, 0x0

    const/16 v37, 0x1

    const/16 v17, 0x0

    const/16 v38, 0x6

    const/16 v18, 0x0

    move-object/from16 v39, v19

    const/16 v19, 0x0

    move/from16 v40, v20

    const/16 v20, 0x0

    move-object/from16 v41, v23

    const/16 v23, 0x180

    move-object/from16 v1, v28

    move-object/from16 v45, v29

    move-object/from16 v2, v30

    move-object/from16 v43, v32

    move-object/from16 v42, v33

    move-object/from16 v44, v39

    move-object/from16 v29, v3

    move-object/from16 v28, v22

    move/from16 v3, v38

    move-object/from16 v22, v0

    move-object/from16 v0, v41

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v4, v22

    int-to-float v5, v3

    invoke-static {v0, v5}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v6

    sget-wide v7, Lzz;->c:J

    sget-object v9, LTJ1;->a:LSJ1;

    invoke-static {v6, v7, v8, v9}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v6

    const/4 v7, 0x0

    invoke-static {v6, v4, v7}, Lbq;->a(Lh11;LXB;I)V

    const/4 v6, 0x1

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    const/high16 v8, 0x3f800000    # 1.0f

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v10

    const/16 v11, 0x12

    int-to-float v11, v11

    invoke-static {v10, v11}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v10

    sget-object v11, LyV0;->b:LDn;

    invoke-static {v7, v11}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v12, v4, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v4, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v13, v4, LfC;->S:Z

    if-eqz v13, :cond_6

    invoke-virtual {v4, v1}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_6
    invoke-virtual {v4}, LfC;->m0()V

    :goto_5
    invoke-static {v4, v11, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v11, v31

    invoke-static {v4, v12, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v12, v34

    move-object/from16 v13, v42

    invoke-static {v7, v4, v12, v4, v13}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    move-object/from16 v7, v43

    invoke-static {v4, v10, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v10, LTA1;->b:LTA1;

    sget-object v14, LRq;->Companion:LPq;

    const-wide v15, 0xffffffffL

    move-object/from16 v22, v4

    invoke-static/range {v15 .. v16}, LyB2;->f(J)J

    move-result-wide v3

    new-instance v15, Lzz;

    invoke-direct {v15, v3, v4}, Lzz;-><init>(J)V

    const-wide v3, 0xff999999L

    invoke-static {v3, v4}, LyB2;->f(J)J

    move-result-wide v3

    new-instance v6, Lzz;

    invoke-direct {v6, v3, v4}, Lzz;-><init>(J)V

    filled-new-array {v15, v6}, [Lzz;

    move-result-object v3

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v14, v3}, LPq;->d(LPq;Ljava/util/List;)LxO0;

    move-result-object v3

    sget-object v4, LyV0;->g:LDn;

    invoke-virtual {v10, v4}, LTA1;->e(Lp7;)Lh11;

    move-result-object v47

    const/4 v4, 0x2

    int-to-float v4, v4

    const/16 v51, 0x0

    const/16 v52, 0xb

    const/16 v48, 0x0

    const/16 v49, 0x0

    move/from16 v50, v4

    invoke-static/range {v47 .. v52}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v4

    move/from16 v6, v50

    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v4

    invoke-static {v4, v8}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v4

    const/4 v6, 0x1

    int-to-float v8, v6

    invoke-static {v8}, LTJ1;->a(F)LSJ1;

    move-result-object v8

    invoke-static {v4, v8}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v4

    const/4 v8, 0x0

    const/4 v10, 0x6

    invoke-static {v4, v3, v8, v10}, LGz0;->y(Lh11;LRq;LAS1;I)Lh11;

    move-result-object v3

    move-object/from16 v4, v22

    const/4 v8, 0x0

    invoke-static {v3, v4, v8}, Lbq;->a(Lh11;LXB;I)V

    invoke-virtual {v4, v6}, LfC;->p(Z)V

    invoke-static/range {v40 .. v40}, LLh;->g(F)LJh;

    move-result-object v3

    move-object/from16 v8, v44

    const/16 v10, 0x36

    invoke-static {v3, v8, v4, v10}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v3

    iget-wide v14, v4, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v4, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v14

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v15, v4, LfC;->S:Z

    if-eqz v15, :cond_7

    invoke-virtual {v4, v1}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_7
    invoke-virtual {v4}, LfC;->m0()V

    :goto_6
    invoke-static {v4, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v10, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v8, v4, v12, v4, v13}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v4, v14, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v1, Ljava/util/Date;

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-direct {v1, v2, v3}, Ljava/util/Date;-><init>(J)V

    move-object/from16 v3, v29

    invoke-virtual {v3, v1}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v45

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v17, v6

    invoke-static/range {v26 .. v27}, LyB2;->f(J)J

    move-result-wide v6

    move-object/from16 v8, v28

    iget-object v2, v8, LN30;->h:LF92;

    const/16 v24, 0x0

    const v25, 0xfffa

    move v3, v5

    const/4 v5, 0x0

    move-object v10, v9

    const-wide/16 v8, 0x0

    move-object v11, v10

    const/4 v10, 0x0

    move-object v13, v11

    const-wide/16 v11, 0x0

    move-object v14, v13

    const/4 v13, 0x0

    move-object v15, v14

    const/4 v14, 0x0

    move-object/from16 v18, v15

    const-wide/16 v15, 0x0

    move/from16 v46, v17

    const/16 v17, 0x0

    move-object/from16 v19, v18

    const/16 v18, 0x0

    move-object/from16 v20, v19

    const/16 v19, 0x0

    move-object/from16 v21, v20

    const/16 v20, 0x0

    const/16 v23, 0x180

    move-object/from16 v22, v4

    move-object v4, v1

    move-object/from16 v1, v21

    move-object/from16 v21, v2

    move/from16 v2, v46

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v4, v22

    invoke-static {v0, v3}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    const-wide v5, 0xffff6b4aL

    invoke-static {v5, v6}, LyB2;->f(J)J

    move-result-wide v5

    invoke-static {v0, v5, v6, v1}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    const/4 v7, 0x0

    invoke-static {v0, v4, v7}, Lbq;->a(Lh11;LXB;I)V

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    invoke-virtual {v4, v7}, LfC;->p(Z)V

    goto :goto_7

    :cond_8
    move-object v3, v7

    move-object v2, v8

    move-object v8, v4

    move-object v4, v0

    const v0, 0xdde31c4

    invoke-virtual {v4, v0}, LfC;->Y(I)V

    new-instance v0, Ljava/util/Date;

    move-wide/from16 v5, p0

    invoke-direct {v0, v5, v6}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {v3, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static/range {v26 .. v27}, LyB2;->f(J)J

    move-result-wide v1

    iget-object v3, v8, LN30;->h:LF92;

    new-instance v14, LJ62;

    const/4 v10, 0x6

    invoke-direct {v14, v10}, LJ62;-><init>(I)V

    const/16 v24, 0x0

    const v25, 0xfdf8

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v23, 0x1b0

    move-object/from16 v5, p3

    move-wide v6, v1

    move-object/from16 v21, v3

    move-object/from16 v22, v4

    move-object v4, v0

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v4, v22

    const/4 v7, 0x0

    invoke-virtual {v4, v7}, LfC;->p(Z)V

    goto :goto_7

    :cond_9
    move-object v4, v0

    invoke-virtual {v4}, LfC;->R()V

    :goto_7
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_a

    new-instance v0, LX8;

    move-wide/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, LX8;-><init>(JLjava/lang/Long;Lh11;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final p(Lte0;LXB;)V
    .locals 1

    check-cast p1, LfC;

    iget-object p1, p1, LfC;->M:LYB;

    iget-object p1, p1, LYB;->b:Lqv;

    iget-object p1, p1, Lqv;->f:Ljg1;

    sget-object v0, LGf1;->d:LGf1;

    invoke-virtual {p1, v0}, Ljg1;->a0(LS80;)V

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, LGz0;->Y(Ljg1;ILjava/lang/Object;)V

    return-void
.end method

.method public static final q(LXB;Lh11;)V
    .locals 6

    sget-object v0, Li9;->j:Li9;

    move-object v1, p0

    check-cast v1, LfC;

    iget-wide v2, v1, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-static {p0, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    invoke-virtual {v1}, LfC;->l()Lsn1;

    move-result-object v3

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    iget-object v5, v1, LfC;->a:LG;

    invoke-virtual {v1}, LfC;->c0()V

    iget-boolean v5, v1, LfC;->S:Z

    if-eqz v5, :cond_0

    invoke-virtual {v1, v4}, LfC;->k(Lte0;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, LfC;->m0()V

    :goto_0
    sget-object v4, LTB;->f:LAb;

    invoke-static {p0, v0, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->e:LAb;

    invoke-static {p0, v3, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LTB;->h:Li3;

    invoke-static {p0, v0}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v0, LTB;->d:LAb;

    invoke-static {p0, p1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget-object v0, LTB;->g:LAb;

    invoke-static {p0, p1, v0}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    const/4 p0, 0x1

    invoke-virtual {v1, p0}, LfC;->p(Z)V

    return-void
.end method

.method public static final r(LRc0;Ljava/lang/String;)LRc0;
    .locals 0

    invoke-static {p1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object p1

    invoke-virtual {p0, p1}, LRc0;->a(Lo41;)LRc0;

    move-result-object p0

    return-object p0
.end method

.method public static final s(Landroid/view/ViewGroup;)LfJ1;
    .locals 4

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    instance-of v3, v2, LfJ1;

    if-eqz v3, :cond_0

    check-cast v2, LfJ1;

    return-object v2

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    new-instance v0, LfJ1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, LfJ1;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-object v0
.end method

.method public static final t(Landroid/view/View;)Landroid/view/ViewGroup;
    .locals 2

    :goto_0
    instance-of v0, p0, Landroid/view/ViewGroup;

    if-nez v0, :cond_1

    move-object v0, p0

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    instance-of v1, v0, Landroid/view/View;

    if-eqz v1, :cond_0

    move-object p0, v0

    goto :goto_0

    :cond_0
    const-string v0, "Couldn\'t find a valid parent for "

    const-string v1, ". Are you overriding LocalView and providing a View that is not attached to the view hierarchy?"

    invoke-static {p0, v0, v1}, LMm1;->q(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    check-cast p0, Landroid/view/ViewGroup;

    return-object p0
.end method

.method public static final u(Ljava/util/List;LWJ;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LDJ;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LDJ;

    iget v1, v0, LDJ;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LDJ;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LDJ;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, LDJ;->h:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LDJ;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, LDJ;->g:Ljava/util/Iterator;

    iget-object p1, v0, LDJ;->f:Ljava/io/Serializable;

    check-cast p1, LYE1;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, LDJ;->f:Ljava/io/Serializable;

    check-cast p0, Ljava/util/List;

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, LFJ;

    const/4 v5, 0x0

    invoke-direct {v2, p0, p2, v5}, LFJ;-><init>(Ljava/util/List;Ljava/util/ArrayList;LyF;)V

    iput-object p2, v0, LDJ;->f:Ljava/io/Serializable;

    iput v4, v0, LDJ;->i:I

    invoke-virtual {p1, v2, v0}, LWJ;->a(LFJ;LAF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_4

    goto :goto_4

    :cond_4
    move-object p0, p2

    :goto_1
    new-instance p1, LYE1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_5
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lkotlin/jvm/functions/Function1;

    :try_start_1
    iput-object p1, v0, LDJ;->f:Ljava/io/Serializable;

    iput-object p0, v0, LDJ;->g:Ljava/util/Iterator;

    iput v3, v0, LDJ;->i:I

    invoke-interface {p2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p2, v1, :cond_5

    goto :goto_4

    :goto_3
    iget-object v2, p1, LYE1;->a:Ljava/lang/Object;

    if-nez v2, :cond_6

    iput-object p2, p1, LYE1;->a:Ljava/lang/Object;

    goto :goto_2

    :cond_6
    check-cast v2, Ljava/lang/Throwable;

    invoke-static {v2, p2}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    goto :goto_2

    :cond_7
    iget-object p0, p1, LYE1;->a:Ljava/lang/Object;

    check-cast p0, Ljava/lang/Throwable;

    if-nez p0, :cond_8

    sget-object v1, LTi2;->a:LTi2;

    :goto_4
    return-object v1

    :cond_8
    throw p0
.end method

.method public static final v(LY2;LQP1;)V
    .locals 4

    iget-object v0, p1, LQP1;->d:LKP1;

    iget-object v1, v0, LKP1;->a:LO31;

    sget-object v2, LUP1;->y:LXP1;

    iget-object v0, v0, LKP1;->a:LO31;

    invoke-virtual {v0, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v0, v2

    :cond_0
    check-cast v0, LqJ1;

    invoke-static {p1}, LQF0;->d(LQP1;)Z

    move-result p1

    if-eqz p1, :cond_a

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    iget p1, v0, LqJ1;->a:I

    const/16 v0, 0x8

    if-ne p1, v0, :cond_2

    goto :goto_2

    :cond_2
    :goto_0
    sget-object p1, LJP1;->y:LXP1;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_3

    move-object p1, v2

    :cond_3
    check-cast p1, Lz2;

    if-eqz p1, :cond_4

    new-instance v0, LT2;

    const v3, 0x1020046

    iget-object p1, p1, Lz2;->a:Ljava/lang/String;

    invoke-direct {v0, v3, p1}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, v0}, LY2;->b(LT2;)V

    :cond_4
    sget-object p1, LJP1;->A:LXP1;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_5

    move-object p1, v2

    :cond_5
    check-cast p1, Lz2;

    if-eqz p1, :cond_6

    new-instance v0, LT2;

    const v3, 0x1020047

    iget-object p1, p1, Lz2;->a:Ljava/lang/String;

    invoke-direct {v0, v3, p1}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, v0}, LY2;->b(LT2;)V

    :cond_6
    sget-object p1, LJP1;->z:LXP1;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_7

    move-object p1, v2

    :cond_7
    check-cast p1, Lz2;

    if-eqz p1, :cond_8

    new-instance v0, LT2;

    const v3, 0x1020048

    iget-object p1, p1, Lz2;->a:Ljava/lang/String;

    invoke-direct {v0, v3, p1}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, v0}, LY2;->b(LT2;)V

    :cond_8
    sget-object p1, LJP1;->B:LXP1;

    invoke-virtual {v1, p1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-nez p1, :cond_9

    goto :goto_1

    :cond_9
    move-object v2, p1

    :goto_1
    check-cast v2, Lz2;

    if-eqz v2, :cond_a

    new-instance p1, LT2;

    const v0, 0x1020049

    iget-object v1, v2, Lz2;->a:Ljava/lang/String;

    invoke-direct {p1, v0, v1}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {p0, p1}, LY2;->b(LT2;)V

    :cond_a
    :goto_2
    return-void
.end method

.method public static final w(Lgv0;FLcv0;LXB;)Ldv0;
    .locals 9

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    sget-object v4, Lsh0;->b:Lnf2;

    const v7, 0x81b8

    const/4 v8, 0x0

    move-object v1, p0

    move-object v5, p2

    move-object v6, p3

    invoke-static/range {v1 .. v8}, LGz0;->x(Lgv0;Ljava/lang/Number;Ljava/lang/Number;Lnf2;Lcv0;LXB;II)Ldv0;

    move-result-object p0

    return-object p0
.end method

.method public static final x(Lgv0;Ljava/lang/Number;Ljava/lang/Number;Lnf2;Lcv0;LXB;II)Ldv0;
    .locals 7

    check-cast p5, LfC;

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p7

    sget-object v0, LWB;->a:LZ81;

    if-ne p7, v0, :cond_0

    new-instance v1, Ldv0;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    invoke-direct/range {v1 .. v6}, Ldv0;-><init>(Lgv0;Ljava/lang/Number;Ljava/lang/Number;Lnf2;Lcv0;)V

    invoke-virtual {p5, v1}, LfC;->j0(Ljava/lang/Object;)V

    move-object p7, v1

    goto :goto_0

    :cond_0
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v6, p4

    :goto_0
    check-cast p7, Ldv0;

    const p0, 0xe000

    and-int/2addr p0, p6

    xor-int/lit16 p0, p0, 0x6000

    const/16 p1, 0x4000

    if-le p0, p1, :cond_1

    invoke-virtual {p5, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result p0

    if-nez p0, :cond_2

    :cond_1
    and-int/lit16 p0, p6, 0x6000

    if-ne p0, p1, :cond_3

    :cond_2
    const/4 p0, 0x1

    goto :goto_1

    :cond_3
    const/4 p0, 0x0

    :goto_1
    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_4

    if-ne p1, v0, :cond_5

    :cond_4
    new-instance p1, Lhv0;

    invoke-direct {p1, v3, p7, v4, v6}, Lhv0;-><init>(Ljava/lang/Number;Ldv0;Ljava/lang/Number;Lcv0;)V

    invoke-virtual {p5, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast p1, Lte0;

    invoke-static {p1, p5}, LGz0;->p(Lte0;LXB;)V

    invoke-virtual {p5, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result p0

    invoke-virtual {p5}, LfC;->L()Ljava/lang/Object;

    move-result-object p1

    if-nez p0, :cond_6

    if-ne p1, v0, :cond_7

    :cond_6
    new-instance p1, LS;

    const/16 p0, 0xe

    invoke-direct {p1, p0, v2, p7}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p5, p1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast p1, Lkotlin/jvm/functions/Function1;

    invoke-static {p7, p1, p5}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    return-object p7
.end method

.method public static y(Lh11;LRq;LAS1;I)Lh11;
    .locals 6

    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_0

    sget-object p2, LeM;->d:Lcl0;

    :cond_0
    move-object v4, p2

    new-instance v0, Lwl;

    const-wide/16 v1, 0x0

    const/4 v5, 0x1

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Lwl;-><init>(JLRq;LAS1;I)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final z(Lh11;JLAS1;)Lh11;
    .locals 6

    new-instance v0, Lwl;

    const/4 v3, 0x0

    const/4 v5, 0x2

    move-wide v1, p1

    move-object v4, p3

    invoke-direct/range {v0 .. v5}, Lwl;-><init>(JLRq;LAS1;I)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method
