.class public final synthetic La52;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Z

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;ZLjava/lang/Object;I)V
    .locals 0

    .line 1
    iput p4, p0, La52;->a:I

    iput-object p1, p0, La52;->c:Ljava/lang/Object;

    iput-boolean p2, p0, La52;->b:Z

    iput-object p3, p0, La52;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, La52;->a:I

    iput-boolean p1, p0, La52;->b:Z

    iput-object p2, p0, La52;->c:Ljava/lang/Object;

    iput-object p3, p0, La52;->d:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, La52;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, La52;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdRequestListener;

    iget-object v1, p0, La52;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-boolean v2, p0, La52;->b:Z

    invoke-static {v2, v0, v1}, Lcom/applovin/impl/x2;->l(ZLcom/applovin/mediation/MaxAdRequestListener;Ljava/lang/String;)V

    return-void

    :pswitch_0
    iget-object v0, p0, La52;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/MaxAdRevenueListener;

    iget-object v1, p0, La52;->d:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/MaxAd;

    iget-boolean v2, p0, La52;->b:Z

    invoke-static {v2, v0, v1}, Lcom/applovin/impl/x2;->r(ZLcom/applovin/mediation/MaxAdRevenueListener;Lcom/applovin/mediation/MaxAd;)V

    return-void

    :pswitch_1
    iget-object v0, p0, La52;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v$s;

    iget-object v1, p0, La52;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-boolean v2, p0, La52;->b:Z

    invoke-static {v0, v2, v1}, Lcom/ironsource/sdk/controller/v$s;->c(Lcom/ironsource/sdk/controller/v$s;ZLjava/lang/String;)V

    return-void

    :pswitch_2
    iget-object v0, p0, La52;->c:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/i0;

    iget-object v1, p0, La52;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    iget-boolean v2, p0, La52;->b:Z

    invoke-static {v0, v2, v1}, Lcom/applovin/impl/i0;->a(Lcom/applovin/impl/i0;ZLjava/lang/Runnable;)V

    return-void

    :pswitch_3
    iget-object v0, p0, La52;->c:Ljava/lang/Object;

    check-cast v0, LoN0;

    iget-object v1, p0, La52;->d:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Ta;

    iget-boolean v2, p0, La52;->b:Z

    invoke-static {v2, v0, v1}, Lcom/ironsource/Ta;->s(ZLoN0;Lcom/ironsource/Ta;)V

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
