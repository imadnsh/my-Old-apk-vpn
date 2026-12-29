.class public final synthetic Lj72;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lj72;->a:I

    iput-object p2, p0, Lj72;->b:Ljava/lang/Object;

    iput-object p3, p0, Lj72;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LSG;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, Lj72;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj72;->b:Ljava/lang/Object;

    check-cast p2, LP32;

    iput-object p2, p0, Lj72;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lk92;Lvd;Lob;)V
    .locals 0

    .line 3
    const/4 p1, 0x3

    iput p1, p0, Lj72;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lj72;->b:Ljava/lang/Object;

    iput-object p3, p0, Lj72;->c:Ljava/lang/Object;

    return-void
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


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 14

    iget v0, p0, Lj72;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x1

    sget-object v3, LTi2;->a:LTi2;

    iget-object v4, p0, Lj72;->c:Ljava/lang/Object;

    iget-object v5, p0, Lj72;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v5, LMs2;

    check-cast v4, Ljava/lang/String;

    :try_start_0
    sget-object v0, LGz0;->j:Lr20;

    iget-object v1, v5, LMs2;->a:Ljava/lang/String;

    const-string v2, "/v1/events/batch"

    iget-object v5, v5, LMs2;->b:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v5, v4}, Lr20;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lq20;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_0
    return-object v3

    :pswitch_0
    check-cast v5, Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    check-cast v4, Ljava/lang/String;

    invoke-static {v5, v4}, Lcom/unity3d/services/core/di/UnityAdsModule;->a(Lcom/unity3d/services/core/properties/ApplicationContextProvider;Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    return-object v0

    :pswitch_1
    check-cast v5, Lvd;

    check-cast v4, Lob;

    iget-object v0, v5, Lvd;->a:Ljava/lang/Object;

    check-cast v0, LLO0;

    instance-of v1, v0, LKO0;

    if-eqz v1, :cond_0

    move-object v1, v0

    check-cast v1, LKO0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_1
    check-cast v0, LKO0;

    iget-object v1, v0, LKO0;->a:Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    iget-object v0, v4, Lob;->a:Landroid/content/Context;

    new-instance v2, Landroid/content/Intent;

    const-string v4, "android.intent.action.VIEW"

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v5

    invoke-direct {v2, v4, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-static {v0, v2}, Lj72;->safedk_Context_startActivity_97cb3195734cf5c9cc3418feeafa6dd6(Landroid/content/Context;Landroid/content/Intent;)V
    :try_end_2
    .catch Landroid/content/ActivityNotFoundException; {:try_start_2 .. :try_end_2} :catch_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_3
    new-instance v2, Ljava/lang/IllegalArgumentException;

    const-string v4, "Can\'t open "

    const/16 v5, 0x2e

    invoke-static {v5, v4, v1}, LMm1;->j(CLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
    :try_end_3
    .catch Ljava/lang/IllegalArgumentException; {:try_start_3 .. :try_end_3} :catch_1

    :cond_0
    instance-of v1, v0, LJO0;

    if-eqz v1, :cond_1

    move-object v1, v0

    check-cast v1, LJO0;

    iget-object v1, v1, LJO0;->c:LMO0;

    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, LMO0;->onClick(LLO0;)V

    :catch_1
    :cond_1
    :goto_1
    return-object v3

    :pswitch_2
    check-cast v5, Lq82;

    check-cast v4, LV31;

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGx0;

    iget-wide v3, v0, LGx0;->a:J

    invoke-virtual {v5}, Lq82;->i()Lsd1;

    move-result-object v0

    if-eqz v0, :cond_8

    iget-wide v8, v0, Lsd1;->a:J

    invoke-virtual {v5}, Lq82;->m()Lwd;

    move-result-object v0

    if-eqz v0, :cond_8

    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_5

    :cond_2
    iget-object v0, v5, Lq82;->r:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lij0;

    const/4 v10, -0x1

    if-nez v0, :cond_3

    move v0, v10

    goto :goto_2

    :cond_3
    sget-object v11, Ls82;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v11, v0

    :goto_2
    if-eq v0, v10, :cond_8

    const-wide v10, 0xffffffffL

    const/4 v12, 0x2

    const/16 v13, 0x20

    if-eq v0, v2, :cond_5

    if-eq v0, v12, :cond_5

    const/4 v2, 0x3

    if-ne v0, v2, :cond_4

    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v0

    iget-wide v6, v0, LB82;->b:J

    sget v0, Lv92;->c:I

    and-long/2addr v6, v10

    :goto_3
    long-to-int v0, v6

    goto :goto_4

    :cond_4
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_5
    invoke-virtual {v5}, Lq82;->n()LB82;

    move-result-object v0

    iget-wide v6, v0, LB82;->b:J

    sget v0, Lv92;->c:I

    shr-long/2addr v6, v13

    goto :goto_3

    :goto_4
    iget-object v2, v5, Lq82;->d:LeN0;

    if-eqz v2, :cond_8

    invoke-virtual {v2}, LeN0;->d()Lf92;

    move-result-object v2

    if-nez v2, :cond_6

    goto :goto_5

    :cond_6
    iget-object v6, v5, Lq82;->d:LeN0;

    if-eqz v6, :cond_8

    iget-object v6, v6, LeN0;->a:Ly72;

    iget-object v6, v6, Ly72;->a:Lwd;

    if-nez v6, :cond_7

    goto :goto_5

    :cond_7
    iget-object v5, v5, Lq82;->b:Lvd1;

    invoke-interface {v5, v0}, Lvd1;->N(I)I

    move-result v0

    iget-object v5, v6, Lwd;->b:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    invoke-static {v0, v1, v5}, Lfk0;->r(III)I

    move-result v0

    invoke-virtual {v2, v8, v9}, Lf92;->d(J)J

    move-result-wide v5

    shr-long/2addr v5, v13

    long-to-int v1, v5

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget-object v2, v2, Lf92;->a:Le92;

    iget-object v5, v2, Le92;->b:LS21;

    invoke-virtual {v5, v0}, LS21;->d(I)I

    move-result v0

    invoke-virtual {v2, v0}, Le92;->e(I)F

    move-result v6

    invoke-virtual {v2, v0}, Le92;->f(I)F

    move-result v2

    invoke-static {v6, v2}, Ljava/lang/Math;->min(FF)F

    move-result v7

    invoke-static {v6, v2}, Ljava/lang/Math;->max(FF)F

    move-result v2

    invoke-static {v1, v7, v2}, Lfk0;->q(FFF)F

    move-result v2

    const-wide/16 v6, 0x0

    invoke-static {v3, v4, v6, v7}, LGx0;->a(JJ)Z

    move-result v6

    if-nez v6, :cond_9

    sub-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    shr-long/2addr v3, v13

    long-to-int v3, v3

    div-int/2addr v3, v12

    int-to-float v3, v3

    cmpl-float v1, v1, v3

    if-lez v1, :cond_9

    :cond_8
    :goto_5
    const-wide v6, 0x7fc000007fc00000L    # 2.247117487993712E307

    goto :goto_6

    :cond_9
    invoke-virtual {v5, v0}, LS21;->f(I)F

    move-result v1

    invoke-virtual {v5, v0}, LS21;->b(I)F

    move-result v0

    sub-float/2addr v0, v1

    int-to-float v3, v12

    div-float/2addr v0, v3

    add-float/2addr v0, v1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v1

    int-to-long v1, v1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    int-to-long v3, v0

    shl-long/2addr v1, v13

    and-long/2addr v3, v10

    or-long v6, v1, v3

    :goto_6
    new-instance v0, Lsd1;

    invoke-direct {v0, v6, v7}, Lsd1;-><init>(J)V

    return-object v0

    :pswitch_3
    check-cast v5, LSG;

    check-cast v4, LP32;

    sget-object v0, LVG;->d:LVG;

    new-instance v1, Ly82;

    const/4 v6, 0x0

    invoke-direct {v1, v4, v6}, Ly82;-><init>(Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v5, v6, v0, v1, v2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-object v3

    :pswitch_4
    check-cast v5, Landroid/content/Context;

    check-cast v4, Landroid/view/textclassifier/TextClassification;

    invoke-virtual {v4}, Landroid/view/textclassifier/TextClassification;->getText()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :cond_a
    invoke-virtual {v4}, Landroid/view/textclassifier/TextClassification;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const/high16 v2, 0xc000000

    invoke-static {v5, v1, v0, v2}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;

    move-result-object v1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x22

    if-lt v0, v2, :cond_b

    :try_start_4
    invoke-static {}, Landroid/app/ActivityOptions;->makeBasic()Landroid/app/ActivityOptions;

    move-result-object v0

    invoke-static {v0}, LyX0;->g(Landroid/app/ActivityOptions;)Landroid/app/ActivityOptions;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/ActivityOptions;->toBundle()Landroid/os/Bundle;

    move-result-object v0

    invoke-static {v1, v0}, LyX0;->r(Landroid/app/PendingIntent;Landroid/os/Bundle;)V
    :try_end_4
    .catch Landroid/app/PendingIntent$CanceledException; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_7

    :catch_2
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "error sending pendingIntent: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " error: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "TextClassification"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_7

    :cond_b
    invoke-virtual {v1}, Landroid/app/PendingIntent;->send()V

    :goto_7
    return-object v3

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
