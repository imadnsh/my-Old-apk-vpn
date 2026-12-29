.class public abstract Lpe0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LA71;


# static fields
.field public static a:LX81; = null

.field public static final b:LpV;

.field public static final c:LpV;

.field public static final d:Lza;

.field public static final e:LcJ1;

.field public static final f:Lmb0;

.field public static g:I = 0x1


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LpV;

    const-string v1, "UNDEFINED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lpe0;->b:LpV;

    new-instance v0, LpV;

    const-string v1, "REUSABLE_CLAIMED"

    invoke-direct {v0, v1, v2}, LpV;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lpe0;->c:LpV;

    new-instance v0, Lza;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lza;-><init>(I)V

    sput-object v0, Lpe0;->d:Lza;

    new-instance v0, LcJ1;

    const v1, 0x3dcccccd    # 0.1f

    const v2, 0x3da3d70a    # 0.08f

    const v3, 0x3e23d70a    # 0.16f

    invoke-direct {v0, v3, v1, v2, v1}, LcJ1;-><init>(FFFF)V

    sput-object v0, Lpe0;->e:LcJ1;

    new-instance v0, Lmb0;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lmb0;-><init>(I)V

    sput-object v0, Lpe0;->f:Lmb0;

    return-void
.end method

.method public static A(Lcom/google/android/material/appbar/MaterialToolbar;Ljava/lang/CharSequence;)Ljava/util/ArrayList;
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_1

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    instance-of v3, v2, Landroid/widget/TextView;

    if-eqz v3, :cond_0

    check-cast v2, Landroid/widget/TextView;

    invoke-virtual {v2}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-static {v3, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static final B(LUt1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LUt1;->c:I

    and-int/lit8 v1, v0, 0x10

    const/16 v2, 0x10

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LUt1;->x:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LUt1;->y:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final C(LtI0;)Z
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LtI0;->v0()Llk2;

    move-result-object p0

    instance-of v0, p0, LT10;

    if-nez v0, :cond_1

    instance-of v0, p0, LW80;

    if-eqz v0, :cond_0

    check-cast p0, LW80;

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object p0

    instance-of p0, p0, LT10;

    if-eqz p0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final D(LLp1;)Z
    .locals 7

    iget-object v0, p0, LLp1;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x1

    if-ge v3, v1, :cond_3

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    iget v5, v5, LUp1;->i:I

    const/4 v6, 0x2

    if-ne v5, v6, :cond_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LLp1;->a()Landroid/view/MotionEvent;

    move-result-object v0

    if-eqz v0, :cond_1

    const/16 v1, 0x2002

    invoke-virtual {v0, v1}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result v0

    if-ne v0, v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LLp1;->a()Landroid/view/MotionEvent;

    move-result-object p0

    if-eqz p0, :cond_2

    const v0, 0x100008

    invoke-virtual {p0, v0}, Landroid/view/InputEvent;->isFromSource(I)Z

    move-result p0

    if-ne p0, v4, :cond_2

    goto :goto_1

    :cond_2
    return v2

    :cond_3
    :goto_1
    return v4
.end method

.method public static E(B)Z
    .locals 1

    const/16 v0, -0x41

    if-le p0, v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final F()V
    .locals 3

    sget-object v0, Lpe0;->a:LX81;

    if-nez v0, :cond_0

    const-class v0, Lpe0;

    monitor-enter v0

    :try_start_0
    new-instance v1, LX81;

    const/16 v2, 0x12

    invoke-direct {v1, v2}, LX81;-><init>(I)V

    sput-object v1, Lpe0;->a:LX81;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1

    :cond_0
    :goto_0
    return-void
.end method

.method public static G(D)Z
    .locals 2

    invoke-static {p0, p1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0, p1}, Ljava/lang/Math;->abs(D)D

    move-result-wide p0

    const-wide v0, 0x3ee4f8b588e368f1L    # 1.0E-5

    cmpg-double p0, p0, v0

    if-gez p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final H([D[D[D)V
    .locals 62

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "out"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "a"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x0

    aget-wide v3, v1, v2

    const/4 v5, 0x1

    aget-wide v6, v1, v5

    const/4 v8, 0x2

    aget-wide v9, v1, v8

    const/4 v11, 0x3

    aget-wide v12, v1, v11

    const/4 v14, 0x4

    aget-wide v15, v1, v14

    const/16 v17, 0x5

    aget-wide v18, v1, v17

    const/16 v20, 0x6

    aget-wide v21, v1, v20

    const/16 v23, 0x7

    aget-wide v24, v1, v23

    const/16 v26, 0x8

    aget-wide v27, v1, v26

    const/16 v29, 0x9

    aget-wide v30, v1, v29

    const/16 v32, 0xa

    aget-wide v33, v1, v32

    const/16 v35, 0xb

    aget-wide v36, v1, v35

    const/16 v38, 0xc

    aget-wide v39, v1, v38

    const/16 v41, 0xd

    aget-wide v42, v1, v41

    const/16 v44, 0xe

    aget-wide v45, v1, v44

    const/16 v47, 0xf

    aget-wide v48, v1, v47

    aget-wide v50, p2, v2

    aget-wide v52, p2, v5

    aget-wide v54, p2, v8

    aget-wide v56, p2, v11

    mul-double v58, v50, v3

    mul-double v60, v52, v15

    add-double v60, v60, v58

    mul-double v58, v54, v27

    add-double v58, v58, v60

    mul-double v60, v56, v39

    add-double v60, v60, v58

    aput-wide v60, v0, v2

    mul-double v1, v50, v6

    mul-double v58, v52, v18

    add-double v58, v58, v1

    mul-double v1, v54, v30

    add-double v1, v1, v58

    mul-double v58, v56, v42

    add-double v58, v58, v1

    aput-wide v58, v0, v5

    mul-double v1, v50, v9

    mul-double v58, v52, v21

    add-double v58, v58, v1

    mul-double v1, v54, v33

    add-double v1, v1, v58

    mul-double v58, v56, v45

    add-double v58, v58, v1

    aput-wide v58, v0, v8

    mul-double v50, v50, v12

    mul-double v52, v52, v24

    add-double v52, v52, v50

    mul-double v54, v54, v36

    add-double v54, v54, v52

    mul-double v56, v56, v48

    add-double v56, v56, v54

    aput-wide v56, v0, v11

    aget-wide v1, p2, v14

    aget-wide v50, p2, v17

    aget-wide v52, p2, v20

    aget-wide v54, p2, v23

    mul-double v56, v1, v3

    mul-double v58, v50, v15

    add-double v58, v58, v56

    mul-double v56, v52, v27

    add-double v56, v56, v58

    mul-double v58, v54, v39

    add-double v58, v58, v56

    aput-wide v58, v0, v14

    mul-double v56, v1, v6

    mul-double v58, v50, v18

    add-double v58, v58, v56

    mul-double v56, v52, v30

    add-double v56, v56, v58

    mul-double v58, v54, v42

    add-double v58, v58, v56

    aput-wide v58, v0, v17

    mul-double v56, v1, v9

    mul-double v58, v50, v21

    add-double v58, v58, v56

    mul-double v56, v52, v33

    add-double v56, v56, v58

    mul-double v58, v54, v45

    add-double v58, v58, v56

    aput-wide v58, v0, v20

    mul-double/2addr v1, v12

    mul-double v50, v50, v24

    add-double v50, v50, v1

    mul-double v52, v52, v36

    add-double v52, v52, v50

    mul-double v54, v54, v48

    add-double v54, v54, v52

    aput-wide v54, v0, v23

    aget-wide v1, p2, v26

    aget-wide v50, p2, v29

    aget-wide v52, p2, v32

    aget-wide v54, p2, v35

    mul-double v56, v1, v3

    mul-double v58, v50, v15

    add-double v58, v58, v56

    mul-double v56, v52, v27

    add-double v56, v56, v58

    mul-double v58, v54, v39

    add-double v58, v58, v56

    aput-wide v58, v0, v26

    mul-double v56, v1, v6

    mul-double v58, v50, v18

    add-double v58, v58, v56

    mul-double v56, v52, v30

    add-double v56, v56, v58

    mul-double v58, v54, v42

    add-double v58, v58, v56

    aput-wide v58, v0, v29

    mul-double v56, v1, v9

    mul-double v58, v50, v21

    add-double v58, v58, v56

    mul-double v56, v52, v33

    add-double v56, v56, v58

    mul-double v58, v54, v45

    add-double v58, v58, v56

    aput-wide v58, v0, v32

    mul-double/2addr v1, v12

    mul-double v50, v50, v24

    add-double v50, v50, v1

    mul-double v52, v52, v36

    add-double v52, v52, v50

    mul-double v54, v54, v48

    add-double v54, v54, v52

    aput-wide v54, v0, v35

    aget-wide v1, p2, v38

    aget-wide v50, p2, v41

    aget-wide v52, p2, v44

    aget-wide v54, p2, v47

    mul-double/2addr v3, v1

    mul-double v15, v15, v50

    add-double/2addr v15, v3

    mul-double v27, v27, v52

    add-double v27, v27, v15

    mul-double v39, v39, v54

    add-double v39, v39, v27

    aput-wide v39, v0, v38

    mul-double/2addr v6, v1

    mul-double v18, v18, v50

    add-double v18, v18, v6

    mul-double v30, v30, v52

    add-double v30, v30, v18

    mul-double v42, v42, v54

    add-double v42, v42, v30

    aput-wide v42, v0, v41

    mul-double/2addr v9, v1

    mul-double v21, v21, v50

    add-double v21, v21, v9

    mul-double v33, v33, v52

    add-double v33, v33, v21

    mul-double v45, v45, v54

    add-double v45, v45, v33

    aput-wide v45, v0, v44

    mul-double/2addr v1, v12

    mul-double v50, v50, v24

    add-double v50, v50, v1

    mul-double v52, v52, v36

    add-double v52, v52, v50

    mul-double v54, v54, v48

    add-double v54, v54, v52

    aput-wide v54, v0, v47

    return-void
.end method

.method public static final I(Lg11;Lte0;)V
    .locals 2

    invoke-virtual {p0}, Lg11;->getOwnerScope$ui()Lod1;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Lod1;

    move-object v1, p0

    check-cast v1, Lnd1;

    invoke-direct {v0, v1}, Lod1;-><init>(Lnd1;)V

    invoke-virtual {p0, v0}, Lg11;->setOwnerScope$ui(Lod1;)V

    :cond_0
    invoke-static {p0}, LIK1;->t0(LJQ;)LJj1;

    move-result-object p0

    invoke-interface {p0}, LJj1;->getSnapshotObserver()LMj1;

    move-result-object p0

    sget-object v1, LqL;->K:LqL;

    iget-object p0, p0, LMj1;->a:LnX1;

    invoke-virtual {p0, v0, v1, p1}, LnX1;->c(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lte0;)V

    return-void
.end method

.method public static final J(LCu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LCu1;->c:I

    and-int/lit16 v1, v0, 0x100

    const/16 v2, 0x100

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LCu1;->m:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x200

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LCu1;->n:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final K(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 16

    move-object/from16 v0, p1

    sget-object v1, LGj1;->a:Ljava/lang/Object;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_3

    const-string v2, "com.app.gamebooster.action.OWNED_LOCAL_NOTIFICATION_TAP:"

    const/4 v3, 0x0

    invoke-static {v1, v2, v3}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_3

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "app_notification_installation_secret"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static/range {p0 .. p0}, LGj1;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v0, Lg62;->a:Lg62;

    goto/16 :goto_0

    :cond_0
    const-string v1, "app_notification_owner_user_id"

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "app_notification_id"

    invoke-virtual {v0, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "app_notification_source"

    invoke-virtual {v0, v4}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "app_notification_type"

    invoke-virtual {v0, v5}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "app_notification_title"

    invoke-virtual {v0, v6}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "app_notification_body"

    invoke-virtual {v0, v7}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, LGj1;->f(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "app_notification_deeplink"

    invoke-virtual {v0, v8}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "app_notification_delivered_at_ms"

    const-wide/16 v10, 0x0

    invoke-virtual {v0, v9, v10, v11}, Landroid/content/Intent;->getLongExtra(Ljava/lang/String;J)J

    move-result-wide v12

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v14

    if-eqz v1, :cond_2

    if-eqz v2, :cond_2

    sget-object v0, LGj1;->b:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v4}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LGj1;->c:Ljava/util/Set;

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, v5}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    if-eqz v6, :cond_2

    if-eqz v7, :cond_2

    if-eqz v8, :cond_2

    invoke-static {v8}, LGj1;->e(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_2

    cmp-long v0, v12, v10

    if-lez v0, :cond_2

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v9, "ownerUserId"

    invoke-virtual {v0, v9, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "notificationId"

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "source"

    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "type"

    invoke-virtual {v0, v1, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "title"

    invoke-virtual {v0, v1, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "body"

    invoke-virtual {v0, v1, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "deeplink"

    invoke-virtual {v0, v1, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "deliveredAtMs"

    invoke-virtual {v0, v1, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v0

    const-string v1, "tappedAtMs"

    invoke-virtual {v0, v1, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LGj1;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    const-string v4, "owned_local_notification_taps"

    invoke-virtual {v2, v4, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v2

    const-string v3, "pending_payload_v1"

    invoke-interface {v2, v3, v0}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    if-eqz v0, :cond_1

    new-instance v0, Lf62;

    invoke-direct {v0, v14, v15}, Lf62;-><init>(J)V

    goto :goto_0

    :cond_1
    sget-object v0, Lg62;->a:Lg62;

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v1

    throw v0

    :cond_2
    invoke-static/range {p0 .. p0}, LGj1;->b(Landroid/content/Context;)V

    sget-object v0, Lg62;->a:Lg62;

    goto :goto_0

    :cond_3
    sget-object v0, Le62;->a:Le62;

    :goto_0
    sget-object v1, Le62;->a:Le62;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_1

    :cond_4
    instance-of v1, v0, Lf62;

    if-eqz v1, :cond_6

    sget-object v1, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;->Companion:Lc61;

    check-cast v0, Lf62;

    iget-wide v2, v0, Lf62;->a:J

    long-to-double v2, v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;->access$getActiveInstance$cp()Ljava/lang/ref/WeakReference;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;

    if-nez v0, :cond_5

    goto :goto_1

    :cond_5
    :try_start_1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v4, "sequence"

    invoke-interface {v1, v4, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putDouble(Ljava/lang/String;D)V

    invoke-static {v0, v1}, Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;->access$emitOnPendingNotificationTap(Lcom/app/gamebooster/turbomodule/localnotifications/NativeLocalNotificationsModule;Lcom/facebook/react/bridge/ReadableMap;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :cond_6
    sget-object v1, Lg62;->a:Lg62;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :catch_0
    :cond_7
    :goto_1
    return-void

    :cond_8
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public static final L(Lku1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lku1;->c:I

    and-int/lit8 v1, v0, 0x20

    const/16 v2, 0x20

    if-ne v1, v2, :cond_0

    iget-object p0, p0, Lku1;->j:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x40

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, Lku1;->k:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final M(Lsu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lsu1;->c:I

    and-int/lit8 v1, v0, 0x20

    const/16 v2, 0x20

    if-ne v1, v2, :cond_0

    iget-object p0, p0, Lsu1;->j:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x40

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, Lsu1;->k:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final N(Lo41;)Ljava/lang/String;
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LaH0;->a:Ljava/util/HashSet;

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v4

    if-ge v3, v4, :cond_1

    invoke-virtual {v0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v4

    invoke-static {v4}, Ljava/lang/Character;->isLetterOrDigit(C)Z

    move-result v5

    if-nez v5, :cond_0

    const/16 v5, 0x5f

    if-eq v4, v5, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/String;->codePointAt(I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Character;->isJavaIdentifierStart(I)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, Lo41;->b()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_4
    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Lo41;->b()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "`"

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x60

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final O(Ljava/util/List;)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo41;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    if-lez v2, :cond_0

    const-string v2, "."

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-static {v1}, Lpe0;->N(Lo41;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "lowerRendered"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lowerPrefix"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperRendered"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperPrefix"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "foldedPrefix"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-static {p0, p1, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-static {p2, p3, v0}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p0, p1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    const-string p1, "substring(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    invoke-virtual {p2, p3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p4, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    return-object p1

    :cond_0
    invoke-static {p0, p2}, Lpe0;->a0(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_1

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x21

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final Q([D)V
    .locals 3

    const-string v0, "matrix"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v0, 0xe

    const-wide/16 v1, 0x0

    aput-wide v1, p0, v0

    const/16 v0, 0xd

    aput-wide v1, p0, v0

    const/16 v0, 0xc

    aput-wide v1, p0, v0

    const/16 v0, 0xb

    aput-wide v1, p0, v0

    const/16 v0, 0x9

    aput-wide v1, p0, v0

    const/16 v0, 0x8

    aput-wide v1, p0, v0

    const/4 v0, 0x7

    aput-wide v1, p0, v0

    const/4 v0, 0x6

    aput-wide v1, p0, v0

    const/4 v0, 0x4

    aput-wide v1, p0, v0

    const/4 v0, 0x3

    aput-wide v1, p0, v0

    const/4 v0, 0x2

    aput-wide v1, p0, v0

    const/4 v0, 0x1

    aput-wide v1, p0, v0

    const/16 v0, 0xf

    const-wide/high16 v1, 0x3ff0000000000000L    # 1.0

    aput-wide v1, p0, v0

    const/16 v0, 0xa

    aput-wide v1, p0, v0

    const/4 v0, 0x5

    aput-wide v1, p0, v0

    const/4 v0, 0x0

    aput-wide v1, p0, v0

    return-void
.end method

.method public static final R(LyF;Ljava/lang/Object;)V
    .locals 9

    instance-of v0, p0, LDU;

    if-eqz v0, :cond_9

    check-cast p0, LDU;

    iget-object v0, p0, LDU;->d:LKG;

    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_0

    move-object v2, p1

    goto :goto_0

    :cond_0
    new-instance v2, LUA;

    const/4 v3, 0x0

    invoke-direct {v2, v3, v1}, LUA;-><init>(ZLjava/lang/Throwable;)V

    :goto_0
    iget-object v1, p0, LDU;->e:LAF;

    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object v3

    invoke-static {v0, v3}, Lpe0;->V(LKG;LHG;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_1

    iput-object v2, p0, LDU;->f:Ljava/lang/Object;

    iput v4, p0, LFU;->c:I

    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {v0, p1, p0}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V

    return-void

    :cond_1
    invoke-static {}, LX92;->a()Lx20;

    move-result-object v0

    iget-wide v5, v0, Lx20;->b:J

    const-wide v7, 0x100000000L

    cmp-long v3, v5, v7

    if-ltz v3, :cond_2

    iput-object v2, p0, LDU;->f:Ljava/lang/Object;

    iput v4, p0, LFU;->c:I

    invoke-virtual {v0, p0}, Lx20;->l0(LFU;)V

    goto :goto_5

    :cond_2
    invoke-virtual {v0, v4}, Lx20;->n0(Z)V

    :try_start_0
    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object v2

    sget-object v3, LV81;->h:LV81;

    invoke-interface {v2, v3}, LHG;->get(LGG;)LFG;

    move-result-object v2

    check-cast v2, LZA0;

    if-eqz v2, :cond_3

    invoke-interface {v2}, LZA0;->isActive()Z

    move-result v3

    if-nez v3, :cond_3

    invoke-interface {v2}, LZA0;->g()Ljava/util/concurrent/CancellationException;

    move-result-object p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-virtual {p0, p1}, LDU;->resumeWith(Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_3
    iget-object v2, p0, LDU;->g:Ljava/lang/Object;

    invoke-interface {v1}, LyF;->getContext()LHG;

    move-result-object v3

    invoke-static {v3, v2}, LHP;->V(LHG;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    sget-object v5, LHP;->i:LpV;

    if-eq v2, v5, :cond_4

    invoke-static {v1, v3, v2}, LK8;->E0(LyF;LHG;Ljava/lang/Object;)LMi2;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_4
    const/4 v5, 0x0

    :goto_1
    :try_start_1
    invoke-interface {v1, p1}, LyF;->resumeWith(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v5, :cond_5

    :try_start_2
    invoke-virtual {v5}, LMi2;->k0()Z

    move-result p1

    if-eqz p1, :cond_6

    :cond_5
    invoke-static {v3, v2}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_6
    :goto_2
    invoke-virtual {v0}, Lx20;->p0()Z

    move-result p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez p1, :cond_6

    :goto_3
    invoke-virtual {v0, v4}, Lx20;->k0(Z)V

    goto :goto_5

    :catchall_1
    move-exception p1

    if-eqz v5, :cond_7

    :try_start_3
    invoke-virtual {v5}, LMi2;->k0()Z

    move-result v1

    if-eqz v1, :cond_8

    :cond_7
    invoke-static {v3, v2}, LHP;->O(LHG;Ljava/lang/Object;)V

    :cond_8
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_4
    :try_start_4
    invoke-virtual {p0, p1}, LFU;->h(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_3

    :goto_5
    return-void

    :catchall_2
    move-exception p0

    invoke-virtual {v0, v4}, Lx20;->k0(Z)V

    throw p0

    :cond_9
    invoke-interface {p0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public static final S(Lku1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lku1;->c:I

    and-int/lit8 v1, v0, 0x8

    const/16 v2, 0x8

    if-ne v1, v2, :cond_0

    iget-object p0, p0, Lku1;->g:LCu1;

    const-string p1, "getReturnType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, Lku1;->h:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No returnType in ProtoBuf.Function"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final T(Lsu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, Lsu1;->c:I

    and-int/lit8 v1, v0, 0x8

    const/16 v2, 0x8

    if-ne v1, v2, :cond_0

    iget-object p0, p0, Lsu1;->g:LCu1;

    const-string p1, "getReturnType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    const/16 v1, 0x10

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, Lsu1;->h:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No returnType in ProtoBuf.Property"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final U(LKG;LHG;Ljava/lang/Runnable;)V
    .locals 1

    :try_start_0
    invoke-virtual {p0, p1, p2}, LKG;->g0(LHG;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p2

    new-instance v0, Lkotlinx/coroutines/DispatchException;

    invoke-direct {v0, p2, p0, p1}, Lkotlinx/coroutines/DispatchException;-><init>(Ljava/lang/Throwable;LKG;LHG;)V

    throw v0
.end method

.method public static final V(LKG;LHG;)Z
    .locals 2

    :try_start_0
    invoke-virtual {p0, p1}, LKG;->i0(LHG;)Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p0

    :catchall_0
    move-exception v0

    new-instance v1, Lkotlinx/coroutines/DispatchException;

    invoke-direct {v1, v0, p0, p1}, Lkotlinx/coroutines/DispatchException;-><init>(Ljava/lang/Throwable;LKG;LHG;)V

    throw v1
.end method

.method public static final X(LUt1;LQU1;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUt1;->h:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object p0, p0, LUt1;->i:Ljava/util/List;

    const-string v0, "getSupertypeIdList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, LQU1;->d(I)LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public static final Y(LAu1;LQU1;)LCu1;
    .locals 3

    iget v0, p0, LAu1;->b:I

    and-int/lit8 v1, v0, 0x2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LAu1;->d:LCu1;

    return-object p0

    :cond_0
    const/4 v1, 0x4

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LAu1;->e:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final Z(LKu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeTable"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LKu1;->c:I

    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LKu1;->f:LCu1;

    const-string p1, "getType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LKu1;->g:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No type in ProtoBuf.ValueParameter"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final a(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;I)V
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move/from16 v9, p4

    sget-object v10, Li3;->w:Li3;

    move-object/from16 v11, p3

    check-cast v11, LfC;

    const v0, -0xabaf393

    invoke-virtual {v11, v0}, LfC;->a0(I)LfC;

    iget-object v12, v11, LfC;->a:LG;

    and-int/lit8 v0, v9, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v11, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v9

    goto :goto_1

    :cond_1
    move v0, v9

    :goto_1
    and-int/lit8 v2, v9, 0x30

    if-nez v2, :cond_3

    invoke-virtual {v11, v7}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v0, v2

    :cond_3
    or-int/lit16 v0, v0, 0x180

    and-int/lit16 v2, v9, 0xc00

    if-nez v2, :cond_5

    invoke-virtual {v11, v10}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x800

    goto :goto_3

    :cond_4
    const/16 v2, 0x400

    :goto_3
    or-int/2addr v0, v2

    :cond_5
    and-int/lit16 v2, v9, 0x6000

    if-nez v2, :cond_7

    invoke-virtual {v11, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    const/16 v2, 0x4000

    goto :goto_4

    :cond_6
    const/16 v2, 0x2000

    :goto_4
    or-int/2addr v0, v2

    :cond_7
    and-int/lit16 v2, v0, 0x2493

    const/16 v3, 0x2492

    if-eq v2, v3, :cond_8

    const/4 v2, 0x1

    goto :goto_5

    :cond_8
    const/4 v2, 0x0

    :goto_5
    and-int/lit8 v3, v0, 0x1

    invoke-virtual {v11, v3, v2}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_10

    iget-wide v2, v11, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v15

    sget-object v2, LJa0;->a:LJa0;

    invoke-interface {v7, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    sget-object v3, Lib0;->a:Lib0;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    sget-object v3, Lkb0;->a:Lkb0;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    sget-object v3, Lgb0;->a:Lgb0;

    invoke-interface {v2, v3}, Lh11;->then(Lh11;)Lh11;

    move-result-object v2

    invoke-static {v11, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v3, LTC;->h:LD02;

    invoke-virtual {v11, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LcR;

    sget-object v4, LTC;->n:LD02;

    invoke-virtual {v11, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LbJ0;

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v5

    sget-object v6, LAQ0;->a:Ldv1;

    invoke-virtual {v11, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LXN0;

    sget-object v13, LDQ0;->a:Ldv1;

    invoke-virtual {v11, v13}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LHL1;

    const v14, 0x4e5ddecf    # 9.3059168E8f

    invoke-virtual {v11, v14}, LfC;->Y(I)V

    and-int/lit8 v0, v0, 0xe

    move-object v14, v2

    move-object/from16 v16, v3

    iget-wide v2, v11, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    sget-object v3, LP8;->b:LD02;

    invoke-virtual {v11, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/content/Context;

    move/from16 v17, v0

    invoke-static {v11}, Lrh0;->L(LXB;)LdC;

    move-result-object v0

    move-object/from16 v18, v4

    sget-object v4, LvL1;->a:LD02;

    invoke-virtual {v11, v4}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LtL1;

    move-object/from16 v19, v5

    sget-object v5, LP8;->f:LD02;

    invoke-virtual {v11, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/view/View;

    invoke-virtual {v11, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v20

    and-int/lit8 v21, v17, 0xe

    move-object/from16 v22, v3

    xor-int/lit8 v3, v21, 0x6

    move-object/from16 v21, v6

    const/4 v6, 0x4

    if-le v3, v6, :cond_9

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_a

    :cond_9
    and-int/lit8 v3, v17, 0x6

    if-ne v3, v6, :cond_b

    :cond_a
    const/4 v3, 0x1

    goto :goto_6

    :cond_b
    const/4 v3, 0x0

    :goto_6
    or-int v3, v20, v3

    invoke-virtual {v11, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v11, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v11, v2}, LfC;->d(I)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v11, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v3, v6

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v3, :cond_c

    sget-object v3, LWB;->a:LZ81;

    if-ne v6, v3, :cond_d

    :cond_c
    move-object v3, v0

    goto :goto_7

    :cond_d
    move-object/from16 v17, v10

    move-object/from16 v7, v16

    move-object/from16 v9, v18

    move-object/from16 v10, v21

    move/from16 v16, v15

    move-object/from16 v15, v19

    goto :goto_8

    :goto_7
    new-instance v0, LCb;

    move-object v6, v5

    move-object/from16 v17, v10

    move-object/from16 v7, v16

    move-object/from16 v9, v18

    move-object/from16 v10, v21

    move v5, v2

    move/from16 v16, v15

    move-object/from16 v15, v19

    move-object v2, v1

    move-object/from16 v1, v22

    invoke-direct/range {v0 .. v6}, LCb;-><init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;LdC;LtL1;ILandroid/view/View;)V

    invoke-virtual {v11, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v0

    :goto_8
    check-cast v6, Lte0;

    instance-of v0, v12, Lwi2;

    if-eqz v0, :cond_f

    invoke-virtual {v11}, LfC;->W()V

    iget-boolean v0, v11, LfC;->S:Z

    if-eqz v0, :cond_e

    invoke-virtual {v11, v6}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_e
    invoke-virtual {v11}, LfC;->m0()V

    :goto_9
    sget-object v0, LUB;->S8:LTB;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LTB;->e:LAb;

    invoke-static {v11, v15, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->l:LAb;

    invoke-static {v11, v14, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->m:LAb;

    invoke-static {v11, v7, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->n:LAb;

    invoke-static {v11, v10, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->o:LAb;

    invoke-static {v11, v13, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->p:LAb;

    invoke-static {v11, v9, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sget-object v1, LTB;->g:LAb;

    invoke-static {v11, v0, v1}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->j:LAb;

    invoke-static {v11, v8, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v0, LAb;->k:LAb;

    move-object/from16 v1, v17

    invoke-static {v11, v1, v0}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/4 v0, 0x1

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    const/4 v0, 0x0

    invoke-virtual {v11, v0}, LfC;->p(Z)V

    goto :goto_a

    :cond_f
    invoke-static {}, Lrh0;->B()V

    const/4 v0, 0x0

    throw v0

    :cond_10
    invoke-virtual {v11}, LfC;->R()V

    :goto_a
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_11

    new-instance v0, LBb;

    const/4 v5, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v4, p4

    move-object v3, v8

    invoke-direct/range {v0 .. v5}, LBb;-><init>(Ljava/lang/Object;Lh11;LGe0;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_11
    return-void
.end method

.method public static final a0(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 3

    const-string v0, "lower"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, ""

    const-string v1, "?"

    invoke-static {p1, v1, v0}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    invoke-static {p1, v1, v0}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {p0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "("

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ")?"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_1
    return v0

    :cond_2
    :goto_0
    const/4 p0, 0x1

    return p0
.end method

.method public static final b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V
    .locals 8

    sget-object v0, Li3;->w:Li3;

    check-cast p3, LfC;

    const v1, -0x6a521d79

    invoke-virtual {p3, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, p4, 0x6

    if-nez v1, :cond_1

    invoke-virtual {p3, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, p4

    goto :goto_1

    :cond_1
    move v1, p4

    :goto_1
    and-int/lit8 v2, p4, 0x30

    if-nez v2, :cond_3

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x20

    goto :goto_2

    :cond_2
    const/16 v2, 0x10

    :goto_2
    or-int/2addr v1, v2

    :cond_3
    and-int/lit8 v2, p5, 0x4

    if-eqz v2, :cond_4

    or-int/lit16 v1, v1, 0x180

    goto :goto_4

    :cond_4
    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x100

    goto :goto_3

    :cond_5
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v1, v3

    :goto_4
    and-int/lit16 v3, v1, 0x93

    const/16 v4, 0x92

    if-eq v3, v4, :cond_6

    const/4 v3, 0x1

    goto :goto_5

    :cond_6
    const/4 v3, 0x0

    :goto_5
    and-int/lit8 v4, v1, 0x1

    invoke-virtual {p3, v4, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_8

    if-eqz v2, :cond_7

    move-object p2, v0

    :cond_7
    and-int/lit8 v0, v1, 0xe

    or-int/lit16 v0, v0, 0xc00

    and-int/lit8 v2, v1, 0x70

    or-int/2addr v0, v2

    const v2, 0xe000

    shl-int/lit8 v1, v1, 0x6

    and-int/2addr v1, v2

    or-int/2addr v0, v1

    invoke-static {p0, p1, p2, p3, v0}, Lpe0;->a(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;I)V

    :goto_6
    move-object v4, p2

    goto :goto_7

    :cond_8
    invoke-virtual {p3}, LfC;->R()V

    goto :goto_6

    :goto_7
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_9

    new-instance v1, Lf9;

    const/4 v7, 0x1

    move-object v2, p0

    move-object v3, p1

    move v5, p4

    move v6, p5

    invoke-direct/range {v1 .. v7}, Lf9;-><init>(LGe0;Ljava/lang/Object;LGe0;III)V

    iput-object v1, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final b0(LEu1;LQU1;)LCu1;
    .locals 3

    iget v0, p0, LEu1;->c:I

    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LEu1;->g:LCu1;

    const-string p1, "getUnderlyingType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LEu1;->h:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No underlyingType in ProtoBuf.TypeAlias"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final c(Lh11;Lp7;LwB;LXB;II)V
    .locals 10

    check-cast p3, LfC;

    const v0, 0x16a877ea

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    or-int/lit8 v1, p4, 0x6

    goto :goto_1

    :cond_0
    and-int/lit8 v1, p4, 0x6

    if-nez v1, :cond_2

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 v1, 0x4

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, p4

    goto :goto_1

    :cond_2
    move v1, p4

    :goto_1
    and-int/lit8 v2, p5, 0x2

    if-eqz v2, :cond_3

    or-int/lit8 v1, v1, 0x30

    goto :goto_3

    :cond_3
    and-int/lit8 v3, p4, 0x30

    if-nez v3, :cond_5

    invoke-virtual {p3, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x20

    goto :goto_2

    :cond_4
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v1, v3

    :cond_5
    :goto_3
    or-int/lit16 v1, v1, 0x180

    and-int/lit16 v3, v1, 0x493

    const/16 v4, 0x492

    const/4 v5, 0x0

    if-eq v3, v4, :cond_6

    const/4 v3, 0x1

    goto :goto_4

    :cond_6
    move v3, v5

    :goto_4
    and-int/lit8 v4, v1, 0x1

    invoke-virtual {p3, v4, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_b

    if-eqz v0, :cond_7

    sget-object p0, Le11;->a:Le11;

    :cond_7
    if-eqz v2, :cond_8

    sget-object p1, LyV0;->b:LDn;

    :cond_8
    invoke-static {v5, p1}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v0

    invoke-virtual {p3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v2, :cond_9

    sget-object v2, LWB;->a:LZ81;

    if-ne v3, v2, :cond_a

    :cond_9
    new-instance v3, Lhq;

    const/4 v2, 0x0

    invoke-direct {v3, v2, v0, p2}, Lhq;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p3, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lkotlin/jvm/functions/Function2;

    and-int/lit8 v0, v1, 0xe

    invoke-static {p0, v3, p3, v0}, Lbv2;->e(Lh11;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_5
    move-object v5, p0

    move-object v6, p1

    goto :goto_6

    :cond_b
    invoke-virtual {p3}, LfC;->R()V

    goto :goto_5

    :goto_6
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p0

    if-eqz p0, :cond_c

    new-instance v4, Liq;

    move-object v7, p2

    move v8, p4

    move v9, p5

    invoke-direct/range {v4 .. v9}, Liq;-><init>(Lh11;Lp7;LwB;II)V

    iput-object v4, p0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static final c0()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method

.method public static final d(LCu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LCu1;->c:I

    and-int/lit16 v1, v0, 0x400

    const/16 v2, 0x400

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LCu1;->o:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x800

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LCu1;->p:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final d0(IILjava/util/ArrayList;Ljava/util/List;)Ljava/util/List;
    .locals 4

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Ls00;->a:Ls00;

    return-object p0

    :cond_0
    check-cast p3, Ljava/util/Collection;

    invoke-static {p3}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p3

    invoke-interface {p2}, Ljava/util/Collection;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_2

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LIL0;

    invoke-interface {v2}, LIL0;->getIndex()I

    move-result v3

    if-gt p0, v3, :cond_1

    if-gt v3, p1, :cond_1

    invoke-virtual {p3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    sget-object p0, Lpe0;->d:Lza;

    invoke-static {p3, p0}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    return-object p3
.end method

.method public static final e(Landroidx/compose/ui/node/LayoutNode;)LEn2;
    .locals 0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->p:LEn2;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    const-string p0, "Required value was null."

    invoke-static {p0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p0

    throw p0
.end method

.method public static final e0(LHu1;LQU1;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHu1;->h:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object p0, p0, LHu1;->i:Ljava/util/List;

    const-string v0, "getUpperBoundIdList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, LQU1;->d(I)LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public static final f([DDDD)V
    .locals 1

    const/16 v0, 0xc

    aput-wide p1, p0, v0

    const/16 p1, 0xd

    aput-wide p3, p0, p1

    const/16 p1, 0xe

    aput-wide p5, p0, p1

    return-void
.end method

.method public static final f0([D[DD)[D
    .locals 11

    const-string v0, "a"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-wide v1, p0, v0

    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v1, v3

    aget-wide v5, p1, v0

    mul-double/2addr v5, p2

    add-double/2addr v5, v1

    const/4 v1, 0x1

    aget-wide v7, p0, v1

    mul-double/2addr v7, v3

    aget-wide v9, p1, v1

    mul-double/2addr v9, p2

    add-double/2addr v9, v7

    const/4 v2, 0x2

    aget-wide v7, p0, v2

    mul-double/2addr v3, v7

    aget-wide p0, p1, v2

    mul-double/2addr p2, p0

    add-double/2addr p2, v3

    const/4 p0, 0x3

    new-array p0, p0, [D

    aput-wide v5, p0, v0

    aput-wide v9, p0, v1

    aput-wide p2, p0, v2

    return-object p0
.end method

.method public static g([B)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    array-length v1, p0

    mul-int/lit8 v1, v1, 0x2

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    array-length v2, p0

    if-ge v1, v2, :cond_0

    aget-byte v2, p0, v1

    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "%02x"

    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final g0([D[D)D
    .locals 7

    const-string v0, "a"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-wide v1, p0, v0

    aget-wide v3, p1, v0

    mul-double/2addr v1, v3

    const/4 v0, 0x1

    aget-wide v3, p0, v0

    aget-wide v5, p1, v0

    mul-double/2addr v3, v5

    add-double/2addr v3, v1

    const/4 v0, 0x2

    aget-wide v1, p0, v0

    aget-wide p0, p1, v0

    mul-double/2addr v1, p0

    add-double/2addr v1, v3

    return-wide v1
.end method

.method public static h(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V
    .locals 10

    :goto_0
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    const/4 v1, 0x1

    if-le v0, v1, :cond_d

    const/4 v0, 0x0

    move v2, v0

    :cond_0
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    const/16 v4, 0xff

    const/4 v5, -0x1

    if-nez v3, :cond_1

    move v3, v5

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    add-int/2addr v2, v3

    if-eq v3, v4, :cond_0

    move v3, v2

    :goto_1
    move v2, v0

    :cond_2
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    if-nez v6, :cond_3

    move v2, v5

    goto :goto_2

    :cond_3
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    add-int/2addr v2, v6

    if-eq v6, v4, :cond_2

    :goto_2
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    add-int/2addr v4, v2

    if-eq v2, v5, :cond_b

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    if-le v2, v5, :cond_4

    goto :goto_6

    :cond_4
    const/4 v5, 0x4

    if-ne v3, v5, :cond_c

    const/16 v3, 0x8

    if-lt v2, v3, :cond_c

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v3

    const/16 v5, 0x31

    if-ne v3, v5, :cond_5

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    goto :goto_3

    :cond_5
    move v6, v0

    :goto_3
    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    const/16 v8, 0x2f

    if-ne v3, v8, :cond_6

    invoke-virtual {p2, v1}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_6
    const/16 v9, 0xb5

    if-ne v2, v9, :cond_8

    if-eq v3, v5, :cond_7

    if-ne v3, v8, :cond_8

    :cond_7
    const/4 v2, 0x3

    if-ne v7, v2, :cond_8

    move v2, v1

    goto :goto_4

    :cond_8
    move v2, v0

    :goto_4
    if-ne v3, v5, :cond_a

    const v3, 0x47413934

    if-ne v6, v3, :cond_9

    goto :goto_5

    :cond_9
    move v1, v0

    :goto_5
    and-int/2addr v2, v1

    :cond_a
    if-eqz v2, :cond_c

    invoke-static {p0, p1, p2, p3}, Lpe0;->i(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V

    goto :goto_7

    :cond_b
    :goto_6
    const-string v0, "CeaUtil"

    const-string v1, "Skipping remainder of malformed SEI NAL unit."

    invoke-static {v0, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    :cond_c
    :goto_7
    invoke-virtual {p2, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_0

    :cond_d
    return-void
.end method

.method public static final h0([D)D
    .locals 4

    const-string v0, "a"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    aget-wide v0, p0, v0

    mul-double/2addr v0, v0

    const/4 v2, 0x1

    aget-wide v2, p0, v2

    mul-double/2addr v2, v2

    add-double/2addr v2, v0

    const/4 v0, 0x2

    aget-wide v0, p0, v0

    mul-double/2addr v0, v0

    add-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    return-wide v0
.end method

.method public static i(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V
    .locals 12

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_1

    and-int/lit8 v0, v0, 0x1f

    const/4 v1, 0x1

    invoke-virtual {p2, v1}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    mul-int/lit8 v6, v0, 0x3

    invoke-virtual {p2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v0

    array-length v9, p3

    const/4 v10, 0x0

    move v11, v10

    :goto_0
    if-ge v11, v9, :cond_1

    aget-object v2, p3, v11

    invoke-virtual {p2, v0}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v2, p2, v6, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v3, p0, v3

    if-eqz v3, :cond_0

    move v3, v1

    goto :goto_1

    :cond_0
    move v3, v10

    :goto_1
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x1

    move-wide v3, p0

    invoke-interface/range {v2 .. v8}, LYc2;->a(JIIILXc2;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final i0(D[D)[D
    .locals 9

    const-string v0, "vector"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    int-to-double v1, v0

    invoke-static {p0, p1}, Lpe0;->G(D)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-static {p2}, Lpe0;->h0([D)D

    move-result-wide p0

    :cond_0
    div-double/2addr v1, p0

    const/4 p0, 0x0

    aget-wide v3, p2, p0

    mul-double/2addr v3, v1

    aget-wide v5, p2, v0

    mul-double/2addr v5, v1

    const/4 p1, 0x2

    aget-wide v7, p2, p1

    mul-double/2addr v7, v1

    const/4 p2, 0x3

    new-array p2, p2, [D

    aput-wide v3, p2, p0

    aput-wide v5, p2, v0

    aput-wide v7, p2, p1

    return-object p2
.end method

.method public static final j(LUt1;LQU1;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUt1;->m:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object p0, p0, LUt1;->n:Ljava/util/List;

    const-string v0, "getContextReceiverTypeIdList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, LQU1;->d(I)LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public static final j0(LKu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LKu1;->c:I

    and-int/lit8 v1, v0, 0x10

    const/16 v2, 0x10

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LKu1;->h:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LKu1;->i:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final k(Lku1;LQU1;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lku1;->l:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object p0, p0, Lku1;->m:Ljava/util/List;

    const-string v0, "getContextReceiverTypeIdList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, LQU1;->d(I)LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public static k0(LTs;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;
    .locals 3

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    iget-object v1, p0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Ljavax/crypto/Cipher;

    if-eqz v1, :cond_1

    invoke-static {v1}, LOH;->b(Ljavax/crypto/Cipher;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object p0

    return-object p0

    :cond_1
    iget-object v1, p0, LTs;->b:Ljava/lang/Object;

    check-cast v1, Ljava/security/Signature;

    if-eqz v1, :cond_2

    invoke-static {v1}, LOH;->a(Ljava/security/Signature;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object p0

    return-object p0

    :cond_2
    iget-object v1, p0, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljavax/crypto/Mac;

    if-eqz v1, :cond_3

    invoke-static {v1}, LOH;->c(Ljavax/crypto/Mac;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object p0

    return-object p0

    :cond_3
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_4

    iget-object p0, p0, LTs;->e:Ljava/lang/Object;

    check-cast p0, Landroid/security/identity/IdentityCredential;

    if-eqz p0, :cond_4

    invoke-static {p0}, LPH;->a(Landroid/security/identity/IdentityCredential;)Landroid/hardware/biometrics/BiometricPrompt$CryptoObject;

    move-result-object p0

    return-object p0

    :cond_4
    return-object v0
.end method

.method public static final l(Lsu1;LQU1;)Ljava/util/List;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lsu1;->l:Ljava/util/List;

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object p0, p0, Lsu1;->m:Ljava/util/List;

    const-string v0, "getContextReceiverTypeIdList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {p1, v1}, LQU1;->d(I)LCu1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

.method public static m(Ljava/io/Serializable;)[J
    .locals 4

    instance-of v0, p0, [I

    if-eqz v0, :cond_1

    check-cast p0, [I

    array-length v0, p0

    new-array v0, v0, [J

    const/4 v1, 0x0

    :goto_0
    array-length v2, p0

    if-ge v1, v2, :cond_0

    aget v2, p0, v1

    int-to-long v2, v2

    aput-wide v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    instance-of v0, p0, [J

    if-eqz v0, :cond_2

    check-cast p0, [J

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method public static n(Landroid/os/Looper;)Landroid/os/Handler;
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LlF;->b(Landroid/os/Looper;)Landroid/os/Handler;

    move-result-object p0

    return-object p0

    :cond_0
    :try_start_0
    const-class v0, Landroid/os/Handler;

    const-class v1, Landroid/os/Looper;

    const-class v2, Landroid/os/Handler$Callback;

    sget-object v3, Ljava/lang/Boolean;->TYPE:Ljava/lang/Class;

    filled-new-array {v1, v2, v3}, [Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v2, 0x0

    filled-new-array {p0, v2, v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;
    :try_end_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_3

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    goto :goto_0

    :catch_3
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/reflect/InvocationTargetException;->getCause()Ljava/lang/Throwable;

    move-result-object p0

    instance-of v0, p0, Ljava/lang/RuntimeException;

    if-nez v0, :cond_2

    instance-of v0, p0, Ljava/lang/Error;

    if-eqz v0, :cond_1

    check-cast p0, Ljava/lang/Error;

    throw p0

    :cond_1
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :cond_2
    check-cast p0, Ljava/lang/RuntimeException;

    throw p0

    :goto_0
    const-string v1, "HandlerCompat"

    const-string v2, "Unable to invoke Handler(Looper, Callback, boolean) constructor"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0, p0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    return-object v0
.end method

.method public static o()LTs;
    .locals 6

    const-string v0, "androidxBiometric"

    const-string v1, "AndroidKeyStore"

    const/4 v2, 0x0

    :try_start_0
    invoke-static {v1}, Ljava/security/KeyStore;->getInstance(Ljava/lang/String;)Ljava/security/KeyStore;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/security/KeyStore;->load(Ljava/security/KeyStore$LoadStoreParameter;)V

    const/4 v4, 0x3

    invoke-static {v0, v4}, LNH;->b(Ljava/lang/String;I)Landroid/security/keystore/KeyGenParameterSpec$Builder;

    move-result-object v4

    invoke-static {v4}, LNH;->d(Landroid/security/keystore/KeyGenParameterSpec$Builder;)V

    invoke-static {v4}, LNH;->e(Landroid/security/keystore/KeyGenParameterSpec$Builder;)V

    const-string v5, "AES"

    invoke-static {v5, v1}, Ljavax/crypto/KeyGenerator;->getInstance(Ljava/lang/String;Ljava/lang/String;)Ljavax/crypto/KeyGenerator;

    move-result-object v1

    invoke-static {v4}, LNH;->a(Landroid/security/keystore/KeyGenParameterSpec$Builder;)Landroid/security/keystore/KeyGenParameterSpec;

    move-result-object v4

    invoke-static {v1, v4}, LNH;->c(Ljavax/crypto/KeyGenerator;Landroid/security/keystore/KeyGenParameterSpec;)V

    invoke-virtual {v1}, Ljavax/crypto/KeyGenerator;->generateKey()Ljavax/crypto/SecretKey;

    invoke-virtual {v3, v0, v2}, Ljava/security/KeyStore;->getKey(Ljava/lang/String;[C)Ljava/security/Key;

    move-result-object v0

    check-cast v0, Ljavax/crypto/SecretKey;

    const-string v1, "AES/CBC/PKCS7Padding"

    invoke-static {v1}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v1

    const/4 v3, 0x1

    invoke-virtual {v1, v3, v0}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;)V

    new-instance v0, LTs;

    invoke-direct {v0, v1}, LTs;-><init>(Ljavax/crypto/Cipher;)V
    :try_end_0
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_8
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_7
    .catch Ljava/security/cert/CertificateException; {:try_start_0 .. :try_end_0} :catch_6
    .catch Ljava/security/KeyStoreException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/UnrecoverableKeyException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/security/NoSuchProviderException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_0

    :catch_2
    move-exception v0

    goto :goto_0

    :catch_3
    move-exception v0

    goto :goto_0

    :catch_4
    move-exception v0

    goto :goto_0

    :catch_5
    move-exception v0

    goto :goto_0

    :catch_6
    move-exception v0

    goto :goto_0

    :catch_7
    move-exception v0

    goto :goto_0

    :catch_8
    move-exception v0

    :goto_0
    const-string v1, "CryptoObjectUtils"

    const-string v3, "Failed to create fake crypto object."

    invoke-static {v1, v3, v0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object v2
.end method

.method public static p(LSl2;)LIl;
    .locals 11

    const-wide/16 v0, 0x0

    const-string v2, ""

    move-wide v4, v0

    move-wide v8, v4

    move-object v6, v2

    move-object v7, v6

    move-object v10, v7

    :goto_0
    invoke-virtual {p0}, LSl2;->g()I

    move-result v0

    if-eqz v0, :cond_0

    ushr-int/lit8 v1, v0, 0x3

    and-int/lit8 v0, v0, 0x7

    const/4 v2, 0x2

    const/4 v3, 0x0

    packed-switch v1, :pswitch_data_0

    invoke-virtual {p0, v0}, LSl2;->j(I)V

    goto :goto_0

    :pswitch_0
    invoke-static {v1, v2, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->f()Ljava/lang/String;

    move-result-object v0

    move-object v10, v0

    goto :goto_0

    :pswitch_1
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    goto :goto_0

    :pswitch_2
    invoke-static {v1, v2, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->f()Ljava/lang/String;

    move-result-object v0

    move-object v7, v0

    goto :goto_0

    :pswitch_3
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    goto :goto_0

    :pswitch_4
    invoke-static {v1, v2, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->f()Ljava/lang/String;

    move-result-object v0

    move-object v6, v0

    goto :goto_0

    :pswitch_5
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    goto :goto_0

    :pswitch_6
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    move-result-wide v0

    move-wide v8, v0

    goto :goto_0

    :pswitch_7
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    move-result-wide v0

    move-wide v4, v0

    goto :goto_0

    :cond_0
    new-instance v3, LIl;

    invoke-direct/range {v3 .. v10}, LIl;-><init>(JLjava/lang/String;Ljava/lang/String;JLjava/lang/String;)V

    return-object v3

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static q(LSl2;)LY81;
    .locals 5

    :cond_0
    :goto_0
    invoke-virtual {p0}, LSl2;->g()I

    move-result v0

    if-eqz v0, :cond_7

    ushr-int/lit8 v1, v0, 0x3

    and-int/lit8 v0, v0, 0x7

    const/4 v2, 0x1

    const/4 v3, 0x2

    if-eq v1, v2, :cond_6

    if-eq v1, v3, :cond_5

    const/4 v4, 0x3

    if-eq v1, v4, :cond_4

    const/4 v4, 0x4

    if-eq v1, v4, :cond_3

    const/4 v4, 0x6

    if-eq v1, v4, :cond_1

    invoke-virtual {p0, v0}, LSl2;->j(I)V

    goto :goto_0

    :cond_1
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->e()LSl2;

    move-result-object v0

    :goto_1
    invoke-virtual {v0}, LSl2;->g()I

    move-result v1

    if-eqz v1, :cond_0

    ushr-int/lit8 v4, v1, 0x3

    and-int/lit8 v1, v1, 0x7

    if-eq v4, v2, :cond_2

    invoke-virtual {v0, v1}, LSl2;->j(I)V

    goto :goto_1

    :cond_2
    invoke-static {v4, v3, v1}, LSl2;->b(III)V

    invoke-virtual {v0}, LSl2;->d()[B

    goto :goto_1

    :cond_3
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->d()[B

    goto :goto_0

    :cond_4
    const/4 v2, 0x0

    invoke-static {v1, v2, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->i()J

    goto :goto_0

    :cond_5
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->f()Ljava/lang/String;

    goto :goto_0

    :cond_6
    invoke-static {v1, v3, v0}, LSl2;->b(III)V

    invoke-virtual {p0}, LSl2;->f()Ljava/lang/String;

    goto :goto_0

    :cond_7
    new-instance p0, LY81;

    const/16 v0, 0x1c

    invoke-direct {p0, v0}, LY81;-><init>(I)V

    return-object p0
.end method

.method public static r(LSl2;Ljava/util/HashMap;)V
    .locals 21

    const/4 v0, 0x0

    const/4 v1, 0x0

    move v2, v0

    :goto_0
    invoke-virtual/range {p0 .. p0}, LSl2;->g()I

    move-result v3

    if-eqz v3, :cond_6

    ushr-int/lit8 v4, v3, 0x3

    and-int/lit8 v3, v3, 0x7

    const/4 v5, 0x1

    if-eq v4, v5, :cond_5

    const/4 v6, 0x2

    if-eq v4, v6, :cond_0

    move-object/from16 v7, p0

    invoke-virtual {v7, v3}, LSl2;->j(I)V

    move v5, v0

    goto/16 :goto_8

    :cond_0
    move-object/from16 v7, p0

    invoke-static {v4, v6, v3}, LSl2;->b(III)V

    invoke-virtual {v7}, LSl2;->e()LSl2;

    move-result-object v1

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    new-instance v15, Ljava/util/ArrayList;

    invoke-direct {v15}, Ljava/util/ArrayList;-><init>()V

    const-string v3, ""

    move v9, v0

    move-object v10, v3

    :goto_1
    invoke-virtual {v1}, LSl2;->g()I

    move-result v4

    if-eqz v4, :cond_4

    ushr-int/lit8 v8, v4, 0x3

    and-int/lit8 v4, v4, 0x7

    packed-switch v8, :pswitch_data_0

    invoke-virtual {v1, v4}, LSl2;->j(I)V

    :goto_2
    move-object/from16 v20, v1

    goto/16 :goto_6

    :pswitch_0
    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :pswitch_1
    invoke-static {v8, v0, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->i()J

    :goto_3
    move v5, v0

    move-object/from16 v20, v1

    goto/16 :goto_7

    :pswitch_2
    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->f()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :pswitch_3
    invoke-static {v8, v0, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->i()J

    goto :goto_3

    :pswitch_4
    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v4

    invoke-static {v4}, Lpe0;->q(LSl2;)LY81;

    move-result-object v4

    invoke-virtual {v15, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :pswitch_5
    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v4

    invoke-static {v4}, Lpe0;->p(LSl2;)LIl;

    move-result-object v4

    invoke-virtual {v14, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :pswitch_6
    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual {v1}, LSl2;->e()LSl2;

    move-result-object v4

    const-wide/16 v16, 0x0

    move-object v8, v3

    move-wide/from16 v18, v16

    :goto_4
    invoke-virtual {v4}, LSl2;->g()I

    move-result v16

    if-eqz v16, :cond_3

    ushr-int/lit8 v0, v16, 0x3

    move-object/from16 v20, v1

    and-int/lit8 v1, v16, 0x7

    if-eq v0, v5, :cond_2

    if-eq v0, v6, :cond_1

    invoke-virtual {v4, v1}, LSl2;->j(I)V

    goto :goto_5

    :cond_1
    const/4 v5, 0x0

    invoke-static {v0, v5, v1}, LSl2;->b(III)V

    invoke-virtual {v4}, LSl2;->i()J

    move-result-wide v0

    move-wide/from16 v18, v0

    goto :goto_5

    :cond_2
    invoke-static {v0, v6, v1}, LSl2;->b(III)V

    invoke-virtual {v4}, LSl2;->f()Ljava/lang/String;

    move-result-object v8

    :goto_5
    move-object/from16 v1, v20

    const/4 v0, 0x0

    const/4 v5, 0x1

    goto :goto_4

    :cond_3
    move-object/from16 v20, v1

    new-instance v0, LeG1;

    move-wide/from16 v4, v18

    invoke-direct {v0, v8, v4, v5}, LeG1;-><init>(Ljava/lang/String;J)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_6
    const/4 v5, 0x0

    goto :goto_7

    :pswitch_7
    move-object/from16 v20, v1

    invoke-static {v8, v6, v4}, LSl2;->b(III)V

    invoke-virtual/range {v20 .. v20}, LSl2;->f()Ljava/lang/String;

    move-result-object v10

    goto :goto_6

    :pswitch_8
    move v5, v0

    move-object/from16 v20, v1

    invoke-static {v8, v5, v4}, LSl2;->b(III)V

    invoke-virtual/range {v20 .. v20}, LSl2;->i()J

    move-result-wide v0

    long-to-int v9, v0

    :goto_7
    move v0, v5

    move-object/from16 v1, v20

    const/4 v5, 0x1

    goto/16 :goto_1

    :cond_4
    move v5, v0

    new-instance v8, Llc2;

    invoke-direct/range {v8 .. v15}, Llc2;-><init>(ILjava/lang/String;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    move-object v1, v8

    goto :goto_8

    :cond_5
    move-object/from16 v7, p0

    move v5, v0

    invoke-static {v4, v5, v3}, LSl2;->b(III)V

    invoke-virtual {v7}, LSl2;->i()J

    move-result-wide v2

    long-to-int v2, v2

    :goto_8
    move v0, v5

    goto/16 :goto_0

    :cond_6
    if-eqz v1, :cond_7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object/from16 v2, p1

    invoke-virtual {v2, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final s([DLWW0;)V
    .locals 120

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "transformMatrix"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "ctx"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v2, v0

    const/16 v5, 0x10

    if-ne v2, v5, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    invoke-static {v2}, LR81;->k(Z)V

    iget-object v2, v1, LWW0;->a:[D

    iget-object v6, v1, LWW0;->b:[D

    iget-object v7, v1, LWW0;->c:[D

    iget-object v8, v1, LWW0;->d:[D

    iget-object v1, v1, LWW0;->e:[D

    const/16 v9, 0xf

    aget-wide v10, v0, v9

    invoke-static {v10, v11}, Lpe0;->G(D)Z

    move-result v10

    if-eqz v10, :cond_1

    goto :goto_4

    :cond_1
    const/4 v10, 0x4

    new-array v11, v10, [[D

    const/4 v12, 0x0

    :goto_1
    if-ge v12, v10, :cond_2

    new-array v13, v10, [D

    aput-object v13, v11, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_2
    new-array v12, v5, [D

    const/4 v13, 0x0

    :goto_2
    const-wide/16 v14, 0x0

    const/16 v16, 0x0

    const/4 v3, 0x3

    if-ge v13, v10, :cond_5

    move/from16 v4, v16

    const/16 v17, 0x1

    :goto_3
    if-ge v4, v10, :cond_4

    mul-int/lit8 v18, v13, 0x4

    add-int v18, v18, v4

    aget-wide v19, v0, v18

    aget-wide v21, v0, v9

    div-double v19, v19, v21

    aget-object v21, v11, v13

    aput-wide v19, v21, v4

    if-ne v4, v3, :cond_3

    move-wide/from16 v19, v14

    :cond_3
    aput-wide v19, v12, v18

    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_4
    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_5
    const/16 v17, 0x1

    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    aput-wide v18, v12, v9

    invoke-static {v12}, Lpe0;->u([D)D

    move-result-wide v20

    invoke-static/range {v20 .. v21}, Lpe0;->G(D)Z

    move-result v0

    if-eqz v0, :cond_6

    :goto_4
    return-void

    :cond_6
    aget-object v0, v11, v16

    aget-wide v20, v0, v3

    invoke-static/range {v20 .. v21}, Lpe0;->G(D)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_8

    aget-object v0, v11, v17

    aget-wide v20, v0, v3

    invoke-static/range {v20 .. v21}, Lpe0;->G(D)Z

    move-result v0

    if-eqz v0, :cond_8

    aget-object v0, v11, v4

    aget-wide v20, v0, v3

    invoke-static/range {v20 .. v21}, Lpe0;->G(D)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_5

    :cond_7
    aput-wide v14, v2, v4

    aput-wide v14, v2, v17

    aput-wide v14, v2, v16

    aput-wide v18, v2, v3

    move/from16 p0, v4

    goto/16 :goto_7

    :cond_8
    :goto_5
    aget-object v0, v11, v16

    aget-wide v18, v0, v3

    aget-object v0, v11, v17

    aget-wide v20, v0, v3

    aget-object v0, v11, v4

    aget-wide v22, v0, v3

    aget-object v0, v11, v3

    aget-wide v24, v0, v3

    new-array v0, v10, [D

    aput-wide v18, v0, v16

    aput-wide v20, v0, v17

    aput-wide v22, v0, v4

    aput-wide v24, v0, v3

    invoke-static {v12}, Lpe0;->u([D)D

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Lpe0;->G(D)Z

    move-result v13

    const/16 v20, 0xe

    const/16 v21, 0xd

    const/16 v22, 0xc

    const/16 v23, 0xb

    const/16 v24, 0xa

    const/16 v25, 0x9

    const/16 v26, 0x8

    const/16 v27, 0x7

    const/16 v28, 0x6

    const/16 v29, 0x5

    if-eqz v13, :cond_9

    move/from16 p0, v4

    goto/16 :goto_6

    :cond_9
    aget-wide v30, v12, v16

    aget-wide v32, v12, v17

    aget-wide v34, v12, v4

    aget-wide v36, v12, v3

    aget-wide v38, v12, v10

    aget-wide v40, v12, v29

    aget-wide v42, v12, v28

    aget-wide v44, v12, v27

    aget-wide v46, v12, v26

    aget-wide v48, v12, v25

    aget-wide v50, v12, v24

    aget-wide v52, v12, v23

    aget-wide v54, v12, v22

    aget-wide v56, v12, v21

    aget-wide v58, v12, v20

    aget-wide v60, v12, v9

    mul-double v12, v42, v52

    mul-double v62, v12, v56

    mul-double v64, v44, v50

    mul-double v66, v64, v56

    sub-double v62, v62, v66

    mul-double v66, v44, v48

    mul-double v68, v66, v58

    add-double v68, v68, v62

    mul-double v62, v40, v52

    mul-double v70, v62, v58

    sub-double v68, v68, v70

    mul-double v70, v42, v48

    mul-double v72, v70, v60

    sub-double v68, v68, v72

    mul-double v72, v40, v50

    mul-double v74, v72, v60

    add-double v74, v74, v68

    div-double v74, v74, v18

    mul-double v68, v36, v50

    mul-double v76, v68, v56

    mul-double v78, v34, v52

    mul-double v80, v78, v56

    sub-double v76, v76, v80

    mul-double v80, v36, v48

    mul-double v82, v80, v58

    sub-double v76, v76, v82

    mul-double v82, v32, v52

    mul-double v84, v82, v58

    add-double v84, v84, v76

    mul-double v76, v34, v48

    mul-double v86, v76, v60

    add-double v86, v86, v84

    mul-double v84, v32, v50

    mul-double v88, v84, v60

    sub-double v86, v86, v88

    div-double v86, v86, v18

    mul-double v88, v34, v44

    mul-double v90, v88, v56

    mul-double v92, v36, v42

    mul-double v94, v92, v56

    sub-double v90, v90, v94

    mul-double v94, v36, v40

    mul-double v96, v94, v58

    add-double v96, v96, v90

    mul-double v90, v32, v44

    mul-double v98, v90, v58

    sub-double v96, v96, v98

    mul-double v98, v34, v40

    mul-double v100, v98, v60

    sub-double v96, v96, v100

    mul-double v100, v32, v42

    mul-double v102, v100, v60

    add-double v102, v102, v96

    div-double v102, v102, v18

    mul-double v96, v92, v48

    mul-double v104, v88, v48

    sub-double v96, v96, v104

    mul-double v104, v94, v50

    sub-double v96, v96, v104

    mul-double v104, v90, v50

    add-double v104, v104, v96

    mul-double v96, v98, v52

    add-double v96, v96, v104

    mul-double v104, v100, v52

    sub-double v96, v96, v104

    div-double v96, v96, v18

    mul-double v64, v64, v54

    mul-double v12, v12, v54

    sub-double v64, v64, v12

    mul-double v12, v44, v46

    mul-double v104, v12, v58

    sub-double v64, v64, v104

    mul-double v104, v38, v52

    mul-double v106, v104, v58

    add-double v106, v106, v64

    mul-double v64, v42, v46

    mul-double v108, v64, v60

    add-double v108, v108, v106

    mul-double v106, v38, v50

    mul-double v110, v106, v60

    sub-double v108, v108, v110

    div-double v108, v108, v18

    mul-double v78, v78, v54

    mul-double v68, v68, v54

    sub-double v78, v78, v68

    mul-double v68, v36, v46

    mul-double v110, v68, v58

    add-double v110, v110, v78

    mul-double v78, v30, v52

    mul-double v112, v78, v58

    sub-double v110, v110, v112

    mul-double v112, v34, v46

    mul-double v114, v112, v60

    sub-double v110, v110, v114

    mul-double v114, v30, v50

    mul-double v116, v114, v60

    add-double v116, v116, v110

    div-double v116, v116, v18

    mul-double v110, v92, v54

    mul-double v118, v88, v54

    sub-double v110, v110, v118

    mul-double v36, v36, v38

    mul-double v118, v36, v58

    sub-double v110, v110, v118

    mul-double v44, v44, v30

    mul-double v118, v44, v58

    add-double v118, v118, v110

    mul-double v34, v34, v38

    mul-double v110, v34, v60

    add-double v110, v110, v118

    mul-double v42, v42, v30

    mul-double v118, v42, v60

    sub-double v110, v110, v118

    div-double v110, v110, v18

    mul-double v88, v88, v46

    mul-double v92, v92, v46

    sub-double v88, v88, v92

    mul-double v92, v36, v50

    add-double v92, v92, v88

    mul-double v88, v44, v50

    sub-double v92, v92, v88

    mul-double v88, v34, v52

    sub-double v92, v92, v88

    mul-double v88, v42, v52

    add-double v88, v88, v92

    div-double v88, v88, v18

    mul-double v62, v62, v54

    mul-double v66, v66, v54

    sub-double v62, v62, v66

    mul-double v12, v12, v56

    add-double v12, v12, v62

    mul-double v104, v104, v56

    sub-double v12, v12, v104

    mul-double v62, v40, v46

    mul-double v66, v62, v60

    sub-double v12, v12, v66

    mul-double v66, v38, v48

    mul-double v92, v66, v60

    add-double v92, v92, v12

    div-double v92, v92, v18

    mul-double v80, v80, v54

    mul-double v82, v82, v54

    sub-double v80, v80, v82

    mul-double v68, v68, v56

    sub-double v80, v80, v68

    mul-double v78, v78, v56

    add-double v78, v78, v80

    mul-double v12, v32, v46

    mul-double v68, v12, v60

    add-double v68, v68, v78

    mul-double v78, v30, v48

    mul-double v80, v78, v60

    sub-double v68, v68, v80

    div-double v68, v68, v18

    mul-double v80, v90, v54

    mul-double v82, v94, v54

    sub-double v80, v80, v82

    mul-double v82, v36, v56

    add-double v82, v82, v80

    mul-double v80, v44, v56

    sub-double v82, v82, v80

    mul-double v32, v32, v38

    mul-double v38, v32, v60

    sub-double v82, v82, v38

    mul-double v30, v30, v40

    mul-double v60, v60, v30

    add-double v60, v60, v82

    div-double v60, v60, v18

    mul-double v94, v94, v46

    mul-double v90, v90, v46

    sub-double v94, v94, v90

    mul-double v36, v36, v48

    sub-double v94, v94, v36

    mul-double v44, v44, v48

    add-double v44, v44, v94

    mul-double v36, v32, v52

    add-double v36, v36, v44

    mul-double v52, v52, v30

    sub-double v36, v36, v52

    div-double v36, v36, v18

    mul-double v70, v70, v54

    mul-double v72, v72, v54

    sub-double v70, v70, v72

    mul-double v64, v64, v56

    sub-double v70, v70, v64

    mul-double v106, v106, v56

    add-double v106, v106, v70

    mul-double v62, v62, v58

    add-double v62, v62, v106

    mul-double v66, v66, v58

    sub-double v62, v62, v66

    div-double v62, v62, v18

    mul-double v84, v84, v54

    mul-double v76, v76, v54

    sub-double v84, v84, v76

    mul-double v112, v112, v56

    add-double v112, v112, v84

    mul-double v114, v114, v56

    sub-double v112, v112, v114

    mul-double v12, v12, v58

    sub-double v112, v112, v12

    mul-double v78, v78, v58

    add-double v78, v78, v112

    div-double v78, v78, v18

    mul-double v12, v98, v54

    mul-double v54, v54, v100

    sub-double v12, v12, v54

    mul-double v38, v34, v56

    sub-double v12, v12, v38

    mul-double v56, v56, v42

    add-double v56, v56, v12

    mul-double v12, v32, v58

    add-double v12, v12, v56

    mul-double v58, v58, v30

    sub-double v12, v12, v58

    div-double v12, v12, v18

    mul-double v100, v100, v46

    mul-double v98, v98, v46

    sub-double v100, v100, v98

    mul-double v34, v34, v48

    add-double v34, v34, v100

    mul-double v42, v42, v48

    sub-double v34, v34, v42

    mul-double v32, v32, v50

    sub-double v34, v34, v32

    mul-double v30, v30, v50

    add-double v30, v30, v34

    div-double v30, v30, v18

    move/from16 p0, v4

    new-array v4, v5, [D

    aput-wide v74, v4, v16

    aput-wide v86, v4, v17

    aput-wide v102, v4, p0

    aput-wide v96, v4, v3

    aput-wide v108, v4, v10

    aput-wide v116, v4, v29

    aput-wide v110, v4, v28

    aput-wide v88, v4, v27

    aput-wide v92, v4, v26

    aput-wide v68, v4, v25

    aput-wide v60, v4, v24

    aput-wide v36, v4, v23

    aput-wide v62, v4, v22

    aput-wide v78, v4, v21

    aput-wide v12, v4, v20

    aput-wide v30, v4, v9

    move-object v12, v4

    :goto_6
    aget-wide v18, v12, v16

    aget-wide v30, v12, v10

    aget-wide v32, v12, v26

    aget-wide v34, v12, v22

    aget-wide v36, v12, v17

    aget-wide v38, v12, v29

    aget-wide v40, v12, v25

    aget-wide v42, v12, v21

    aget-wide v44, v12, p0

    aget-wide v46, v12, v28

    aget-wide v48, v12, v24

    aget-wide v50, v12, v20

    aget-wide v52, v12, v3

    aget-wide v54, v12, v27

    aget-wide v56, v12, v23

    aget-wide v58, v12, v9

    new-array v4, v5, [D

    aput-wide v18, v4, v16

    aput-wide v30, v4, v17

    aput-wide v32, v4, p0

    aput-wide v34, v4, v3

    aput-wide v36, v4, v10

    aput-wide v38, v4, v29

    aput-wide v40, v4, v28

    aput-wide v42, v4, v27

    aput-wide v44, v4, v26

    aput-wide v46, v4, v25

    aput-wide v48, v4, v24

    aput-wide v50, v4, v23

    aput-wide v52, v4, v22

    aput-wide v54, v4, v21

    aput-wide v56, v4, v20

    aput-wide v58, v4, v9

    aget-wide v12, v0, v16

    aget-wide v18, v0, v17

    aget-wide v30, v0, p0

    aget-wide v32, v0, v3

    aget-wide v34, v4, v16

    mul-double v34, v34, v12

    aget-wide v36, v4, v10

    mul-double v36, v36, v18

    add-double v36, v36, v34

    aget-wide v34, v4, v26

    mul-double v34, v34, v30

    add-double v34, v34, v36

    aget-wide v36, v4, v22

    mul-double v36, v36, v32

    add-double v36, v36, v34

    aput-wide v36, v2, v16

    aget-wide v34, v4, v17

    mul-double v34, v34, v12

    aget-wide v36, v4, v29

    mul-double v36, v36, v18

    add-double v36, v36, v34

    aget-wide v25, v4, v25

    mul-double v25, v25, v30

    add-double v25, v25, v36

    aget-wide v21, v4, v21

    mul-double v21, v21, v32

    add-double v21, v21, v25

    aput-wide v21, v2, v17

    aget-wide v21, v4, p0

    mul-double v21, v21, v12

    aget-wide v25, v4, v28

    mul-double v25, v25, v18

    add-double v25, v25, v21

    aget-wide v21, v4, v24

    mul-double v21, v21, v30

    add-double v21, v21, v25

    aget-wide v24, v4, v20

    mul-double v24, v24, v32

    add-double v24, v24, v21

    aput-wide v24, v2, p0

    aget-wide v20, v4, v3

    mul-double v12, v12, v20

    aget-wide v20, v4, v27

    mul-double v18, v18, v20

    add-double v18, v18, v12

    aget-wide v12, v4, v23

    mul-double v30, v30, v12

    add-double v30, v30, v18

    aget-wide v9, v4, v9

    mul-double v32, v32, v9

    add-double v32, v32, v30

    aput-wide v32, v2, v3

    :goto_7
    move/from16 v0, v16

    :goto_8
    if-ge v0, v3, :cond_a

    aget-object v2, v11, v3

    aget-wide v4, v2, v0

    aput-wide v4, v8, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_8

    :cond_a
    new-array v0, v3, [[D

    move/from16 v2, v16

    :goto_9
    if-ge v2, v3, :cond_b

    new-array v4, v3, [D

    aput-object v4, v0, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_9

    :cond_b
    move/from16 v2, v16

    :goto_a
    if-ge v2, v3, :cond_c

    aget-object v4, v0, v2

    aget-object v5, v11, v2

    aget-wide v8, v5, v16

    aput-wide v8, v4, v16

    aget-wide v8, v5, v17

    aput-wide v8, v4, v17

    aget-wide v8, v5, p0

    aput-wide v8, v4, p0

    add-int/lit8 v2, v2, 0x1

    goto :goto_a

    :cond_c
    aget-object v2, v0, v16

    invoke-static {v2}, Lpe0;->h0([D)D

    move-result-wide v4

    aput-wide v4, v6, v16

    aget-object v2, v0, v16

    invoke-static {v4, v5, v2}, Lpe0;->i0(D[D)[D

    move-result-object v2

    aput-object v2, v0, v16

    aget-object v4, v0, v17

    invoke-static {v2, v4}, Lpe0;->g0([D[D)D

    move-result-wide v4

    aput-wide v4, v7, v16

    aget-object v2, v0, v17

    aget-object v8, v0, v16

    neg-double v4, v4

    invoke-static {v2, v8, v4, v5}, Lpe0;->f0([D[DD)[D

    move-result-object v2

    aput-object v2, v0, v17

    invoke-static {v2}, Lpe0;->h0([D)D

    move-result-wide v4

    aput-wide v4, v6, v17

    aget-object v2, v0, v17

    invoke-static {v4, v5, v2}, Lpe0;->i0(D[D)[D

    move-result-object v2

    aput-object v2, v0, v17

    aget-wide v4, v7, v16

    aget-wide v8, v6, v17

    div-double/2addr v4, v8

    aput-wide v4, v7, v16

    aget-object v2, v0, v16

    aget-object v4, v0, p0

    invoke-static {v2, v4}, Lpe0;->g0([D[D)D

    move-result-wide v4

    aput-wide v4, v7, v17

    aget-object v2, v0, p0

    aget-object v8, v0, v16

    neg-double v4, v4

    invoke-static {v2, v8, v4, v5}, Lpe0;->f0([D[DD)[D

    move-result-object v2

    aput-object v2, v0, p0

    aget-object v4, v0, v17

    invoke-static {v4, v2}, Lpe0;->g0([D[D)D

    move-result-wide v4

    aput-wide v4, v7, p0

    aget-object v2, v0, p0

    aget-object v8, v0, v17

    neg-double v4, v4

    invoke-static {v2, v8, v4, v5}, Lpe0;->f0([D[DD)[D

    move-result-object v2

    aput-object v2, v0, p0

    invoke-static {v2}, Lpe0;->h0([D)D

    move-result-wide v4

    aput-wide v4, v6, p0

    aget-object v2, v0, p0

    invoke-static {v4, v5, v2}, Lpe0;->i0(D[D)[D

    move-result-object v2

    aput-object v2, v0, p0

    aget-wide v4, v7, v17

    aget-wide v8, v6, p0

    div-double/2addr v4, v8

    aput-wide v4, v7, v17

    aget-wide v4, v7, p0

    div-double/2addr v4, v8

    aput-wide v4, v7, p0

    aget-object v4, v0, v17

    const-string v5, "a"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    aget-wide v7, v4, v17

    aget-wide v9, v2, p0

    mul-double v11, v7, v9

    aget-wide v18, v4, p0

    aget-wide v20, v2, v17

    mul-double v22, v18, v20

    sub-double v11, v11, v22

    aget-wide v22, v2, v16

    mul-double v18, v18, v22

    aget-wide v24, v4, v16

    mul-double v9, v9, v24

    sub-double v18, v18, v9

    mul-double v24, v24, v20

    mul-double v7, v7, v22

    sub-double v24, v24, v7

    new-array v2, v3, [D

    aput-wide v11, v2, v16

    aput-wide v18, v2, v17

    aput-wide v24, v2, p0

    aget-object v4, v0, v16

    invoke-static {v4, v2}, Lpe0;->g0([D[D)D

    move-result-wide v4

    cmpg-double v2, v4, v14

    if-gez v2, :cond_d

    move/from16 v2, v16

    :goto_b
    if-ge v2, v3, :cond_d

    aget-wide v4, v6, v2

    const-wide/high16 v7, -0x4010000000000000L    # -1.0

    mul-double/2addr v4, v7

    aput-wide v4, v6, v2

    aget-object v4, v0, v2

    aget-wide v9, v4, v16

    mul-double/2addr v9, v7

    aput-wide v9, v4, v16

    aget-wide v9, v4, v17

    mul-double/2addr v9, v7

    aput-wide v9, v4, v17

    aget-wide v9, v4, p0

    mul-double/2addr v9, v7

    aput-wide v9, v4, p0

    add-int/lit8 v2, v2, 0x1

    goto :goto_b

    :cond_d
    aget-object v2, v0, p0

    aget-wide v3, v2, v17

    aget-wide v5, v2, p0

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v2

    neg-double v2, v2

    const-wide v4, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    mul-double/2addr v2, v4

    const-wide v6, 0x408f400000000000L    # 1000.0

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-double v2, v2

    const-wide v8, 0x3f50624dd2f1a9fcL    # 0.001

    mul-double/2addr v2, v8

    aput-wide v2, v1, v16

    aget-object v2, v0, p0

    aget-wide v10, v2, v16

    neg-double v10, v10

    aget-wide v12, v2, v17

    mul-double/2addr v12, v12

    aget-wide v14, v2, p0

    mul-double/2addr v14, v14

    add-double/2addr v14, v12

    invoke-static {v14, v15}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v2

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v2

    neg-double v2, v2

    mul-double/2addr v2, v4

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-double v2, v2

    mul-double/2addr v2, v8

    aput-wide v2, v1, v17

    aget-object v2, v0, v17

    aget-wide v10, v2, v16

    aget-object v0, v0, v16

    aget-wide v2, v0, v16

    invoke-static {v10, v11, v2, v3}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v2

    neg-double v2, v2

    mul-double/2addr v2, v4

    mul-double/2addr v2, v6

    invoke-static {v2, v3}, Ljava/lang/Math;->round(D)J

    move-result-wide v2

    long-to-double v2, v2

    mul-double/2addr v2, v8

    aput-wide v2, v1, p0

    return-void
.end method

.method public static t(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 8

    const-string v0, "current"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    return v1

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    move v0, v2

    move v3, v0

    move v4, v3

    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-ge v0, v5, :cond_5

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v5

    add-int/lit8 v6, v4, 0x1

    const/16 v7, 0x28

    if-nez v4, :cond_2

    if-eq v5, v7, :cond_2

    goto :goto_2

    :cond_2
    if-ne v5, v7, :cond_3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    const/16 v7, 0x29

    if-ne v5, v7, :cond_4

    add-int/lit8 v3, v3, -0x1

    if-nez v3, :cond_4

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v5, v1

    if-eq v4, v5, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    add-int/lit8 v0, v0, 0x1

    move v4, v6

    goto :goto_0

    :cond_5
    if-nez v3, :cond_6

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    sub-int/2addr v0, v1

    invoke-virtual {p0, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p0

    const-string v0, "this as java.lang.String\u2026ing(startIndex, endIndex)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0

    :cond_6
    :goto_2
    return v2
.end method

.method public static final u([D)D
    .locals 51

    const/4 v0, 0x0

    aget-wide v0, p0, v0

    const/4 v2, 0x1

    aget-wide v2, p0, v2

    const/4 v4, 0x2

    aget-wide v4, p0, v4

    const/4 v6, 0x3

    aget-wide v6, p0, v6

    const/4 v8, 0x4

    aget-wide v8, p0, v8

    const/4 v10, 0x5

    aget-wide v10, p0, v10

    const/4 v12, 0x6

    aget-wide v12, p0, v12

    const/4 v14, 0x7

    aget-wide v14, p0, v14

    const/16 v16, 0x8

    aget-wide v19, p0, v16

    const/16 v16, 0x9

    aget-wide v25, p0, v16

    const/16 v16, 0xa

    aget-wide v29, p0, v16

    const/16 v16, 0xb

    aget-wide v16, p0, v16

    const/16 v18, 0xc

    aget-wide v31, p0, v18

    const/16 v18, 0xd

    aget-wide v21, p0, v18

    const/16 v18, 0xe

    aget-wide v39, p0, v18

    const/16 v18, 0xf

    aget-wide v41, p0, v18

    mul-double v23, v6, v12

    mul-double v27, v23, v25

    mul-double v27, v27, v31

    move-wide/from16 v35, v16

    mul-double v17, v4, v14

    mul-double v33, v17, v25

    mul-double v33, v33, v31

    sub-double v27, v27, v33

    mul-double v43, v6, v10

    mul-double v33, v43, v29

    mul-double v33, v33, v31

    sub-double v33, v27, v33

    mul-double v27, v2, v14

    invoke-static/range {v27 .. v34}, LMm1;->d(DDDD)D

    move-result-wide v37

    move-wide/from16 v45, v27

    mul-double v27, v4, v10

    move-wide/from16 v33, v35

    move-wide/from16 v35, v31

    move-wide/from16 v31, v27

    invoke-static/range {v31 .. v38}, LMm1;->d(DDDD)D

    move-result-wide v27

    move-wide/from16 v47, v31

    move-wide/from16 v31, v35

    move-wide/from16 v35, v33

    mul-double v49, v2, v12

    mul-double v33, v49, v35

    mul-double v33, v33, v31

    sub-double v27, v27, v33

    mul-double v23, v23, v19

    mul-double v23, v23, v21

    sub-double v23, v27, v23

    invoke-static/range {v17 .. v24}, LMm1;->d(DDDD)D

    move-result-wide v33

    move-wide/from16 v31, v21

    mul-double v27, v6, v8

    invoke-static/range {v27 .. v34}, LMm1;->d(DDDD)D

    move-result-wide v6

    mul-double/2addr v14, v0

    mul-double v16, v14, v29

    mul-double v16, v16, v31

    sub-double v6, v6, v16

    mul-double/2addr v4, v8

    mul-double v16, v4, v35

    mul-double v16, v16, v31

    sub-double v37, v6, v16

    mul-double/2addr v12, v0

    move-wide/from16 v33, v35

    move-wide/from16 v35, v31

    move-wide/from16 v31, v12

    invoke-static/range {v31 .. v38}, LMm1;->d(DDDD)D

    move-result-wide v23

    move-wide/from16 v21, v39

    move-wide/from16 v17, v43

    invoke-static/range {v17 .. v24}, LMm1;->d(DDDD)D

    move-result-wide v6

    move-wide/from16 v35, v21

    mul-double v16, v45, v19

    mul-double v16, v16, v35

    sub-double v6, v6, v16

    mul-double v27, v27, v25

    mul-double v27, v27, v35

    sub-double v27, v6, v27

    move-wide/from16 v21, v14

    move-wide/from16 v23, v25

    move-wide/from16 v25, v35

    invoke-static/range {v21 .. v28}, LMm1;->d(DDDD)D

    move-result-wide v37

    move-wide/from16 v6, v23

    mul-double v31, v2, v8

    invoke-static/range {v31 .. v38}, LMm1;->d(DDDD)D

    move-result-wide v2

    mul-double/2addr v0, v10

    mul-double v16, v0, v33

    mul-double v16, v16, v35

    sub-double v2, v2, v16

    mul-double v27, v47, v19

    mul-double v27, v27, v41

    sub-double v23, v2, v27

    move-wide/from16 v21, v41

    move-wide/from16 v17, v49

    invoke-static/range {v17 .. v24}, LMm1;->d(DDDD)D

    move-result-wide v27

    move-wide/from16 v23, v6

    move-wide/from16 v25, v21

    move-wide/from16 v21, v4

    invoke-static/range {v21 .. v28}, LMm1;->d(DDDD)D

    move-result-wide v2

    move-wide/from16 v21, v25

    mul-double v12, v12, v23

    mul-double v12, v12, v21

    sub-double/2addr v2, v12

    mul-double v31, v31, v29

    mul-double v31, v31, v21

    sub-double v33, v2, v31

    move-wide/from16 v27, v0

    move-wide/from16 v31, v21

    invoke-static/range {v27 .. v34}, LMm1;->d(DDDD)D

    move-result-wide v0

    return-wide v0
.end method

.method public static final v(LLJ1;LFH1;LF00;I)I
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    const-string v3, "rotationOptions"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "encodedImage"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, LF00;->C(LF00;)Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_0

    return v4

    :cond_0
    invoke-static {v2}, LF00;->C(LF00;)Z

    move-result v3

    const-string v5, "Check failed."

    if-eqz v3, :cond_14

    const/4 v3, 0x2

    if-eqz v1, :cond_a

    iget v6, v1, LFH1;->a:I

    iget v7, v1, LFH1;->b:I

    if-lez v7, :cond_a

    if-lez v6, :cond_a

    invoke-virtual {v2}, LF00;->H()V

    iget v8, v2, LF00;->e:I

    if-eqz v8, :cond_a

    invoke-virtual {v2}, LF00;->H()V

    iget v8, v2, LF00;->f:I

    if-nez v8, :cond_1

    goto/16 :goto_4

    :cond_1
    iget v0, v0, LLJ1;->a:I

    const/4 v8, -0x1

    const/16 v9, 0x10e

    const/16 v10, 0x5a

    const/4 v11, 0x0

    if-ne v0, v8, :cond_3

    invoke-virtual {v2}, LF00;->H()V

    iget v0, v2, LF00;->c:I

    if-eqz v0, :cond_4

    if-eq v0, v10, :cond_4

    const/16 v8, 0xb4

    if-eq v0, v8, :cond_4

    if-ne v0, v9, :cond_2

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    move v0, v11

    :cond_4
    :goto_0
    if-eq v0, v10, :cond_5

    if-ne v0, v9, :cond_6

    :cond_5
    move v11, v4

    :cond_6
    if-eqz v11, :cond_7

    invoke-virtual {v2}, LF00;->H()V

    iget v0, v2, LF00;->f:I

    goto :goto_1

    :cond_7
    invoke-virtual {v2}, LF00;->H()V

    iget v0, v2, LF00;->e:I

    :goto_1
    if-eqz v11, :cond_8

    invoke-virtual {v2}, LF00;->H()V

    iget v5, v2, LF00;->e:I

    goto :goto_2

    :cond_8
    invoke-virtual {v2}, LF00;->H()V

    iget v5, v2, LF00;->f:I

    :goto_2
    int-to-float v8, v6

    int-to-float v9, v0

    div-float/2addr v8, v9

    int-to-float v9, v7

    int-to-float v10, v5

    div-float/2addr v9, v10

    cmpg-float v10, v8, v9

    if-gez v10, :cond_9

    move v10, v9

    goto :goto_3

    :cond_9
    move v10, v8

    :goto_3
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v15

    invoke-static {v9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v16

    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v17

    filled-new-array/range {v11 .. v17}, [Ljava/lang/Object;

    move-result-object v0

    sget-object v5, Lv50;->a:LW81;

    invoke-virtual {v5, v3}, LW81;->m(I)Z

    move-result v5

    if-eqz v5, :cond_b

    const/4 v5, 0x0

    const-string v6, "Downsample - Specified size: %dx%d, image size: %dx%d ratio: %.1f x %.1f, ratio: %.3f"

    invoke-static {v5, v6, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v5, "DownsampleUtil"

    invoke-static {v3, v5, v0}, LW81;->n(ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_a
    :goto_4
    const/high16 v10, 0x3f800000    # 1.0f

    :cond_b
    :goto_5
    invoke-virtual {v2}, LF00;->H()V

    iget-object v0, v2, LF00;->b:Ler0;

    sget-object v5, LDO;->a:Ler0;

    const v6, 0x3eaaaaab

    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    const v9, 0x3f2aaaab

    if-ne v0, v5, :cond_e

    cmpl-float v0, v10, v9

    if-lez v0, :cond_c

    goto :goto_8

    :cond_c
    move v4, v3

    :goto_6
    mul-int/lit8 v0, v4, 0x2

    int-to-double v11, v0

    div-double v11, v7, v11

    float-to-double v13, v6

    mul-double/2addr v13, v11

    add-double/2addr v13, v11

    float-to-double v11, v10

    cmpg-double v3, v13, v11

    if-gtz v3, :cond_d

    goto :goto_8

    :cond_d
    move v4, v0

    goto :goto_6

    :cond_e
    cmpl-float v0, v10, v9

    if-lez v0, :cond_f

    goto :goto_8

    :cond_f
    :goto_7
    int-to-double v11, v3

    const-wide/high16 v13, 0x4000000000000000L    # 2.0

    invoke-static {v11, v12, v13, v14}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v13

    sub-double/2addr v13, v11

    div-double v13, v7, v13

    div-double v11, v7, v11

    move v0, v4

    float-to-double v4, v6

    mul-double/2addr v13, v4

    add-double/2addr v13, v11

    float-to-double v4, v10

    cmpg-double v4, v13, v4

    if-gtz v4, :cond_13

    add-int/lit8 v4, v3, -0x1

    :goto_8
    invoke-virtual {v2}, LF00;->H()V

    iget v0, v2, LF00;->f:I

    invoke-virtual {v2}, LF00;->H()V

    iget v3, v2, LF00;->e:I

    invoke-static {v0, v3}, Ljava/lang/Math;->max(II)I

    move-result v0

    if-eqz v1, :cond_10

    const/high16 v1, 0x45000000    # 2048.0f

    goto :goto_9

    :cond_10
    move/from16 v9, p3

    int-to-float v1, v9

    :goto_9
    div-int v3, v0, v4

    int-to-float v3, v3

    cmpl-float v3, v3, v1

    if-lez v3, :cond_12

    invoke-virtual {v2}, LF00;->H()V

    iget-object v3, v2, LF00;->b:Ler0;

    sget-object v5, LDO;->a:Ler0;

    if-ne v3, v5, :cond_11

    mul-int/lit8 v4, v4, 0x2

    goto :goto_9

    :cond_11
    add-int/lit8 v4, v4, 0x1

    goto :goto_9

    :cond_12
    return v4

    :cond_13
    move/from16 v9, p3

    add-int/lit8 v3, v3, 0x1

    move v4, v0

    goto :goto_7

    :cond_14
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final w(LEu1;LQU1;)LCu1;
    .locals 3

    iget v0, p0, LEu1;->c:I

    and-int/lit8 v1, v0, 0x10

    const/16 v2, 0x10

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LEu1;->i:LCu1;

    const-string p1, "getExpandedType(...)"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0

    :cond_0
    const/16 v1, 0x20

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LEu1;->j:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "No expandedType in ProtoBuf.TypeAlias"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final x(LCu1;LQU1;)LCu1;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LCu1;->c:I

    and-int/lit8 v1, v0, 0x4

    const/4 v2, 0x4

    if-ne v1, v2, :cond_0

    iget-object p0, p0, LCu1;->g:LCu1;

    return-object p0

    :cond_0
    const/16 v1, 0x8

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_1

    iget p0, p0, LCu1;->h:I

    invoke-virtual {p1, p0}, LQU1;->d(I)LCu1;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static y(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;
    .locals 1

    invoke-static {}, LXH1;->b()LXH1;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, LXH1;->c(ILandroid/content/Context;)Landroid/graphics/drawable/Drawable;

    move-result-object p0

    return-object p0
.end method

.method public static final z(Landroidx/appcompat/app/AppCompatActivity;)LjU;
    .locals 1

    instance-of v0, p0, LcI0;

    if-eqz v0, :cond_0

    check-cast p0, LcI0;

    invoke-interface {p0}, LcI0;->a()LjU;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object p0, LwN;->g:LjU;

    if-eqz p0, :cond_1

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "KoinApplication has not been started"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public abstract W(Z)V
.end method
