.class public final synthetic Lcom/ironsource/wh;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lcom/ironsource/wh;->a:I

    iput-object p2, p0, Lcom/ironsource/wh;->b:Ljava/lang/Object;

    iput-object p3, p0, Lcom/ironsource/wh;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lcom/ironsource/wh;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lcom/ironsource/wh;->b:Ljava/lang/Object;

    check-cast v0, LEN0;

    iget-object v1, p0, Lcom/ironsource/wh;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/E1$a;

    invoke-static {v0, v1}, Lcom/ironsource/E1$a;->b(LEN0;Lcom/ironsource/E1$a;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lcom/ironsource/wh;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/B3$c;

    iget-object v1, p0, Lcom/ironsource/wh;->c:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/S7$a;

    invoke-static {v0, v1}, Lcom/ironsource/B3$c;->a(Lcom/ironsource/B3$c;Lcom/ironsource/S7$a;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
