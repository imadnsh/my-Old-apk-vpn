.class public final synthetic Lfr2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Oe;

.field public final synthetic c:Lcom/ironsource/He;


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/He;Lcom/ironsource/Oe;)V
    .locals 1

    .line 1
    const/4 v0, 0x2

    iput v0, p0, Lfr2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfr2;->c:Lcom/ironsource/He;

    iput-object p2, p0, Lfr2;->b:Lcom/ironsource/Oe;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/Oe;Lcom/ironsource/He;I)V
    .locals 0

    .line 2
    iput p3, p0, Lfr2;->a:I

    iput-object p1, p0, Lfr2;->b:Lcom/ironsource/Oe;

    iput-object p2, p0, Lfr2;->c:Lcom/ironsource/He;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lfr2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lfr2;->c:Lcom/ironsource/He;

    iget-object v1, p0, Lfr2;->b:Lcom/ironsource/Oe;

    invoke-static {v0, v1}, Lcom/ironsource/Xe$a;->b(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lfr2;->b:Lcom/ironsource/Oe;

    iget-object v1, p0, Lfr2;->c:Lcom/ironsource/He;

    invoke-static {v1, v0}, Lcom/ironsource/Xe;->h(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lfr2;->b:Lcom/ironsource/Oe;

    iget-object v1, p0, Lfr2;->c:Lcom/ironsource/He;

    invoke-static {v1, v0}, Lcom/ironsource/We;->q(Lcom/ironsource/He;Lcom/ironsource/Oe;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
