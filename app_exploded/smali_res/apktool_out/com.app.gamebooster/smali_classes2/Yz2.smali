.class public final synthetic LYz2;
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


# direct methods
.method public synthetic constructor <init>(Lcom/applovin/impl/s1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    .line 1
    const/4 v0, 0x3

    iput v0, p0, LYz2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYz2;->c:Ljava/lang/Object;

    iput-object p2, p0, LYz2;->b:Ljava/lang/Object;

    iput-object p3, p0, LYz2;->e:Ljava/lang/Object;

    iput-object p4, p0, LYz2;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p5, p0, LYz2;->a:I

    iput-object p1, p0, LYz2;->c:Ljava/lang/Object;

    iput-object p2, p0, LYz2;->d:Ljava/lang/Object;

    iput-object p3, p0, LYz2;->b:Ljava/lang/Object;

    iput-object p4, p0, LYz2;->e:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget v0, p0, LYz2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LYz2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/adview/AppLovinAdViewEventListener;

    iget-object v1, p0, LYz2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/sdk/AppLovinAd;

    iget-object v2, p0, LYz2;->b:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/adview/AppLovinAdView;

    iget-object v3, p0, LYz2;->e:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/adview/AppLovinAdViewDisplayErrorCode;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/x2;->q(Lcom/applovin/adview/AppLovinAdViewEventListener;Lcom/applovin/sdk/AppLovinAd;Lcom/applovin/adview/AppLovinAdView;Lcom/applovin/adview/AppLovinAdViewDisplayErrorCode;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LYz2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/s1;

    iget-object v1, p0, LYz2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, LYz2;->e:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LYz2;->d:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/s1;->e(Lcom/applovin/impl/s1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LYz2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r2;

    iget-object v1, p0, LYz2;->d:Ljava/lang/Object;

    check-cast v1, Landroid/view/ViewGroup;

    iget-object v2, p0, LYz2;->b:Ljava/lang/Object;

    check-cast v2, Landroid/app/Activity;

    iget-object v3, p0, LYz2;->e:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/adview/AppLovinFullscreenAdViewObserver;

    invoke-static {v0, v2, v3, v1}, Lcom/applovin/impl/r2;->c(Lcom/applovin/impl/r2;Landroid/app/Activity;Lcom/applovin/adview/AppLovinFullscreenAdViewObserver;Landroid/view/ViewGroup;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LYz2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/pd;

    iget-object v1, p0, LYz2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/unity3d/mediation/rewarded/LevelPlayReward;

    iget-object v2, p0, LYz2;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LYz2;->e:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/d1;

    invoke-static {v0, v1, v2, v3}, Lcom/ironsource/ob;->i(Lcom/ironsource/pd;Lcom/unity3d/mediation/rewarded/LevelPlayReward;Ljava/lang/String;Lcom/ironsource/d1;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LYz2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/j;

    iget-object v1, p0, LYz2;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/impl/j$b;

    iget-object v2, p0, LYz2;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget-object v3, p0, LYz2;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-static {v0, v1, v2, v3}, Lcom/applovin/impl/j;->a(Lcom/applovin/impl/j;Lcom/applovin/impl/j$b;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
