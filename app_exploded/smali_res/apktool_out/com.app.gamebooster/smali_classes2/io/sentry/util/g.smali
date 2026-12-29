.class public final synthetic Lio/sentry/util/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/util/e;
.implements Lio/sentry/D1;
.implements Lcom/vungle/ads/internal/ui/view/b;
.implements Lcom/applovin/impl/c4$a;
.implements LOe0;
.implements Lcom/applovin/impl/v0$c;
.implements Lcom/applovin/impl/x4$b;
.implements Lcom/ironsource/wg;
.implements Lcom/applovin/impl/w3$b;
.implements Lcom/ironsource/D;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/util/h;Lio/sentry/ILogger;)V
    .locals 0

    .line 1
    const/4 p1, 0x0

    iput p1, p0, Lio/sentry/util/g;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lio/sentry/util/g;->a:I

    iput-object p1, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/zc;

    invoke-static {v0, p1, p2}, Lcom/ironsource/zc;->l(Lcom/ironsource/zc;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object p1

    return-object p1
.end method

.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    check-cast p1, Ljava/lang/Long;

    invoke-static {v0, p1}, Lcom/applovin/impl/y3;->c(Ljava/lang/Long;Ljava/lang/Long;)Ljava/lang/Long;

    move-result-object p1

    return-object p1
.end method

.method public a(FF)V
    .locals 1

    .line 3
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/view/m;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/ui/view/m;->a(Lcom/vungle/ads/internal/ui/view/m;FF)V

    return-void
.end method

.method public a(I)V
    .locals 1

    .line 4
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r5;

    invoke-virtual {v0, p1}, Lcom/applovin/impl/q5;->a(I)V

    return-void
.end method

.method public a(Lcom/applovin/impl/v0$b;)V
    .locals 1

    .line 6
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/v0;

    invoke-static {v0, p1}, Lcom/applovin/impl/v0;->a(Lcom/applovin/impl/v0;Lcom/applovin/impl/v0$b;)V

    return-void
.end method

.method public a(Lte0;)V
    .locals 1

    .line 5
    iget v0, p0, Lio/sentry/util/g;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-static {v0, p1}, Lcom/ironsource/xg;->e(Landroid/os/Handler;Lte0;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/environment/thread/b;

    invoke-static {v0, p1}, Lcom/ironsource/xg;->b(Lcom/ironsource/environment/thread/b;Lte0;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public a(ZLjava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 7
    iget v0, p0, Lio/sentry/util/g;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/y1;

    check-cast p2, Ljava/lang/Void;

    check-cast p3, Ljava/lang/Void;

    invoke-static {v0, p1, p2, p3}, Lcom/applovin/impl/y1;->l(Lcom/applovin/impl/y1;ZLjava/lang/Void;Ljava/lang/Void;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/x4$a;

    invoke-static {v0, p1, p2, p3}, Lcom/applovin/impl/x4;->b(Lcom/applovin/impl/x4$a;ZLjava/lang/Object;Ljava/lang/Object;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-static {v0, p1, p2, p3}, Lcom/applovin/impl/x4;->c(Ljava/lang/Runnable;ZLjava/lang/Object;Ljava/lang/Object;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x6
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/u7;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, p1}, Lcom/applovin/impl/u7;->e1(Lcom/applovin/impl/u7;Lcom/applovin/impl/m5;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public b(LyQ;)V
    .locals 2

    iget-object p1, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/f0;

    new-instance v0, LyQ;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LyQ;-><init>(I)V

    invoke-interface {p1, v0}, Lio/sentry/f0;->K(LyQ;)V

    return-void
.end method

.method public e()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lio/sentry/util/g;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/ILogger;

    const-string v1, "androidx.core.app.FrameMetricsAggregator"

    invoke-static {v1, v0}, Lio/sentry/util/h;->b(Ljava/lang/String;Lio/sentry/ILogger;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
