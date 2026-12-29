.class public final synthetic Lcn2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;JLjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p5, p0, Lcn2;->a:I

    iput-object p1, p0, Lcn2;->c:Ljava/lang/Object;

    iput-wide p2, p0, Lcn2;->b:J

    iput-object p4, p0, Lcn2;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;JI)V
    .locals 0

    .line 2
    iput p5, p0, Lcn2;->a:I

    iput-object p1, p0, Lcn2;->c:Ljava/lang/Object;

    iput-object p2, p0, Lcn2;->d:Ljava/lang/Object;

    iput-wide p3, p0, Lcn2;->b:J

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget v0, p0, Lcn2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/ob;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v1, LnN0;

    iget-wide v2, p0, Lcn2;->b:J

    invoke-static {v0, v2, v3, v1}, Lcom/ironsource/ob;->o(Lcom/ironsource/ob;JLnN0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/n5;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Thread;

    iget-wide v2, p0, Lcn2;->b:J

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/n5;->a(Lcom/applovin/impl/n5;Ljava/lang/Thread;J)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lio/sentry/android/replay/capture/e;

    iget-object v0, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v0, Ld3;

    iget-object v1, v4, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v1, :cond_0

    iget-wide v2, p0, Lcn2;->b:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Ld3;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object v0, v4, Lio/sentry/android/replay/capture/e;->x:Lio/sentry/transport/f;

    invoke-interface {v0}, Lio/sentry/transport/f;->a()J

    move-result-wide v0

    iget-object v2, v4, Lio/sentry/android/replay/capture/e;->v:Lio/sentry/U2;

    invoke-virtual {v2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v2

    iget-wide v2, v2, Lio/sentry/Y2;->j:J

    sub-long v2, v0, v2

    iget-object v0, v4, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    const/4 v7, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2, v3}, Lio/sentry/android/replay/i;->i(J)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v7

    :goto_0
    iget-object v1, v4, Lio/sentry/android/replay/capture/c;->l:Lio/sentry/android/replay/capture/b;

    sget-object v5, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v6, 0x2

    aget-object v5, v5, v6

    invoke-virtual {v1, v4, v5, v0}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    iget-object v0, v4, Lio/sentry/android/replay/capture/e;->y:Ljava/util/ArrayList;

    new-instance v5, LTE1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lnc;

    invoke-direct/range {v1 .. v6}, Lnc;-><init>(JLjava/lang/Object;Ljava/io/Serializable;I)V

    invoke-static {v0, v1}, Lyz;->A0(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V

    iget-boolean v1, v5, LTE1;->a:Z

    if-eqz v1, :cond_5

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, v1, 0x1

    if-ltz v1, :cond_4

    check-cast v2, Lio/sentry/android/replay/capture/h;

    iget-object v4, v2, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iput v1, v4, Lio/sentry/W2;->t:I

    iget-object v2, v2, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    iget-object v2, v2, Lio/sentry/C1;->b:Ljava/util/List;

    if-eqz v2, :cond_3

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_2
    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/rrweb/b;

    instance-of v5, v4, Lio/sentry/rrweb/m;

    if-eqz v5, :cond_2

    check-cast v4, Lio/sentry/rrweb/m;

    iput v1, v4, Lio/sentry/rrweb/m;->d:I

    goto :goto_2

    :cond_3
    move v1, v3

    goto :goto_1

    :cond_4
    invoke-static {}, LUv2;->p0()V

    throw v7

    :cond_5
    return-void

    :pswitch_2
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v1, Landroid/content/res/Configuration;

    iget-object v2, v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->b:Lio/sentry/M1;

    if-eqz v2, :cond_9

    iget-object v2, v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->a:Landroid/content/Context;

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v2

    iget v2, v2, Landroid/content/res/Configuration;->orientation:I

    const/4 v3, 0x1

    if-eq v2, v3, :cond_7

    const/4 v3, 0x2

    if-eq v2, v3, :cond_6

    const/4 v2, 0x0

    goto :goto_3

    :cond_6
    sget-object v2, Lio/sentry/protocol/g;->LANDSCAPE:Lio/sentry/protocol/g;

    goto :goto_3

    :cond_7
    sget-object v2, Lio/sentry/protocol/g;->PORTRAIT:Lio/sentry/protocol/g;

    :goto_3
    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v2, v3}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    goto :goto_4

    :cond_8
    const-string v2, "undefined"

    :goto_4
    new-instance v3, Lio/sentry/g;

    iget-wide v4, p0, Lcn2;->b:J

    invoke-direct {v3, v4, v5}, Lio/sentry/g;-><init>(J)V

    const-string v4, "navigation"

    iput-object v4, v3, Lio/sentry/g;->e:Ljava/lang/String;

    const-string v4, "device.orientation"

    iput-object v4, v3, Lio/sentry/g;->g:Ljava/lang/String;

    const-string v4, "position"

    invoke-virtual {v3, v2, v4}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    iput-object v2, v3, Lio/sentry/g;->i:Lio/sentry/t2;

    new-instance v2, Lio/sentry/L;

    invoke-direct {v2}, Lio/sentry/L;-><init>()V

    const-string v4, "android:configuration"

    invoke-virtual {v2, v1, v4}, Lio/sentry/L;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;->b:Lio/sentry/M1;

    invoke-virtual {v0, v3, v2}, Lio/sentry/M1;->h(Lio/sentry/g;Lio/sentry/L;)V

    :cond_9
    return-void

    :pswitch_3
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, Lte0;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-wide v2, p0, Lcn2;->b:J

    invoke-static {v0, v2, v3, v1}, Lcom/vungle/ads/internal/ilrd/b;->a(Lte0;JLjava/lang/String;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Ya;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/w3$c;

    iget-wide v2, p0, Lcn2;->b:J

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/Ya;->e(Lcom/ironsource/Ya;Lcom/ironsource/w3$c;J)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lcn2;->c:Ljava/lang/Object;

    check-cast v0, LhJ1;

    iget-object v0, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v0, Len2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Len2;

    iget-object v1, p0, Lcn2;->d:Ljava/lang/Object;

    iget-wide v2, p0, Lcn2;->b:J

    invoke-interface {v0, v1, v2, v3}, Len2;->onRenderedFirstFrame(Ljava/lang/Object;J)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
