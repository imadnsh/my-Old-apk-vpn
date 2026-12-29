.class public final synthetic LRv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lcom/ironsource/Qe;

.field public final synthetic d:Lcom/ironsource/Oe;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;I)V
    .locals 0

    iput p4, p0, LRv2;->a:I

    iput-object p1, p0, LRv2;->b:Landroid/content/Context;

    iput-object p2, p0, LRv2;->c:Lcom/ironsource/Qe;

    iput-object p3, p0, LRv2;->d:Lcom/ironsource/Oe;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget v0, p0, LRv2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LRv2;->c:Lcom/ironsource/Qe;

    iget-object v1, p0, LRv2;->d:Lcom/ironsource/Oe;

    iget-object v2, p0, LRv2;->b:Landroid/content/Context;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Xe;->g(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LRv2;->c:Lcom/ironsource/Qe;

    iget-object v1, p0, LRv2;->d:Lcom/ironsource/Oe;

    iget-object v2, p0, LRv2;->b:Landroid/content/Context;

    invoke-static {v2, v0, v1}, Lcom/ironsource/Xe;->i(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
