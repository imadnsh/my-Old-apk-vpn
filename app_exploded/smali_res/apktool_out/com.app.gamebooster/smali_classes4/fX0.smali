.class public final synthetic LfX0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V
    .locals 0

    iput p1, p0, LfX0;->a:I

    iput-object p2, p0, LfX0;->c:Ljava/lang/Object;

    iput-object p3, p0, LfX0;->d:Ljava/lang/Object;

    iput-boolean p6, p0, LfX0;->b:Z

    iput-object p4, p0, LfX0;->e:Ljava/lang/Object;

    iput-object p5, p0, LfX0;->f:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget v0, p0, LfX0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LfX0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    iget-object v1, p0, LfX0;->d:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Oe;

    iget-object v2, p0, LfX0;->e:Ljava/lang/Object;

    check-cast v2, Landroid/content/Context;

    iget-object v3, p0, LfX0;->f:Ljava/lang/Object;

    check-cast v3, Lcom/ironsource/Qe;

    iget-boolean v4, p0, LfX0;->b:Z

    invoke-static {v0, v1, v4, v2, v3}, Lcom/ironsource/We;->b(Lcom/ironsource/We;Lcom/ironsource/Oe;ZLandroid/content/Context;Lcom/ironsource/Qe;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LfX0;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;

    iget-object v1, p0, LfX0;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAd;

    iget-object v2, p0, LfX0;->e:Ljava/lang/Object;

    check-cast v2, Lcom/applovin/impl/g3;

    iget-object v3, p0, LfX0;->f:Ljava/lang/Object;

    check-cast v3, Lcom/applovin/mediation/MaxError;

    iget-boolean v4, p0, LfX0;->b:Z

    invoke-static {v0, v1, v4, v2, v3}, Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;->c(Lcom/applovin/impl/mediation/ads/MaxFullscreenAdImpl$b;Lcom/applovin/mediation/MaxAd;ZLcom/applovin/impl/g3;Lcom/applovin/mediation/MaxError;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
