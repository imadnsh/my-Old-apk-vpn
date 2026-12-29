.class public final synthetic Led0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBE;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, Led0;->a:I

    iput-object p1, p0, Led0;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 2

    iget v0, p0, Led0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Led0;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/ad/a;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, p1}, Lcom/applovin/impl/sdk/ad/a;->e1(Lcom/applovin/impl/sdk/ad/a;Lcom/applovin/impl/m5;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Led0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    check-cast p1, LMn1;

    invoke-virtual {v0}, Landroidx/fragment/app/x;->O()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean p1, p1, LMn1;->a:Z

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/x;->s(ZZ)V

    :cond_0
    return-void

    :pswitch_1
    iget-object v0, p0, Led0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    check-cast p1, LZ21;

    invoke-virtual {v0}, Landroidx/fragment/app/x;->O()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-boolean p1, p1, LZ21;->a:Z

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Landroidx/fragment/app/x;->n(ZZ)V

    :cond_1
    return-void

    :pswitch_2
    iget-object v0, p0, Led0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {v0}, Landroidx/fragment/app/x;->O()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    const/16 v1, 0x50

    if-ne p1, v1, :cond_2

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroidx/fragment/app/x;->m(Z)V

    :cond_2
    return-void

    :pswitch_3
    iget-object v0, p0, Led0;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    check-cast p1, Landroid/content/res/Configuration;

    invoke-virtual {v0}, Landroidx/fragment/app/x;->O()Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    invoke-virtual {v0, v1, p1}, Landroidx/fragment/app/x;->i(ZLandroid/content/res/Configuration;)V

    :cond_3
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
