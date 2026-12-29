.class public final LWQ0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LTE1;

.field public g:I

.field public final synthetic h:LZQ0;

.field public final synthetic i:LTE1;


# direct methods
.method public constructor <init>(LZQ0;LTE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZQ0;",
            "LTE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LWQ0;->h:LZQ0;

    iput-object p2, p0, LWQ0;->i:LTE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LWQ0;

    iget-object v0, p0, LWQ0;->h:LZQ0;

    iget-object v1, p0, LWQ0;->i:LTE1;

    invoke-direct {p1, v0, v1, p2}, LWQ0;-><init>(LZQ0;LTE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LWQ0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LWQ0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LWQ0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LWQ0;->g:I

    const/4 v3, 0x4

    const/4 v4, 0x3

    iget-object v5, v0, LWQ0;->i:LTE1;

    const/4 v6, 0x2

    const/4 v7, 0x1

    if-eqz v2, :cond_4

    if-eq v2, v7, :cond_3

    if-eq v2, v6, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_a

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1
    iget-object v5, v0, LWQ0;->f:LTE1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v2, p1

    goto/16 :goto_8

    :cond_2
    iget-object v5, v0, LWQ0;->f:LTE1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v2, p1

    goto/16 :goto_6

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_4
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v2, v0, LWQ0;->h:LZQ0;

    iget-boolean v8, v2, LZQ0;->f:Z

    iget-object v9, v2, LZQ0;->d:LcR0;

    iget-object v10, v2, LZQ0;->a:LWl0;

    const/4 v11, 0x0

    if-nez v8, :cond_5

    const-string v8, "Requesting location permission, but location sharing must also be enabled by setting isShared to true"

    invoke-static {v8, v11}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    sget-object v8, Lcom/onesignal/common/AndroidUtils;->a:Lcom/onesignal/common/AndroidUtils;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v8, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v8, v7, v10}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v12

    const-string v14, "android.permission.ACCESS_COARSE_LOCATION"

    if-nez v12, :cond_6

    invoke-static {v14, v7, v10}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v15

    iget-object v3, v2, LZQ0;->b:LZm0;

    check-cast v3, LTQ0;

    iput-boolean v7, v3, LTQ0;->e:Z

    goto :goto_0

    :cond_6
    const/4 v15, 0x0

    :goto_0
    sget v3, Lcom/onesignal/common/AndroidUtils;->b:I

    const/16 v13, 0x1d

    const-string v4, "android.permission.ACCESS_BACKGROUND_LOCATION"

    if-lt v3, v13, :cond_7

    invoke-static {v4, v7, v10}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v16

    goto :goto_1

    :cond_7
    const/16 v16, 0x0

    :goto_1
    const/16 v6, 0x17

    if-ge v3, v6, :cond_a

    if-nez v12, :cond_8

    if-nez v15, :cond_8

    const-string v1, "Location permissions not added on AndroidManifest file < M"

    invoke-static {v1, v11}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v1

    :cond_8
    iput v7, v0, LWQ0;->g:I

    invoke-static {v2, v0}, LZQ0;->d(LZQ0;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_9

    goto/16 :goto_9

    :cond_9
    :goto_2
    iput-boolean v7, v5, LTE1;->a:Z

    goto/16 :goto_a

    :cond_a
    const-class v6, LcR0;

    const-string v7, "LOCATION"

    if-nez v12, :cond_13

    filled-new-array {v8, v14, v4}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v10, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v12, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v12}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v12

    iget-object v10, v10, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v10

    const/16 v11, 0x1000

    invoke-virtual {v12, v10, v11}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v10

    const-string v11, "getPackageInfo(...)"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, v10, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    const-string v11, "requestedPermissions"

    invoke-static {v10, v11}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v11, v10

    invoke-static {v10, v11}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v10

    check-cast v2, Ljava/lang/Iterable;

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, Ljava/lang/String;

    invoke-interface {v10, v13}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_b

    invoke-virtual {v11, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_b
    const/16 v13, 0x1d

    goto :goto_3

    :cond_c
    invoke-virtual {v11, v8}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    move-object v11, v8

    goto :goto_5

    :cond_d
    invoke-virtual {v11, v14}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_10

    if-nez v15, :cond_e

    move-object v11, v14

    goto :goto_5

    :cond_e
    const/16 v2, 0x1d

    if-lt v3, v2, :cond_f

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_f

    move-object v11, v4

    goto :goto_5

    :cond_f
    const/4 v3, 0x0

    goto :goto_4

    :cond_10
    const-string v2, "Location permissions not added on AndroidManifest file >= M"

    const/4 v3, 0x0

    invoke-static {v2, v3}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_4
    move-object v11, v3

    :goto_5
    if-eqz v11, :cond_12

    iput-object v5, v0, LWQ0;->f:LTE1;

    const/4 v2, 0x2

    iput v2, v0, LWQ0;->g:I

    iput-object v11, v9, LcR0;->e:Ljava/lang/String;

    iget-object v2, v9, LcR0;->a:LUo0;

    check-cast v2, LzH1;

    const/4 v3, 0x1

    iput-boolean v3, v2, LzH1;->b:Z

    iget-object v3, v2, LzH1;->a:LWl0;

    new-instance v4, LyH1;

    invoke-direct {v4, v2, v7, v11, v6}, LyH1;-><init>(LzH1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v3, v4}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    iget-object v2, v9, LcR0;->c:LUq2;

    iget-object v2, v2, LUq2;->a:Ljr;

    invoke-virtual {v2, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_11

    goto :goto_9

    :cond_11
    :goto_6
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    :cond_12
    iput-boolean v15, v5, LTE1;->a:Z

    goto :goto_a

    :cond_13
    move v8, v13

    if-lt v3, v8, :cond_16

    if-nez v16, :cond_16

    iput-object v5, v0, LWQ0;->f:LTE1;

    const/4 v2, 0x3

    iput v2, v0, LWQ0;->g:I

    const/4 v2, 0x0

    invoke-static {v4, v2, v10}, Lcom/onesignal/common/AndroidUtils;->e(Ljava/lang/String;ZLWl0;)Z

    move-result v2

    if-eqz v2, :cond_14

    iput-object v4, v9, LcR0;->e:Ljava/lang/String;

    iget-object v2, v9, LcR0;->a:LUo0;

    check-cast v2, LzH1;

    const/4 v3, 0x1

    iput-boolean v3, v2, LzH1;->b:Z

    iget-object v3, v2, LzH1;->a:LWl0;

    new-instance v8, LyH1;

    invoke-direct {v8, v2, v7, v4, v6}, LyH1;-><init>(LzH1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V

    check-cast v3, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {v3, v8}, Lcom/onesignal/core/internal/application/impl/a;->a(LTl0;)V

    iget-object v2, v9, LcR0;->c:LUq2;

    iget-object v2, v2, LUq2;->a:Ljr;

    invoke-virtual {v2, v0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object v2

    goto :goto_7

    :cond_14
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_7
    if-ne v2, v1, :cond_15

    goto :goto_9

    :cond_15
    :goto_8
    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    iput-boolean v1, v5, LTE1;->a:Z

    goto :goto_a

    :cond_16
    const/4 v3, 0x1

    iput-boolean v3, v5, LTE1;->a:Z

    const/4 v3, 0x4

    iput v3, v0, LWQ0;->g:I

    invoke-static {v2, v0}, LZQ0;->d(LZQ0;LAF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_17

    :goto_9
    return-object v1

    :cond_17
    :goto_a
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
