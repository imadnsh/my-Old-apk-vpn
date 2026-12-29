.class public final synthetic Lln;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p7, p0, Lln;->a:I

    iput-object p1, p0, Lln;->b:Ljava/lang/Object;

    iput-object p2, p0, Lln;->c:Ljava/lang/Object;

    iput-object p3, p0, Lln;->d:Ljava/lang/Object;

    iput-object p4, p0, Lln;->e:Ljava/lang/Object;

    iput-object p5, p0, Lln;->f:Ljava/lang/Object;

    iput-object p6, p0, Lln;->g:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 11

    iget v0, p0, Lln;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/ironsource/mediationsdk/o;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Landroid/view/View;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/ironsource/mediationsdk/ISBannerSize;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Landroid/content/Context;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lcom/ironsource/L3;

    invoke-static/range {v1 .. v6}, Lcom/ironsource/mediationsdk/j;->b(Lcom/ironsource/mediationsdk/o;Landroid/view/View;Lcom/ironsource/mediationsdk/ISBannerSize;Landroid/content/Context;Landroid/widget/FrameLayout$LayoutParams;Lcom/ironsource/L3;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/mediation/h;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/mediation/adapter/MaxSignalProvider;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/applovin/mediation/adapter/parameters/MaxAdapterSignalCollectionParameters;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Landroid/app/Activity;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lcom/applovin/impl/i5;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lcom/applovin/impl/x4;

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/mediation/h;->s(Lcom/applovin/impl/mediation/h;Lcom/applovin/mediation/adapter/MaxSignalProvider;Lcom/applovin/mediation/adapter/parameters/MaxAdapterSignalCollectionParameters;Landroid/app/Activity;Lcom/applovin/impl/i5;Lcom/applovin/impl/x4;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/lang/String;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/applovin/mediation/MaxAdFormat;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lcom/applovin/impl/sdk/l;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Ljava/lang/String;

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/mediation/ads/a;->b(Ljava/lang/String;Ljava/lang/String;Lcom/applovin/mediation/MaxAdFormat;Ljava/lang/String;Lcom/applovin/impl/sdk/l;Ljava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/String;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/lang/String;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lcom/facebook/react/bridge/Promise;

    invoke-static/range {v1 .. v6}, Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;->a(Lcom/app/gamebooster/turbomodule/eventdispatch/NativeEventDispatchModule;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/mediation/MediationServiceImpl;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Lcom/applovin/impl/x4;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lcom/applovin/impl/mediation/h;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Lcom/applovin/impl/mediation/MaxAdapterParametersImpl;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Lcom/applovin/impl/i5;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Landroid/app/Activity;

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/mediation/MediationServiceImpl;->f(Lcom/applovin/impl/mediation/MediationServiceImpl;Lcom/applovin/impl/x4;Lcom/applovin/impl/mediation/h;Lcom/applovin/impl/mediation/MaxAdapterParametersImpl;Lcom/applovin/impl/i5;Landroid/app/Activity;)V

    return-void

    :pswitch_4
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;

    iget-object v0, p0, Lln;->c:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Lln;->d:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Ljava/lang/String;

    iget-object v0, p0, Lln;->e:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Landroid/app/Activity;

    iget-object v0, p0, Lln;->f:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Landroid/view/ViewGroup;

    iget-object v0, p0, Lln;->g:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, LHN0;

    invoke-static/range {v1 .. v6}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;->q(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl;Ljava/lang/String;Ljava/lang/String;Landroid/app/Activity;Landroid/view/ViewGroup;LHN0;)V

    return-void

    :pswitch_5
    iget-object v0, p0, Lln;->b:Ljava/lang/Object;

    check-cast v0, LF92;

    iget-object v1, p0, Lln;->c:Ljava/lang/Object;

    check-cast v1, LbJ0;

    iget-object v2, p0, Lln;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    iget-object v3, p0, Lln;->e:Ljava/lang/Object;

    move-object v5, v3

    check-cast v5, Lwd;

    iget-object v3, p0, Lln;->f:Ljava/lang/Object;

    move-object v8, v3

    check-cast v8, LcR;

    iget-object v3, p0, Lln;->g:Ljava/lang/Object;

    move-object v9, v3

    check-cast v9, LHb0;

    const-string v3, "BackgroundTextMeasurement"

    invoke-static {v3}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    :try_start_0
    invoke-static {}, LVW1;->j()LOW1;

    move-result-object v3

    instance-of v4, v3, LT31;

    const/4 v6, 0x0

    if-eqz v4, :cond_0

    check-cast v3, LT31;

    goto :goto_0

    :cond_0
    move-object v3, v6

    :goto_0
    if-eqz v3, :cond_2

    invoke-virtual {v3, v6, v6}, LT31;->C(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)LT31;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v3, :cond_2

    :try_start_1
    invoke-virtual {v3}, LOW1;->j()LOW1;

    move-result-object v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    invoke-static {v0, v1}, Lgw2;->S(LF92;LbJ0;)LF92;

    move-result-object v6

    if-nez v2, :cond_1

    sget-object v2, Ls00;->a:Ls00;

    :cond_1
    move-object v7, v2

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :goto_1
    new-instance v4, LsN;

    invoke-direct/range {v4 .. v9}, LsN;-><init>(Lwd;LF92;Ljava/util/List;LcR;LHb0;)V

    invoke-virtual {v4}, LsN;->b()F
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-static {v10}, LOW1;->q(LOW1;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v3}, LT31;->w()LHP;

    move-result-object v0

    invoke-virtual {v0}, LHP;->k()V

    invoke-virtual {v3}, LT31;->c()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_1
    move-exception v0

    goto :goto_4

    :catchall_2
    move-exception v0

    goto :goto_3

    :goto_2
    :try_start_5
    invoke-static {v10}, LOW1;->q(LOW1;)V

    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :goto_3
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v0

    :try_start_7
    invoke-virtual {v3}, LT31;->c()V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot create a mutable snapshot of an read-only snapshot"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    nop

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
