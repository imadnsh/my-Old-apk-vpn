.class public final Lj32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljp0;


# instance fields
.field public final a:LWl0;

.field public final b:LPn0;

.field public final c:LAn0;


# direct methods
.method public constructor <init>(LWl0;LPn0;LAn0;)V
    .locals 1

    const-string v0, "_applicationService"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_dataController"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "_notificationDisplayBuilder"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj32;->a:LWl0;

    iput-object p2, p0, Lj32;->b:LPn0;

    iput-object p3, p0, Lj32;->c:LAn0;

    return-void
.end method


# virtual methods
.method public final a(Lda1;LMx0;IILAF;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p5

    instance-of v4, v3, Lh32;

    if-eqz v4, :cond_0

    move-object v4, v3

    check-cast v4, Lh32;

    iget v5, v4, Lh32;->r:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lh32;->r:I

    goto :goto_0

    :cond_0
    new-instance v4, Lh32;

    invoke-direct {v4, v0, v3}, Lh32;-><init>(Lj32;LyF;)V

    :goto_0
    iget-object v3, v4, Lh32;->p:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Lh32;->r:I

    sget-object v7, LTi2;->a:LTi2;

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v6, :cond_2

    if-ne v6, v9, :cond_1

    iget v1, v4, Lh32;->o:I

    iget v2, v4, Lh32;->n:I

    iget v5, v4, Lh32;->m:I

    iget-object v6, v4, Lh32;->l:Ljava/lang/String;

    iget-object v10, v4, Lh32;->k:Ljava/lang/String;

    iget-object v11, v4, Lh32;->j:Ljava/security/SecureRandom;

    iget-object v12, v4, Lh32;->i:Lorg/json/JSONObject;

    iget-object v13, v4, Lh32;->h:LMx0;

    iget-object v14, v4, Lh32;->g:Lda1;

    iget-object v4, v4, Lh32;->f:Lj32;

    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    move v0, v2

    move v2, v5

    goto :goto_2

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    invoke-static {v3}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v12, v1, Lda1;->a:Lorg/json/JSONObject;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v11, Ljava/security/SecureRandom;

    invoke-direct {v11}, Ljava/security/SecureRandom;-><init>()V

    const-string v3, " new messages"

    invoke-static {v2, v3}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v6

    iput-object v0, v4, Lh32;->f:Lj32;

    iput-object v1, v4, Lh32;->g:Lda1;

    move-object/from16 v3, p2

    iput-object v3, v4, Lh32;->h:LMx0;

    iput-object v12, v4, Lh32;->i:Lorg/json/JSONObject;

    iput-object v11, v4, Lh32;->j:Ljava/security/SecureRandom;

    const-string v10, "os_group_undefined"

    iput-object v10, v4, Lh32;->k:Ljava/lang/String;

    iput-object v6, v4, Lh32;->l:Ljava/lang/String;

    iput v2, v4, Lh32;->m:I

    move/from16 v13, p4

    iput v13, v4, Lh32;->n:I

    const v14, -0x2ad2e222

    iput v14, v4, Lh32;->o:I

    iput v9, v4, Lh32;->r:I

    iget-object v15, v0, Lj32;->b:LPn0;

    check-cast v15, Lrb1;

    sget-object v16, LJU;->a:LAP;

    sget-object v9, LIO;->b:LIO;

    new-instance v0, Lvb1;

    invoke-direct {v0, v14, v10, v15, v8}, Lvb1;-><init>(ILjava/lang/String;Lrb1;LyF;)V

    invoke-static {v9, v0, v4}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_3

    goto :goto_1

    :cond_3
    move-object v0, v7

    :goto_1
    if-ne v0, v5, :cond_4

    return-object v5

    :cond_4
    move v0, v14

    move-object v14, v1

    move v1, v0

    move-object/from16 v4, p0

    move v0, v13

    move-object v13, v3

    :goto_2
    invoke-virtual {v11}, Ljava/util/Random;->nextInt()I

    move-result v3

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13, v1}, LMx0;->a(I)Landroid/content/Intent;

    move-result-object v5

    const-string v9, "onesignalData"

    invoke-virtual {v12}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v5, v9, v12}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    const-string v9, "summary"

    invoke-virtual {v5, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v5

    const-string v12, "putExtra(...)"

    invoke-static {v5, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v15, v4, Lj32;->c:LAn0;

    const/high16 v8, 0xc000000

    iget-object v13, v13, LMx0;->a:Landroid/content/Context;

    invoke-static {v13, v3, v5, v8}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v3

    invoke-virtual {v11}, Ljava/util/Random;->nextInt()I

    move-result v5

    check-cast v15, LZ91;

    const/4 v8, 0x0

    invoke-virtual {v15, v8}, LZ91;->k(I)Landroid/content/Intent;

    move-result-object v11

    invoke-virtual {v11, v9, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v9

    invoke-static {v9, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v15, v5, v9}, LZ91;->l(ILandroid/content/Intent;)Landroid/app/PendingIntent;

    move-result-object v5

    invoke-virtual {v15, v14}, LZ91;->d(Lda1;)LZ91$a;

    move-result-object v9

    iget-object v9, v9, LZ91$a;->a:LV91;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v3, v9, LV91;->g:Landroid/app/PendingIntent;

    iget-object v3, v9, LV91;->w:Landroid/app/Notification;

    iput-object v5, v3, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v4}, Lj32;->c()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    invoke-virtual {v4}, Lj32;->c()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v5

    invoke-virtual {v3, v5}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-static {v3}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    iput-object v3, v9, LV91;->e:Ljava/lang/CharSequence;

    invoke-static {v6}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v3

    iput-object v3, v9, LV91;->f:Ljava/lang/CharSequence;

    iput v2, v9, LV91;->i:I

    invoke-virtual {v15}, LZ91;->i()I

    move-result v2

    iget-object v3, v9, LV91;->w:Landroid/app/Notification;

    iput v2, v3, Landroid/app/Notification;->icon:I

    const-string v2, "ic_onesignal_large_icon_default"

    invoke-virtual {v15, v2}, LZ91;->f(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v2

    invoke-virtual {v15, v2}, LZ91;->o(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v2

    if-nez v2, :cond_5

    const/4 v3, 0x0

    const/4 v5, 0x1

    goto :goto_3

    :cond_5
    new-instance v3, Landroidx/core/graphics/drawable/IconCompat;

    const/4 v5, 0x1

    invoke-direct {v3, v5}, Landroidx/core/graphics/drawable/IconCompat;-><init>(I)V

    iput-object v2, v3, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    :goto_3
    iput-object v3, v9, LV91;->h:Landroidx/core/graphics/drawable/IconCompat;

    const/16 v2, 0x8

    invoke-virtual {v9, v2, v5}, LV91;->d(IZ)V

    const/16 v2, 0x10

    invoke-virtual {v9, v2, v8}, LV91;->d(IZ)V

    iput-object v10, v9, LV91;->m:Ljava/lang/String;

    iput-boolean v5, v9, LV91;->n:Z

    :try_start_0
    iput v0, v9, LV91;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    new-instance v0, LT91;

    invoke-direct {v0, v5}, LT91;-><init>(I)V

    invoke-static {v6}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    iput-object v2, v0, LW91;->c:Ljava/lang/Object;

    invoke-virtual {v9, v0}, LV91;->f(LW91;)V

    invoke-virtual {v9}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    const-string v2, "build(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Lj32;->c()Landroid/content/Context;

    move-result-object v2

    new-instance v3, LRa1;

    invoke-direct {v3, v2}, LRa1;-><init>(Landroid/content/Context;)V

    invoke-virtual {v3, v1, v0}, LRa1;->a(ILandroid/app/Notification;)V

    return-object v7
.end method

.method public final b(Lda1;LZ91$a;ILAF;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    instance-of v3, v2, Li32;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, Li32;

    iget v4, v3, Li32;->s:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, Li32;->s:I

    goto :goto_0

    :cond_0
    new-instance v3, Li32;

    invoke-direct {v3, v0, v2}, Li32;-><init>(Lj32;LyF;)V

    :goto_0
    iget-object v2, v3, Li32;->q:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, Li32;->s:I

    sget-object v6, LTi2;->a:LTi2;

    const-string v7, "putExtra(...)"

    const-string v8, "summary"

    const/4 v9, 0x3

    const/4 v10, 0x2

    const/4 v12, 0x1

    if-eqz v5, :cond_4

    if-eq v5, v12, :cond_3

    if-eq v5, v10, :cond_2

    if-ne v5, v9, :cond_1

    iget-boolean v1, v3, Li32;->p:Z

    iget v4, v3, Li32;->o:I

    iget-object v5, v3, Li32;->n:Ljava/lang/Integer;

    iget-object v9, v3, Li32;->m:Landroid/app/PendingIntent;

    iget-object v10, v3, Li32;->l:Ljava/security/SecureRandom;

    iget-object v14, v3, Li32;->k:Ljava/lang/String;

    iget-object v15, v3, Li32;->j:LMx0;

    iget-object v12, v3, Li32;->i:Lorg/json/JSONObject;

    iget-object v11, v3, Li32;->h:LZ91$a;

    iget-object v13, v3, Li32;->g:Lda1;

    iget-object v3, v3, Li32;->f:Lj32;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v6

    goto/16 :goto_7

    :cond_1
    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2
    iget-boolean v1, v3, Li32;->p:Z

    iget v5, v3, Li32;->o:I

    iget-object v10, v3, Li32;->n:Ljava/lang/Integer;

    iget-object v11, v3, Li32;->m:Landroid/app/PendingIntent;

    iget-object v12, v3, Li32;->l:Ljava/security/SecureRandom;

    iget-object v13, v3, Li32;->k:Ljava/lang/String;

    iget-object v14, v3, Li32;->j:LMx0;

    iget-object v15, v3, Li32;->i:Lorg/json/JSONObject;

    iget-object v9, v3, Li32;->h:LZ91$a;

    move/from16 p1, v1

    iget-object v1, v3, Li32;->g:Lda1;

    move-object/from16 p2, v1

    iget-object v1, v3, Li32;->f:Lj32;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v6

    move-object v2, v10

    move-object/from16 v10, p2

    :goto_1
    move/from16 v0, p1

    goto/16 :goto_4

    :cond_3
    iget-boolean v1, v3, Li32;->p:Z

    iget v5, v3, Li32;->o:I

    iget-object v9, v3, Li32;->m:Landroid/app/PendingIntent;

    iget-object v11, v3, Li32;->l:Ljava/security/SecureRandom;

    iget-object v12, v3, Li32;->k:Ljava/lang/String;

    iget-object v13, v3, Li32;->j:LMx0;

    iget-object v14, v3, Li32;->i:Lorg/json/JSONObject;

    iget-object v15, v3, Li32;->h:LZ91$a;

    iget-object v10, v3, Li32;->g:Lda1;

    move/from16 p1, v1

    iget-object v1, v3, Li32;->f:Lj32;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object v0, v11

    move-object v11, v9

    move-object v9, v12

    move-object v12, v0

    move-object v0, v15

    move-object v15, v13

    move-object v13, v0

    move-object v0, v14

    move v14, v5

    move-object v5, v2

    move/from16 v2, p1

    goto/16 :goto_2

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean v2, v1, Lda1;->c:Z

    iget-object v5, v1, Lda1;->a:Lorg/json/JSONObject;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, LMx0;

    invoke-virtual {v0}, Lj32;->c()Landroid/content/Context;

    move-result-object v10

    invoke-direct {v9, v10}, LMx0;-><init>(Landroid/content/Context;)V

    const-string v10, "grp"

    const/4 v11, 0x0

    invoke-virtual {v5, v10, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    new-instance v11, Ljava/security/SecureRandom;

    invoke-direct {v11}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v11}, Ljava/util/Random;->nextInt()I

    move-result v12

    iget-object v13, v0, Lj32;->c:LAn0;

    check-cast v13, LZ91;

    const/4 v14, 0x0

    invoke-virtual {v13, v14}, LZ91;->k(I)Landroid/content/Intent;

    move-result-object v15

    invoke-virtual {v15, v8, v10}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v14

    invoke-static {v14, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v13, v12, v14}, LZ91;->l(ILandroid/content/Intent;)Landroid/app/PendingIntent;

    move-result-object v12

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v0, v3, Li32;->f:Lj32;

    iput-object v1, v3, Li32;->g:Lda1;

    move-object/from16 v13, p2

    iput-object v13, v3, Li32;->h:LZ91$a;

    iput-object v5, v3, Li32;->i:Lorg/json/JSONObject;

    iput-object v9, v3, Li32;->j:LMx0;

    iput-object v10, v3, Li32;->k:Ljava/lang/String;

    iput-object v11, v3, Li32;->l:Ljava/security/SecureRandom;

    iput-object v12, v3, Li32;->m:Landroid/app/PendingIntent;

    move/from16 v14, p3

    iput v14, v3, Li32;->o:I

    iput-boolean v2, v3, Li32;->p:Z

    const/4 v15, 0x1

    iput v15, v3, Li32;->s:I

    iget-object v1, v0, Lj32;->b:LPn0;

    check-cast v1, Lrb1;

    invoke-virtual {v1, v10, v15, v3}, Lrb1;->c(Ljava/lang/String;ZLAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v4, :cond_5

    goto/16 :goto_6

    :cond_5
    move-object v15, v1

    move-object v1, v0

    move-object v0, v5

    move-object v5, v15

    move-object v15, v12

    move-object v12, v11

    move-object v11, v15

    move-object v15, v9

    move-object v9, v10

    move-object/from16 v10, p1

    :goto_2
    check-cast v5, Ljava/lang/Integer;

    if-nez v5, :cond_8

    invoke-virtual {v12}, Ljava/util/Random;->nextInt()I

    move-result v5

    move-object/from16 v18, v6

    new-instance v6, Ljava/lang/Integer;

    invoke-direct {v6, v5}, Ljava/lang/Integer;-><init>(I)V

    iget-object v5, v1, Lj32;->b:LPn0;

    move-object/from16 p1, v5

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v1, v3, Li32;->f:Lj32;

    iput-object v10, v3, Li32;->g:Lda1;

    iput-object v13, v3, Li32;->h:LZ91$a;

    iput-object v0, v3, Li32;->i:Lorg/json/JSONObject;

    iput-object v15, v3, Li32;->j:LMx0;

    iput-object v9, v3, Li32;->k:Ljava/lang/String;

    iput-object v12, v3, Li32;->l:Ljava/security/SecureRandom;

    iput-object v11, v3, Li32;->m:Landroid/app/PendingIntent;

    iput-object v6, v3, Li32;->n:Ljava/lang/Integer;

    iput v14, v3, Li32;->o:I

    iput-boolean v2, v3, Li32;->p:Z

    move-object/from16 p2, v0

    const/4 v0, 0x2

    iput v0, v3, Li32;->s:I

    move-object/from16 v0, p1

    check-cast v0, Lrb1;

    sget-object v17, LJU;->a:LAP;

    move-object/from16 v17, v1

    sget-object v1, LIO;->b:LIO;

    move/from16 p1, v2

    new-instance v2, Lvb1;

    move-object/from16 p3, v6

    const/4 v6, 0x0

    invoke-direct {v2, v5, v9, v0, v6}, Lvb1;-><init>(ILjava/lang/String;Lrb1;LyF;)V

    invoke-static {v1, v2, v3}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_6

    goto :goto_3

    :cond_6
    move-object/from16 v0, v18

    :goto_3
    if-ne v0, v4, :cond_7

    goto/16 :goto_6

    :cond_7
    move-object v0, v13

    move-object v13, v9

    move-object v9, v0

    move-object/from16 v2, p3

    move v5, v14

    move-object v14, v15

    move-object/from16 v1, v17

    move-object/from16 v15, p2

    goto/16 :goto_1

    :goto_4
    move-object/from16 v25, v1

    move v1, v0

    move-object/from16 v0, v25

    move/from16 v25, v5

    move-object v5, v2

    move-object v2, v13

    move-object v13, v10

    move-object v10, v12

    move-object v12, v15

    move-object v15, v14

    move/from16 v14, v25

    move-object/from16 v25, v11

    move-object v11, v9

    move-object/from16 v9, v25

    goto :goto_5

    :cond_8
    move-object/from16 p2, v0

    move-object/from16 v17, v1

    move/from16 p1, v2

    move-object/from16 v18, v6

    move/from16 v1, p1

    move-object v2, v9

    move-object v9, v11

    move-object v11, v13

    move-object/from16 v0, v17

    move-object v13, v10

    move-object v10, v12

    move-object/from16 v12, p2

    :goto_5
    iget-object v6, v0, Lj32;->b:LPn0;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v0, v3, Li32;->f:Lj32;

    iput-object v13, v3, Li32;->g:Lda1;

    iput-object v11, v3, Li32;->h:LZ91$a;

    iput-object v12, v3, Li32;->i:Lorg/json/JSONObject;

    iput-object v15, v3, Li32;->j:LMx0;

    iput-object v2, v3, Li32;->k:Ljava/lang/String;

    iput-object v10, v3, Li32;->l:Ljava/security/SecureRandom;

    iput-object v9, v3, Li32;->m:Landroid/app/PendingIntent;

    iput-object v5, v3, Li32;->n:Ljava/lang/Integer;

    iput v14, v3, Li32;->o:I

    iput-boolean v1, v3, Li32;->p:Z

    move-object/from16 v17, v0

    const/4 v0, 0x3

    iput v0, v3, Li32;->s:I

    check-cast v6, Lrb1;

    invoke-virtual {v6, v2, v3}, Lrb1;->f(Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_9

    :goto_6
    return-object v4

    :cond_9
    move v4, v14

    move-object/from16 v3, v17

    move-object v14, v2

    move-object v2, v0

    :goto_7
    check-cast v2, Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const/4 v6, 0x0

    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v16

    move-object/from16 p1, v2

    const-string v2, " "

    move-object/from16 p2, v5

    const-string v5, ""

    if-eqz v16, :cond_f

    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 p3, v6

    move-object/from16 v6, v16

    check-cast v6, LOn0;

    move-object/from16 v16, v10

    if-nez v1, :cond_a

    iget v10, v6, LOn0;->a:I

    move-object/from16 v17, v11

    invoke-virtual {v13}, Lda1;->a()I

    move-result v11

    if-ne v10, v11, :cond_b

    goto :goto_b

    :cond_a
    move-object/from16 v17, v11

    :cond_b
    iget-object v10, v6, LOn0;->e:Ljava/lang/String;

    if-nez v10, :cond_c

    goto :goto_9

    :cond_c
    invoke-virtual {v10, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :goto_9
    new-instance v2, Landroid/text/SpannableString;

    invoke-static {v5}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v10

    iget-object v11, v6, LOn0;->f:Ljava/lang/String;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-direct {v2, v10}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_d

    new-instance v10, Landroid/text/style/StyleSpan;

    const/4 v11, 0x1

    invoke-direct {v10, v11}, Landroid/text/style/StyleSpan;-><init>(I)V

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    const/4 v11, 0x0

    invoke-virtual {v2, v10, v11, v5, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_d
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-nez p3, :cond_e

    iget-object v6, v6, LOn0;->c:Ljava/lang/String;

    move-object/from16 v2, p1

    move-object/from16 v5, p2

    :goto_a
    move-object/from16 v10, v16

    move-object/from16 v11, v17

    goto :goto_8

    :cond_e
    :goto_b
    move-object/from16 v2, p1

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    goto :goto_a

    :cond_f
    move-object/from16 v16, v10

    move-object/from16 v17, v11

    invoke-virtual/range {v16 .. v16}, Ljava/util/Random;->nextInt()I

    move-result v6

    invoke-static/range {p2 .. p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    move-result v10

    invoke-static {v14}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v15, v10}, LMx0;->a(I)Landroid/content/Intent;

    move-result-object v10

    const-string v11, "onesignalData"

    move-object/from16 p1, v0

    invoke-virtual {v12}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v11, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0, v8, v14}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object v0

    invoke-static {v0, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v3, Lj32;->c:LAn0;

    const/high16 v8, 0xc000000

    iget-object v10, v15, LMx0;->a:Landroid/content/Context;

    invoke-static {v10, v6, v0, v8}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v0

    const-string v6, "build(...)"

    const/16 v10, 0x8

    if-eqz v1, :cond_10

    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    move-result v11

    const/4 v8, 0x1

    if-gt v11, v8, :cond_11

    :cond_10
    if-nez v1, :cond_1e

    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    move-result v8

    if-lez v8, :cond_1e

    :cond_11
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->size()I

    move-result v8

    xor-int/lit8 v11, v1, 0x1

    add-int/2addr v8, v11

    const-string v11, "grp_msg"

    invoke-static {v11, v12}, LLV1;->f0(Ljava/lang/String;Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_12

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    const-string v15, "$[notif_count]"

    invoke-static {v11, v15, v12}, LE12;->s0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    goto :goto_c

    :cond_12
    const-string v11, " new messages"

    invoke-static {v8, v11}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v11

    :goto_c
    check-cast v7, LZ91;

    invoke-virtual {v7, v13}, LZ91;->d(Lda1;)LZ91$a;

    move-result-object v12

    iget-object v13, v13, Lda1;->b:LH91;

    iget-object v12, v12, LZ91$a;->a:LV91;

    if-eqz v1, :cond_13

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    const/4 v15, 0x1

    invoke-virtual {v12, v10, v15}, LV91;->d(IZ)V

    const/4 v15, 0x0

    invoke-virtual {v12, v15}, LV91;->c(I)V

    const/4 v15, 0x0

    invoke-virtual {v12, v15}, LV91;->e(Landroid/net/Uri;)V

    iget-object v10, v12, LV91;->w:Landroid/app/Notification;

    iput-object v15, v10, Landroid/app/Notification;->vibrate:[J

    move-object/from16 v16, v15

    invoke-static/range {v16 .. v16}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v15

    iput-object v15, v10, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    goto :goto_d

    :cond_13
    const/16 v16, 0x0

    :goto_d
    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v0, v12, LV91;->g:Landroid/app/PendingIntent;

    iget-object v0, v12, LV91;->w:Landroid/app/Notification;

    iput-object v9, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v3}, Lj32;->c()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {v3}, Lj32;->c()Landroid/content/Context;

    move-result-object v9

    invoke-virtual {v9}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v9

    invoke-virtual {v0, v9}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-static {v0}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v12, LV91;->e:Ljava/lang/CharSequence;

    invoke-static {v11}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    iput-object v0, v12, LV91;->f:Ljava/lang/CharSequence;

    iput v8, v12, LV91;->i:I

    invoke-virtual {v7}, LZ91;->i()I

    move-result v0

    iget-object v8, v12, LV91;->w:Landroid/app/Notification;

    iput v0, v8, Landroid/app/Notification;->icon:I

    const-string v0, "ic_onesignal_large_icon_default"

    invoke-virtual {v7, v0}, LZ91;->f(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    invoke-virtual {v7, v0}, LZ91;->o(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    if-nez v0, :cond_14

    move-object/from16 v7, v16

    const/4 v15, 0x1

    goto :goto_e

    :cond_14
    new-instance v7, Landroidx/core/graphics/drawable/IconCompat;

    const/4 v15, 0x1

    invoke-direct {v7, v15}, Landroidx/core/graphics/drawable/IconCompat;-><init>(I)V

    iput-object v0, v7, Landroidx/core/graphics/drawable/IconCompat;->b:Ljava/lang/Object;

    :goto_e
    iput-object v7, v12, LV91;->h:Landroidx/core/graphics/drawable/IconCompat;

    const/16 v0, 0x8

    invoke-virtual {v12, v0, v1}, LV91;->d(IZ)V

    const/16 v0, 0x10

    const/4 v7, 0x0

    invoke-virtual {v12, v0, v7}, LV91;->d(IZ)V

    iput-object v14, v12, LV91;->m:Ljava/lang/String;

    iput-boolean v15, v12, LV91;->n:Z

    :try_start_0
    iput v4, v12, LV91;->u:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    if-nez v1, :cond_15

    iget-object v0, v12, LV91;->w:Landroid/app/Notification;

    invoke-static {v11}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    iput-object v4, v0, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    :cond_15
    new-instance v0, LT91;

    const/4 v15, 0x1

    invoke-direct {v0, v15}, LT91;-><init>(I)V

    if-nez v1, :cond_1b

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v13, LH91;->g:Ljava/lang/String;

    if-eqz v1, :cond_16

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v1, v13, LH91;->g:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    goto :goto_f

    :cond_16
    move-object/from16 v1, v16

    :goto_f
    if-nez v1, :cond_17

    move-object v1, v5

    goto :goto_10

    :cond_17
    invoke-virtual {v1, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_10
    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v13, LH91;->h:Ljava/lang/String;

    if-eqz v2, :cond_19

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_18

    goto :goto_11

    :cond_18
    move-object v5, v2

    :cond_19
    :goto_11
    new-instance v2, Landroid/text/SpannableString;

    invoke-static {v1, v5}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v4}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_1a

    new-instance v4, Landroid/text/style/StyleSpan;

    const/4 v15, 0x1

    invoke-direct {v4, v15}, Landroid/text/style/StyleSpan;-><init>(I)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v14, 0x0

    invoke-virtual {v2, v4, v14, v1, v14}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_1a
    iget-object v1, v0, LT91;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-static {v2}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1b
    invoke-virtual/range {p1 .. p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1c
    :goto_12
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/text/SpannableString;

    if-eqz v2, :cond_1c

    iget-object v4, v0, LT91;->f:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    invoke-static {v2}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1d
    invoke-static {v11}, LV91;->b(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v1

    iput-object v1, v0, LW91;->c:Ljava/lang/Object;

    invoke-virtual {v12, v0}, LV91;->f(LW91;)V

    invoke-virtual {v12}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_13

    :cond_1e
    invoke-static/range {v17 .. v17}, Lbz0;->n(Ljava/lang/Object;)V

    move-object/from16 v11, v17

    iget-object v2, v11, LZ91$a;->a:LV91;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, v2, LV91;->b:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->clear()V

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    move-result v23

    move-object/from16 v19, v7

    check-cast v19, LZ91;

    move-object/from16 v22, v2

    move-object/from16 v20, v12

    move-object/from16 v24, v14

    move-object/from16 v21, v15

    invoke-virtual/range {v19 .. v24}, LZ91;->a(Lorg/json/JSONObject;LMx0;LV91;ILjava/lang/String;)V

    move-object/from16 v7, v19

    iput-object v0, v2, LV91;->g:Landroid/app/PendingIntent;

    iget-object v0, v2, LV91;->w:Landroid/app/Notification;

    iput-object v9, v0, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    const/16 v0, 0x8

    invoke-virtual {v2, v0, v1}, LV91;->d(IZ)V

    const/16 v0, 0x10

    const/4 v15, 0x0

    invoke-virtual {v2, v0, v15}, LV91;->d(IZ)V

    iput-object v14, v2, LV91;->m:Ljava/lang/String;

    const/4 v15, 0x1

    iput-boolean v15, v2, LV91;->n:Z

    :try_start_1
    iput v4, v2, LV91;->u:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    invoke-virtual {v2}, LV91;->a()Landroid/app/Notification;

    move-result-object v0

    invoke-static {v0, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v11, v0}, LZ91;->b(LZ91$a;Landroid/app/Notification;)V

    :goto_13
    invoke-virtual {v3}, Lj32;->c()Landroid/content/Context;

    move-result-object v1

    new-instance v2, LRa1;

    invoke-direct {v2, v1}, LRa1;-><init>(Landroid/content/Context;)V

    invoke-virtual/range {p2 .. p2}, Ljava/lang/Integer;->intValue()I

    move-result v1

    invoke-virtual {v2, v1, v0}, LRa1;->a(ILandroid/app/Notification;)V

    return-object v18
.end method

.method public final c()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lj32;->a:LWl0;

    check-cast v0, Lcom/onesignal/core/internal/application/impl/a;

    iget-object v0, v0, Lcom/onesignal/core/internal/application/impl/a;->e:Landroid/content/Context;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object v0
.end method
