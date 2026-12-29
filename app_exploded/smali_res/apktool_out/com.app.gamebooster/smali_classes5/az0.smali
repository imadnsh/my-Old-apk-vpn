.class public abstract Laz0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LwN;

.field public static final b:LeZ;

.field public static final c:LQW;

.field public static final d:Lra1;

.field public static final e:Lwg1;

.field public static f:Ljava/util/ArrayList;

.field public static g:Ljava/lang/reflect/Constructor;

.field public static h:Ljava/lang/reflect/Method;

.field public static i:Ljava/lang/reflect/Method;

.field public static j:Ljava/util/concurrent/ScheduledExecutorService;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LwN;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LwN;-><init>(I)V

    sput-object v0, Laz0;->a:LwN;

    new-instance v0, LeZ;

    invoke-direct {v0, v1}, LeZ;-><init>(I)V

    sput-object v0, Laz0;->b:LeZ;

    new-instance v0, LQW;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, LU81;-><init>(I)V

    sput-object v0, Laz0;->c:LQW;

    new-instance v0, Lra1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Laz0;->d:Lra1;

    new-instance v0, Lwg1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Laz0;->e:Lwg1;

    return-void
.end method

.method public static B(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 5

    const-string v0, "context"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Landroid/os/Build;->BRAND:Ljava/lang/String;

    const-string v1, "BRAND"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v2, "toLowerCase(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v3, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    const-string v4, "MANUFACTURER"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "xiaomi"

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    const-string v2, "android.settings.WIRELESS_SETTINGS"

    if-nez v1, :cond_1

    const-string v1, "poco"

    invoke-static {v0, v1, v3}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "redmi"

    invoke-static {v0, v1, v3}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    return-void

    :cond_1
    :goto_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.miui.networkassistant"

    const-string v4, "com.miui.networkassistant.ui.activity.TrafficManageActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    new-instance v1, Landroid/content/ComponentName;

    const-string v3, "com.xiaomi.networkbooster"

    const-string v4, "com.xiaomi.networkbooster.ui.MainActivity"

    invoke-direct {v1, v3, v4}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.WIFI_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_4
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.settings.DATA_ROAMING_SETTINGS"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result v0

    if-eqz v0, :cond_5

    :goto_1
    return-void

    :cond_5
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-static {p0, v0}, Laz0;->L(Landroid/content/Context;Landroid/content/Intent;)Z

    return-void
.end method

.method public static C(I[BI)I
    .locals 7

    :goto_0
    if-ge p0, p2, :cond_0

    aget-byte v0, p1, p0

    if-ltz v0, :cond_0

    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    if-lt p0, p2, :cond_1

    return v0

    :cond_1
    :goto_1
    if-lt p0, p2, :cond_2

    return v0

    :cond_2
    add-int/lit8 v1, p0, 0x1

    aget-byte v2, p1, p0

    if-gez v2, :cond_b

    const/16 v3, -0x20

    const/16 v4, -0x41

    if-ge v2, v3, :cond_4

    if-lt v1, p2, :cond_3

    return v2

    :cond_3
    const/16 v3, -0x3e

    if-lt v2, v3, :cond_a

    add-int/lit8 p0, p0, 0x2

    aget-byte v1, p1, v1

    if-le v1, v4, :cond_1

    goto :goto_2

    :cond_4
    const/16 v5, -0x10

    if-ge v2, v5, :cond_8

    add-int/lit8 v5, p2, -0x1

    if-lt v1, v5, :cond_5

    invoke-static {v1, p1, p2}, Laz0;->t(I[BI)I

    move-result p0

    return p0

    :cond_5
    add-int/lit8 v5, p0, 0x2

    aget-byte v1, p1, v1

    if-gt v1, v4, :cond_a

    const/16 v6, -0x60

    if-ne v2, v3, :cond_6

    if-lt v1, v6, :cond_a

    :cond_6
    const/16 v3, -0x13

    if-ne v2, v3, :cond_7

    if-ge v1, v6, :cond_a

    :cond_7
    add-int/lit8 p0, p0, 0x3

    aget-byte v1, p1, v5

    if-le v1, v4, :cond_1

    goto :goto_2

    :cond_8
    add-int/lit8 v3, p2, -0x2

    if-lt v1, v3, :cond_9

    invoke-static {v1, p1, p2}, Laz0;->t(I[BI)I

    move-result p0

    return p0

    :cond_9
    add-int/lit8 v3, p0, 0x2

    aget-byte v1, p1, v1

    if-gt v1, v4, :cond_a

    shl-int/lit8 v2, v2, 0x1c

    add-int/lit8 v1, v1, 0x70

    add-int/2addr v1, v2

    shr-int/lit8 v1, v1, 0x1e

    if-nez v1, :cond_a

    add-int/lit8 v1, p0, 0x3

    aget-byte v2, p1, v3

    if-gt v2, v4, :cond_a

    add-int/lit8 p0, p0, 0x4

    aget-byte v1, p1, v1

    if-le v1, v4, :cond_1

    :cond_a
    :goto_2
    const/4 p0, -0x1

    return p0

    :cond_b
    move p0, v1

    goto :goto_1
.end method

.method public static D(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 15

    move-object/from16 v1, p3

    const-string v2, "context"

    invoke-static {p0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Laz0;->d:Lra1;

    const-string v3, "config"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "notification"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type android.app.NotificationManager"

    invoke-static {v2, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Landroid/app/NotificationManager;

    const-string v3, "mgm_channel"

    invoke-virtual {v2, v3}, Landroid/app/NotificationManager;->getNotificationChannel(Ljava/lang/String;)Landroid/app/NotificationChannel;

    move-result-object v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    new-instance v4, Landroid/app/NotificationChannel;

    const-string v5, "app Referral"

    const/4 v6, 0x3

    invoke-direct {v4, v3, v5, v6}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    invoke-virtual {v2, v4}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    const-string v2, "NotificationHelper"

    const-string v3, "Channel created \u2014 id=mgm_channel"

    invoke-static {v2, v3}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    const-string v2, "mgm_realtime"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    const-string v3, "local-scheduled"

    :goto_1
    move-object v4, v3

    goto :goto_2

    :cond_1
    const-string v3, "mgm-local"

    goto :goto_1

    :goto_2
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const-string v2, "promotional"

    :goto_3
    move-object v5, v2

    goto :goto_4

    :cond_2
    const-string v2, "info"

    goto :goto_3

    :goto_4
    const-string v2, "mgm_dailygg_streak"

    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v1, "mgm-dailygg-singleton"

    invoke-static {v1, v1, v2}, LGj1;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    move-object/from16 v3, p4

    move-object/from16 v2, p5

    goto :goto_5

    :cond_3
    sget-object v2, LGj1;->a:Ljava/lang/Object;

    const-string v2, "mgm-"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v3, p4

    move-object/from16 v2, p5

    invoke-static {v1, v3, v2}, LGj1;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    :goto_5
    const-string v8, "app://route/ReferAFriend?adj_t=25egyuo9"

    move-object v0, p0

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    invoke-static/range {v0 .. v8}, LGj1;->a(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/app/PendingIntent;

    move-result-object v13

    new-instance v9, Lsa1;

    const-string v10, "mgm_channel"

    const/16 v14, 0x30

    move-object/from16 v11, p1

    move-object/from16 v12, p2

    invoke-direct/range {v9 .. v14}, Lsa1;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/app/PendingIntent;I)V

    invoke-static {p0, v1, v9}, LYI;->G(Landroid/content/Context;ILsa1;)Z

    move-result v0

    return v0
.end method

.method public static E()V
    .locals 4

    sget-object v0, Laz0;->g:Ljava/lang/reflect/Constructor;

    if-eqz v0, :cond_1

    sget-object v0, Laz0;->h:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_1

    sget-object v0, Laz0;->i:Ljava/lang/reflect/Method;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    const-string v0, "androidx.media3.effect.ScaleAndRotateTransformation$Builder"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2

    sput-object v2, Laz0;->g:Ljava/lang/reflect/Constructor;

    sget-object v2, Ljava/lang/Float;->TYPE:Ljava/lang/Class;

    filled-new-array {v2}, [Ljava/lang/Class;

    move-result-object v2

    const-string v3, "setRotationDegrees"

    invoke-virtual {v0, v3, v2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v2

    sput-object v2, Laz0;->h:Ljava/lang/reflect/Method;

    const-string v2, "build"

    invoke-virtual {v0, v2, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    sput-object v0, Laz0;->i:Ljava/lang/reflect/Method;

    return-void
.end method

.method public static F(Ljava/util/List;)Ljava/util/List;
    .locals 1

    instance-of v0, p0, Lns0;

    if-eqz v0, :cond_0

    check-cast p0, Lns0;

    invoke-virtual {p0}, Lns0;->x()Lns0;

    move-result-object p0

    return-object p0

    :cond_0
    instance-of v0, p0, LKP0;

    if-eqz v0, :cond_1

    check-cast p0, LKP0;

    iget-object p0, p0, LKP0;->a:Ljava/util/List;

    return-object p0

    :cond_1
    instance-of v0, p0, Ljava/util/RandomAccess;

    if-eqz v0, :cond_2

    new-instance v0, LIP0;

    invoke-direct {v0, p0}, LKP0;-><init>(Ljava/util/List;)V

    return-object v0

    :cond_2
    new-instance v0, LKP0;

    invoke-direct {v0, p0}, LKP0;-><init>(Ljava/util/List;)V

    return-object v0
.end method

.method public static final G(Lh11;LdO1;LFg1;Ls9;ZLa90;Lt31;Lzk1;)Lh11;
    .locals 10

    sget v0, LZx;->a:F

    sget-object v0, LFg1;->a:LFg1;

    sget-object v1, Le11;->a:Le11;

    if-ne p2, v0, :cond_0

    sget-object v0, Lcl0;->c:Lcl0;

    invoke-static {v1, v0}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, Lcl0;->b:Lcl0;

    invoke-static {v1, v0}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    :goto_0
    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    new-instance v0, LJN1;

    const/4 v9, 0x0

    const/4 v8, 0x0

    move-object v6, p1

    move-object v5, p2

    move-object v1, p3

    move v7, p4

    move-object v3, p5

    move-object/from16 v4, p6

    move-object/from16 v2, p7

    invoke-direct/range {v0 .. v9}, LJN1;-><init>(Ls9;LJq;La90;Ls31;LFg1;LdO1;ZZZ)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final H(LDb;I)Lyb;
    .locals 3

    invoke-virtual {p0}, LDb;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/compose/ui/node/LayoutNode;

    iget v2, v2, Landroidx/compose/ui/node/LayoutNode;->b:I

    if-ne v2, p1, :cond_0

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    check-cast v0, Ljava/util/Map$Entry;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lyb;

    return-object p0

    :cond_2
    return-object v1
.end method

.method public static final I(I)Ljava/lang/String;
    .locals 1

    if-nez p0, :cond_0

    const-string p0, "android.widget.Button"

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    const-string p0, "android.widget.CheckBox"

    return-object p0

    :cond_1
    const/4 v0, 0x3

    if-ne p0, v0, :cond_2

    const-string p0, "android.widget.RadioButton"

    return-object p0

    :cond_2
    const/4 v0, 0x5

    if-ne p0, v0, :cond_3

    const-string p0, "android.widget.ImageView"

    return-object p0

    :cond_3
    const/4 v0, 0x6

    if-ne p0, v0, :cond_4

    const-string p0, "android.widget.Spinner"

    return-object p0

    :cond_4
    const/4 v0, 0x7

    if-ne p0, v0, :cond_5

    const-string p0, "android.widget.NumberPicker"

    return-object p0

    :cond_5
    const/4 p0, 0x0

    return-object p0
.end method

.method public static J(Ljava/util/List;LDe0;)Ljava/util/AbstractList;
    .locals 1

    if-eqz p0, :cond_0

    new-instance v0, LMP0;

    invoke-direct {v0, p0, p1}, LMP0;-><init>(Ljava/util/List;LDe0;)V

    return-object v0

    :cond_0
    new-instance v0, LNP0;

    invoke-direct {v0, p0, p1}, LNP0;-><init>(Ljava/util/List;LDe0;)V

    return-object v0
.end method

.method public static final K(LhQ1;Ljava/lang/Object;)V
    .locals 2

    invoke-interface {p0, p1}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, LMv;

    if-nez v1, :cond_0

    check-cast v0, LTi2;

    return-void

    :cond_0
    new-instance v0, LQv;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, LQv;-><init>(LhQ1;Ljava/lang/Object;LyF;)V

    sget-object p0, Lp00;->a:Lp00;

    invoke-static {p0, v0}, Lth0;->T(LHG;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LNv;

    iget-object p0, p0, LNv;->a:Ljava/lang/Object;

    return-void
.end method

.method public static L(Landroid/content/Context;Landroid/content/Intent;)Z
    .locals 1

    const/high16 v0, 0x10000000

    :try_start_0
    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-static {p0, p1}, Laz0;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p0, 0x1

    return p0

    :catch_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final a(Lh11;ZLkotlin/jvm/functions/Function1;ZLXB;I)V
    .locals 23

    move-object/from16 v1, p2

    move/from16 v7, p5

    const-string v0, "onCheckedChange"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v5, p4

    check-cast v5, LfC;

    const v0, -0x2492146b

    invoke-virtual {v5, v0}, LfC;->a0(I)LfC;

    or-int/lit8 v0, v7, 0x6

    and-int/lit8 v2, v7, 0x30

    if-nez v2, :cond_1

    move/from16 v2, p1

    invoke-virtual {v5, v2}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_0

    const/16 v3, 0x20

    goto :goto_0

    :cond_0
    const/16 v3, 0x10

    :goto_0
    or-int/2addr v0, v3

    goto :goto_1

    :cond_1
    move/from16 v2, p1

    :goto_1
    and-int/lit16 v3, v7, 0x180

    if-nez v3, :cond_3

    invoke-virtual {v5, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x100

    goto :goto_2

    :cond_2
    const/16 v3, 0x80

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v7, 0xc00

    if-nez v3, :cond_5

    move/from16 v3, p3

    invoke-virtual {v5, v3}, LfC;->g(Z)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x800

    goto :goto_3

    :cond_4
    const/16 v4, 0x400

    :goto_3
    or-int/2addr v0, v4

    goto :goto_4

    :cond_5
    move/from16 v3, p3

    :goto_4
    and-int/lit16 v4, v0, 0x493

    const/16 v6, 0x492

    if-eq v4, v6, :cond_6

    const/4 v4, 0x1

    goto :goto_5

    :cond_6
    const/4 v4, 0x0

    :goto_5
    and-int/lit8 v6, v0, 0x1

    invoke-virtual {v5, v6, v4}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_7

    const/4 v4, 0x0

    const v6, 0x7fffc

    sget-object v8, Le11;->a:Le11;

    const/4 v9, 0x0

    invoke-static {v8, v9, v9, v4, v6}, LCg2;->Y(Lh11;FFLAS1;I)Lh11;

    move-result-object v4

    move-object v6, v8

    sget-wide v8, Li30;->g:J

    sget-wide v10, Li30;->h:J

    sget-wide v14, Li30;->c:J

    sget-wide v16, Li30;->d:J

    const-wide/16 v18, 0x0

    const v21, 0xff8c

    move-wide v12, v8

    move-object/from16 v20, v5

    move-object/from16 v22, v6

    invoke-static/range {v8 .. v21}, LHP;->o(JJJJJJLXB;I)Lk42;

    move-result-object v5

    shr-int/lit8 v6, v0, 0x3

    and-int/lit8 v6, v6, 0x7e

    const v8, 0xe000

    shl-int/lit8 v0, v0, 0x3

    and-int/2addr v0, v8

    or-int/2addr v6, v0

    move v0, v2

    move-object v2, v4

    move-object v4, v5

    move-object/from16 v5, v20

    invoke-static/range {v0 .. v6}, Lp42;->a(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;LXB;I)V

    move-object/from16 v1, v22

    goto :goto_6

    :cond_7
    move-object/from16 v20, v5

    invoke-virtual/range {v20 .. v20}, LfC;->R()V

    move-object/from16 v1, p0

    :goto_6
    invoke-virtual/range {v20 .. v20}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_8

    new-instance v0, Lw30;

    move/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move v5, v7

    invoke-direct/range {v0 .. v5}, Lw30;-><init>(Lh11;ZLkotlin/jvm/functions/Function1;ZI)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final b(Lh11;LwB;LXB;I)V
    .locals 10

    check-cast p2, LfC;

    const v0, 0x2f1e7ec1

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    const/4 v1, 0x4

    const/4 v2, 0x2

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v3, p3, 0x30

    if-nez v3, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit8 v3, v0, 0x13

    const/16 v4, 0x12

    const/4 v5, 0x1

    if-eq v3, v4, :cond_4

    move v3, v5

    goto :goto_3

    :cond_4
    const/4 v3, 0x0

    :goto_3
    and-int/2addr v0, v5

    invoke-virtual {p2, v0, v3}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v3, LWB;->a:LZ81;

    if-ne v0, v3, :cond_5

    sget-object v0, LY81;->g:LY81;

    new-instance v4, LOl1;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v0}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    invoke-virtual {p2, v4}, LfC;->j0(Ljava/lang/Object;)V

    move-object v0, v4

    :cond_5
    move-object v6, v0

    check-cast v6, LV31;

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_6

    new-instance v0, Lab;

    const/16 v3, 0xc

    invoke-direct {v0, v6, v3}, Lab;-><init>(LV31;I)V

    invoke-virtual {p2, v0}, LfC;->j0(Ljava/lang/Object;)V

    :cond_6
    move-object v9, v0

    check-cast v9, Lte0;

    sget-object v0, LWP;->a:LAq1;

    sget-object v0, LCg2;->b:LwB;

    const/4 v3, 0x6

    invoke-static {v0, p2, v3}, Lbv2;->j(LwB;LXB;I)Lbn;

    move-result-object v8

    invoke-static {v9, p2, v2}, Lbv2;->G(Lte0;LXB;I)LYa;

    move-result-object v0

    sget-object v2, Lo72;->b:LYC;

    invoke-virtual {v2, v0}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    sget-object v2, Lo72;->a:LYC;

    invoke-virtual {v2, v8}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    filled-new-array {v0, v2}, [Lfv1;

    move-result-object v0

    new-instance v4, Loo1;

    move-object v5, p0

    move-object v7, p1

    invoke-direct/range {v4 .. v9}, Loo1;-><init>(Lh11;LV31;LwB;Lbn;Lte0;)V

    const p0, 0x3fd00381

    invoke-static {p0, v4, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p0

    const/16 p1, 0x38

    invoke-static {v0, p0, p2, p1}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    goto :goto_4

    :cond_7
    move-object v5, p0

    move-object v7, p1

    invoke-virtual {p2}, LfC;->R()V

    :goto_4
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p0

    if-eqz p0, :cond_8

    new-instance p1, LZa;

    invoke-direct {p1, v5, v7, p3, v1}, LZa;-><init>(Lh11;LwB;II)V

    iput-object p1, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_8
    return-void
.end method

.method public static final c(Lh11;LwB;LXB;I)V
    .locals 9

    check-cast p2, LfC;

    const v0, 0x94b3c0e

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p3

    goto :goto_1

    :cond_1
    move v0, p3

    :goto_1
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p2, p1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit8 v1, v0, 0x13

    const/16 v2, 0x12

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_4

    move v1, v4

    goto :goto_3

    :cond_4
    move v1, v3

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p2, v2, v1}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_b

    sget-object v1, Lo72;->a:LYC;

    invoke-virtual {p2, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_5

    move v1, v4

    goto :goto_4

    :cond_5
    move v1, v3

    :goto_4
    sget-object v2, Lo72;->b:LYC;

    invoke-virtual {p2, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_6

    move v2, v4

    goto :goto_5

    :cond_6
    move v2, v3

    :goto_5
    if-eqz v1, :cond_8

    if-eqz v2, :cond_8

    const v1, -0x75d97e52    # -8.016999E-33f

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    sget-object v1, LyV0;->b:LDn;

    invoke-static {v4, v1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    iget-wide v5, p2, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {p2}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {p2, p0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {p2}, LfC;->c0()V

    iget-boolean v8, p2, LfC;->S:Z

    if-eqz v8, :cond_7

    invoke-virtual {p2, v7}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_7
    invoke-virtual {p2}, LfC;->m0()V

    :goto_6
    sget-object v7, LTB;->f:LAb;

    invoke-static {p2, v1, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p2, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sget-object v2, LTB;->g:LAb;

    invoke-static {p2, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->h:Li3;

    invoke-static {p2, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v1, LTB;->d:LAb;

    invoke-static {p2, v6, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, p2, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v4}, LfC;->p(Z)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    goto :goto_7

    :cond_8
    if-eqz v1, :cond_9

    const v1, -0x75d6974a

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p0, p1, p2, v0}, Lbv2;->c(Lh11;LwB;LXB;I)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    goto :goto_7

    :cond_9
    if-eqz v2, :cond_a

    const v1, -0x75d44a4a

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p0, p1, p2, v0}, LWP;->d(Lh11;LwB;LXB;I)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    goto :goto_7

    :cond_a
    const v1, -0x75d24cd9

    invoke-virtual {p2, v1}, LfC;->Y(I)V

    and-int/lit8 v0, v0, 0x7e

    invoke-static {p0, p1, p2, v0}, Laz0;->b(Lh11;LwB;LXB;I)V

    invoke-virtual {p2, v3}, LfC;->p(Z)V

    goto :goto_7

    :cond_b
    invoke-virtual {p2}, LfC;->R()V

    :goto_7
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_c

    new-instance v0, LZa;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p1, p3, v1}, LZa;-><init>(Lh11;LwB;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static d([F)F
    .locals 8

    array-length v0, p0

    const/4 v1, 0x6

    const/4 v2, 0x0

    if-ge v0, v1, :cond_0

    return v2

    :cond_0
    const/4 v0, 0x0

    aget v0, p0, v0

    const/4 v1, 0x1

    aget v1, p0, v1

    const/4 v3, 0x2

    aget v3, p0, v3

    const/4 v4, 0x3

    aget v4, p0, v4

    const/4 v5, 0x4

    aget v5, p0, v5

    const/4 v6, 0x5

    aget p0, p0, v6

    mul-float v6, v0, v4

    mul-float v7, v1, v5

    add-float/2addr v7, v6

    mul-float v6, v3, p0

    add-float/2addr v6, v7

    mul-float/2addr v4, v5

    sub-float/2addr v6, v4

    mul-float/2addr v1, v3

    sub-float/2addr v6, v1

    mul-float/2addr v0, p0

    sub-float/2addr v6, v0

    const/high16 p0, 0x3f000000    # 0.5f

    mul-float/2addr v6, p0

    cmpg-float p0, v6, v2

    if-gez p0, :cond_1

    neg-float p0, v6

    return p0

    :cond_1
    return v6
.end method

.method public static final e(LAD1;Ljava/lang/Throwable;)V
    .locals 1

    instance-of v0, p1, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ljava/util/concurrent/CancellationException;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    const-string v0, "Channel was consumed, consumer had failed"

    invoke-static {v0, p1}, LHP;->b(Ljava/lang/String;Ljava/lang/Throwable;)Ljava/util/concurrent/CancellationException;

    move-result-object v0

    :cond_1
    invoke-interface {p0, v0}, LAD1;->c(Ljava/util/concurrent/CancellationException;)V

    return-void
.end method

.method public static f(LJo;Landroid/graphics/drawable/Drawable;II)LKo;
    .locals 7

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getCurrent()Landroid/graphics/drawable/Drawable;

    move-result-object p1

    instance-of v0, p1, Landroid/graphics/drawable/BitmapDrawable;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    check-cast p1, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {p1}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p1

    goto/16 :goto_2

    :cond_0
    instance-of v0, p1, Landroid/graphics/drawable/Animatable;

    const/4 v2, 0x0

    if-nez v0, :cond_6

    const-string v0, "Unable to draw "

    const/4 v3, 0x5

    const-string v4, "DrawableToBitmap"

    const/high16 v5, -0x80000000

    if-ne p2, v5, :cond_2

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v6

    if-gtz v6, :cond_2

    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic width"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    move-object p1, v2

    goto :goto_1

    :cond_2
    if-ne p3, v5, :cond_3

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v5

    if-gtz v5, :cond_3

    invoke-static {v4, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " to Bitmap with Target.SIZE_ORIGINAL because the Drawable has no intrinsic height"

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result v0

    if-lez v0, :cond_4

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicWidth()I

    move-result p2

    :cond_4
    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result v0

    if-lez v0, :cond_5

    invoke-virtual {p1}, Landroid/graphics/drawable/Drawable;->getIntrinsicHeight()I

    move-result p3

    :cond_5
    sget-object v0, LKd2;->d:Ljava/util/concurrent/locks/Lock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-interface {p0, p2, p3, v3}, LJo;->i(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    :try_start_0
    new-instance v4, Landroid/graphics/Canvas;

    invoke-direct {v4, v3}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-virtual {p1, v1, v1, p2, p3}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    invoke-virtual {p1, v4}, Landroid/graphics/drawable/Drawable;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {v4, v2}, Landroid/graphics/Canvas;->setBitmap(Landroid/graphics/Bitmap;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    move-object p1, v3

    :goto_1
    const/4 v1, 0x1

    goto :goto_2

    :catchall_0
    move-exception p0

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw p0

    :cond_6
    move-object p1, v2

    :goto_2
    if-eqz v1, :cond_7

    goto :goto_3

    :cond_7
    sget-object p0, Laz0;->c:LQW;

    :goto_3
    invoke-static {p0, p1}, LKo;->b(LJo;Landroid/graphics/Bitmap;)LKo;

    move-result-object p0

    return-object p0
.end method

.method public static g(LRc0;LyR0;Ls11;Ljava/io/InputStream;)Lzr;
    .locals 7

    const-string v0, "fqName"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "module"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    sget-object v0, Lvr;->f:Lvr;

    invoke-static {p3}, Luh0;->M(Ljava/io/InputStream;)Lvr;

    move-result-object v6

    sget-object v0, Lvr;->f:Lvr;

    iget v1, v6, LRn;->c:I

    const-string v2, "ourVersion"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v2, v0, LRn;->c:I

    iget v3, v0, LRn;->b:I

    iget v4, v6, LRn;->b:I

    if-nez v4, :cond_0

    if-nez v3, :cond_2

    if-ne v1, v2, :cond_2

    goto :goto_0

    :cond_0
    if-ne v4, v3, :cond_2

    if-gt v1, v2, :cond_2

    :goto_0
    new-instance v1, LX40;

    invoke-direct {v1}, LX40;-><init>()V

    invoke-static {v1}, LAr;->a(LX40;)V

    sget-object v2, Lqu1;->k:LtD0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lez;

    invoke-direct {v3, p3}, Lez;-><init>(Ljava/io/InputStream;)V

    invoke-interface {v2, v3, v1}, LXl1;->a(Lez;LX40;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LD1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    :try_start_1
    invoke-virtual {v3, v2}, Lez;->a(I)V
    :try_end_1
    .catch Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-interface {v1}, La01;->isInitialized()Z

    move-result v2

    if-eqz v2, :cond_1

    check-cast v1, Lqu1;

    :goto_1
    move-object v5, v1

    goto :goto_2

    :cond_1
    new-instance p0, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;

    invoke-direct {p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/UninitializedMessageException;-><init>()V

    new-instance p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;-><init>(Ljava/lang/String;)V

    iput-object v1, p1, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p1

    :catch_0
    move-exception v0

    move-object p0, v0

    iput-object v1, p0, Lkotlin/reflect/jvm/internal/impl/protobuf/InvalidProtocolBufferException;->a:LD1;

    throw p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_3

    :cond_2
    const/4 v1, 0x0

    goto :goto_1

    :goto_2
    invoke-interface {p3}, Ljava/io/Closeable;->close()V

    if-eqz v5, :cond_3

    new-instance v1, Lzr;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    invoke-direct/range {v1 .. v6}, Lzr;-><init>(LRc0;LyR0;Ls11;Lqu1;Lvr;)V

    return-object v1

    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Kotlin built-in definition format version is not supported: expected "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, ", actual "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, ". Please update Kotlin"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0

    :goto_3
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-static {p3, p0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static h(Lkg0;II)Lcom/facebook/react/bridge/WritableMap;
    .locals 2

    const-string v0, "dataBuilder"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lkg0;->a(Lcom/facebook/react/bridge/WritableMap;)V

    const-string p0, "state"

    invoke-interface {v0, p0, p1}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    const-string p0, "oldState"

    invoke-interface {v0, p0, p2}, Lcom/facebook/react/bridge/WritableMap;->putInt(Ljava/lang/String;I)V

    return-object v0
.end method

.method public static i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lty2;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Lty2;-><init>(I)V

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1, v0, p2}, Laz0;->j(Ljava/lang/Object;LdJ;Lty2;Luh0;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p2}, Luh0;->O()Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static j(Ljava/lang/Object;LdJ;Lty2;Luh0;)V
    .locals 2

    if-eqz p0, :cond_3

    iget-object v0, p2, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0, p0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p3, p0}, Luh0;->i(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-interface {p1, p0}, LdJ;->o(Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, p1, p2, p3}, Laz0;->j(Ljava/lang/Object;LdJ;Lty2;Luh0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p3, p0}, Luh0;->g(Ljava/lang/Object;)V

    return-void

    :cond_3
    const/4 p0, 0x3

    new-array p0, p0, [Ljava/lang/Object;

    const/16 p1, 0x16

    const/4 p2, 0x0

    packed-switch p1, :pswitch_data_0

    :pswitch_0
    const-string p3, "nodes"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_1
    const-string p3, "current"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_2
    const-string p3, "node"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_3
    const-string p3, "predicate"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_4
    const-string p3, "handler"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_5
    const-string p3, "visited"

    aput-object p3, p0, p2

    goto :goto_2

    :pswitch_6
    const-string p3, "neighbors"

    aput-object p3, p0, p2

    :goto_2
    const/4 p2, 0x1

    const-string p3, "kotlin/reflect/jvm/internal/impl/utils/DFS"

    aput-object p3, p0, p2

    const/4 p2, 0x2

    packed-switch p1, :pswitch_data_1

    const-string p1, "dfs"

    aput-object p1, p0, p2

    goto :goto_3

    :pswitch_7
    const-string p1, "doDfs"

    aput-object p1, p0, p2

    goto :goto_3

    :pswitch_8
    const-string p1, "topologicalOrder"

    aput-object p1, p0, p2

    goto :goto_3

    :pswitch_9
    const-string p1, "dfsFromNode"

    aput-object p1, p0, p2

    goto :goto_3

    :pswitch_a
    const-string p1, "ifAny"

    aput-object p1, p0, p2

    :goto_3
    const-string p1, "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"

    invoke-static {p1, p0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_0
        :pswitch_6
        :pswitch_4
        :pswitch_0
        :pswitch_6
        :pswitch_3
        :pswitch_2
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_2
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_6
        :pswitch_5
        :pswitch_0
        :pswitch_6
        :pswitch_1
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x7
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
    .end packed-switch
.end method

.method public static final k(Ljb0;)Ljb0;
    .locals 1

    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p0

    invoke-interface {p0}, LJj1;->getFocusOwner()LTa0;

    move-result-object p0

    check-cast p0, LVa0;

    invoke-virtual {p0}, LVa0;->f()Ljb0;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final l(ILjava/util/ArrayList;)LEN1;
    .locals 3

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEN1;

    iget v2, v2, LEN1;->a:I

    if-ne v2, p0, :cond_0

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LEN1;

    return-object p0

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final m(Ljb0;)LiE1;
    .locals 3

    invoke-virtual {p0}, Lg11;->isAttached()Z

    move-result v0

    sget-object v1, LiE1;->e:LiE1;

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-static {v0}, Lth0;->v(LYI0;)LYI0;

    move-result-object v0

    invoke-interface {v0}, LYI0;->k()Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v0}, Ljb0;->u0(LYI0;)LiE1;

    move-result-object p0

    return-object p0

    :cond_3
    :goto_1
    return-object v1
.end method

.method public static final n(Ljb0;)Ljb0;
    .locals 8

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "visitChildren called on an unattached node"

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    new-instance v0, LX31;

    const/16 v2, 0x10

    new-array v3, v2, [Lg11;

    invoke-direct {v0, v3}, LX31;-><init>([Ljava/lang/Object;)V

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v3

    invoke-virtual {v3}, Lg11;->getChild$ui()Lg11;

    move-result-object v3

    if-nez v3, :cond_2

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object p0

    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_2
    invoke-virtual {v0, v3}, LX31;->b(Ljava/lang/Object;)V

    :cond_3
    :goto_0
    iget p0, v0, LX31;->c:I

    if-eqz p0, :cond_f

    add-int/lit8 p0, p0, -0x1

    invoke-virtual {v0, p0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lg11;

    invoke-virtual {p0}, Lg11;->getAggregateChildKindSet$ui()I

    move-result v3

    and-int/lit16 v3, v3, 0x400

    if-nez v3, :cond_4

    invoke-static {v0, p0}, LIK1;->K(LX31;Lg11;)V

    goto :goto_0

    :cond_4
    :goto_1
    if-eqz p0, :cond_3

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v3

    and-int/lit16 v3, v3, 0x400

    if-eqz v3, :cond_e

    move-object v3, v1

    :goto_2
    if-eqz p0, :cond_3

    instance-of v4, p0, Ljb0;

    const/4 v5, 0x1

    if-eqz v4, :cond_7

    check-cast p0, Ljb0;

    invoke-virtual {p0}, Lg11;->getNode()Lg11;

    move-result-object v4

    invoke-virtual {v4}, Lg11;->isAttached()Z

    move-result v4

    if-eqz v4, :cond_d

    invoke-virtual {p0}, Ljb0;->w0()Leb0;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_6

    if-eq v4, v5, :cond_6

    const/4 v5, 0x2

    if-eq v4, v5, :cond_6

    const/4 p0, 0x3

    if-ne v4, p0, :cond_5

    goto :goto_5

    :cond_5
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_6
    return-object p0

    :cond_7
    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v4

    and-int/lit16 v4, v4, 0x400

    if-eqz v4, :cond_d

    instance-of v4, p0, LLQ;

    if-eqz v4, :cond_d

    move-object v4, p0

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    const/4 v6, 0x0

    :goto_3
    if-eqz v4, :cond_c

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/lit16 v7, v7, 0x400

    if-eqz v7, :cond_b

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v5, :cond_8

    move-object p0, v4

    goto :goto_4

    :cond_8
    if-nez v3, :cond_9

    new-instance v3, LX31;

    new-array v7, v2, [Lg11;

    invoke-direct {v3, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_9
    if-eqz p0, :cond_a

    invoke-virtual {v3, p0}, LX31;->b(Ljava/lang/Object;)V

    move-object p0, v1

    :cond_a
    invoke-virtual {v3, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_b
    :goto_4
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_3

    :cond_c
    if-ne v6, v5, :cond_d

    goto :goto_2

    :cond_d
    :goto_5
    invoke-static {v3}, LIK1;->M(LX31;)Lg11;

    move-result-object p0

    goto :goto_2

    :cond_e
    invoke-virtual {p0}, Lg11;->getChild$ui()Lg11;

    move-result-object p0

    goto :goto_1

    :cond_f
    :goto_6
    return-object v1
.end method

.method public static o(Lcom/facebook/react/bridge/ReactContext;)LOj0;
    .locals 2

    sget-object v0, LOj0;->g:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p0}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_0

    new-instance v1, LOj0;

    invoke-direct {v1, p0}, LOj0;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    invoke-virtual {v0, p0, v1}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    check-cast v1, LOj0;

    return-object v1
.end method

.method public static p()Z
    .locals 5

    :try_start_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    if-nez v0, :cond_0

    const-string v0, "android.os.SystemProperties"

    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    sput-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    :cond_0
    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->L0:Ljava/lang/reflect/Method;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->K0:Ljava/lang/Class;

    if-eqz v0, :cond_1

    const-string v2, "getBoolean"

    const-class v3, Ljava/lang/String;

    sget-object v4, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    filled-new-array {v3, v4}, [Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    :goto_0
    sput-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->L0:Ljava/lang/reflect/Method;

    :cond_2
    sget-object v0, Landroidx/compose/ui/platform/AndroidComposeView;->L0:Ljava/lang/reflect/Method;

    if-eqz v0, :cond_3

    const-string v2, "debug.layout"

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    filled-new-array {v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    goto :goto_1

    :cond_3
    move-object v0, v1

    :goto_1
    instance-of v2, v0, Ljava/lang/Boolean;

    if-eqz v2, :cond_4

    move-object v1, v0

    check-cast v1, Ljava/lang/Boolean;

    :cond_4
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final q(LKP1;)Le92;
    .locals 2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sget-object v1, LJP1;->a:LXP1;

    iget-object p0, p0, LKP1;->a:LO31;

    invoke-virtual {p0, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    const/4 v1, 0x0

    if-nez p0, :cond_0

    move-object p0, v1

    :cond_0
    check-cast p0, Lz2;

    if-eqz p0, :cond_1

    iget-object p0, p0, Lz2;->b:LGe0;

    check-cast p0, Lkotlin/jvm/functions/Function1;

    if-eqz p0, :cond_1

    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    if-eqz p0, :cond_1

    const/4 p0, 0x0

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Le92;

    return-object p0

    :cond_1
    return-object v1
.end method

.method public static r(Ljava/util/Collection;LdJ;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;
    .locals 3

    const/4 v0, 0x1

    new-array v0, v0, [Z

    new-instance v1, LcJ;

    const/4 v2, 0x0

    invoke-direct {v1, p2, v0, v2}, LcJ;-><init>(Ljava/lang/Object;Ljava/io/Serializable;I)V

    invoke-static {p0, p1, v1}, Laz0;->i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Boolean;

    return-object p0
.end method

.method public static s(II)I
    .locals 1

    const/16 v0, -0xc

    if-gt p0, v0, :cond_1

    const/16 v0, -0x41

    if-le p1, v0, :cond_0

    goto :goto_0

    :cond_0
    shl-int/lit8 p1, p1, 0x8

    xor-int/2addr p0, p1

    return p0

    :cond_1
    :goto_0
    const/4 p0, -0x1

    return p0
.end method

.method public static safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 1
    .param p0, "p0"    # Landroid/content/Context;
    .param p1, "p1"    # Landroid/content/Intent;

    const-string v0, "SafeDK-Special|SafeDK: Call> Landroid/content/Context;->startActivity(Landroid/content/Intent;)V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static t(I[BI)I
    .locals 5

    add-int/lit8 v0, p0, -0x1

    aget-byte v0, p1, v0

    sub-int/2addr p2, p0

    const/4 v1, -0x1

    const/16 v2, -0xc

    if-eqz p2, :cond_4

    const/4 v3, 0x1

    if-eq p2, v3, :cond_3

    const/4 v4, 0x2

    if-ne p2, v4, :cond_2

    aget-byte p2, p1, p0

    add-int/2addr p0, v3

    aget-byte p0, p1, p0

    if-gt v0, v2, :cond_1

    const/16 p1, -0x41

    if-gt p2, p1, :cond_1

    if-le p0, p1, :cond_0

    goto :goto_0

    :cond_0
    shl-int/lit8 p1, p2, 0x8

    xor-int/2addr p1, v0

    shl-int/lit8 p0, p0, 0x10

    xor-int/2addr p0, p1

    return p0

    :cond_1
    :goto_0
    return v1

    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    invoke-direct {p0}, Ljava/lang/AssertionError;-><init>()V

    throw p0

    :cond_3
    aget-byte p0, p1, p0

    invoke-static {v0, p0}, Laz0;->s(II)I

    move-result p0

    return p0

    :cond_4
    if-le v0, v2, :cond_5

    return v1

    :cond_5
    return v0
.end method

.method public static final u(LHW;)V
    .locals 1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-static {p0, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object p0

    invoke-virtual {p0}, Lk91;->b1()V

    :cond_0
    return-void
.end method

.method public static final v(Ljb0;)Z
    .locals 2

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/compose/ui/node/LayoutNode;->K()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object p0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->J()Z

    move-result p0

    if-ne p0, v1, :cond_0

    return v1

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static w(Landroid/net/Uri;)Z
    .locals 2

    if-eqz p0, :cond_0

    const-string v0, "content"

    invoke-virtual {p0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "media"

    invoke-virtual {p0}, Landroid/net/Uri;->getAuthority()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final x(Landroidx/compose/ui/node/LayoutNode;)Z
    .locals 1

    iget-object v0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->H:LyJ0;

    iget-boolean p0, p0, LyJ0;->b:Z

    if-eqz p0, :cond_2

    :cond_1
    const/4 p0, 0x1

    return p0

    :cond_2
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public abstract A()Landroid/graphics/Rect;
.end method

.method public abstract y(I)V
.end method

.method public abstract z(Landroid/graphics/Typeface;Z)V
.end method
