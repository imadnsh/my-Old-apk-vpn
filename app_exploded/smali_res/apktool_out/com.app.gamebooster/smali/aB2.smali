.class public final synthetic LaB2;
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

    .line 1
    iput p1, p0, LaB2;->a:I

    iput-object p2, p0, LaB2;->c:Ljava/lang/Object;

    iput-object p3, p0, LaB2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/x6;LYE1;)V
    .locals 1

    .line 2
    const/4 v0, 0x1

    iput v0, p0, LaB2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LaB2;->b:Ljava/lang/Object;

    iput-object p2, p0, LaB2;->c:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, LaB2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LaB2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/yb;

    iget-object v1, p0, LaB2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/Ab;

    invoke-static {v0, v1}, Lcom/ironsource/yb;->j(Lcom/ironsource/yb;Lcom/ironsource/Ab;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LaB2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/yb;

    iget-object v1, p0, LaB2;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/ironsource/yb;->f(Lcom/ironsource/yb;Ljava/lang/String;)V

    return-void

    :pswitch_1
    iget-object v0, p0, LaB2;->c:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/yb;

    iget-object v1, p0, LaB2;->b:Ljava/lang/Object;

    check-cast v1, LnN0;

    invoke-static {v0, v1}, Lcom/ironsource/yb;->k(Lcom/ironsource/yb;LnN0;)V

    return-void

    :pswitch_2
    iget-object v0, p0, LaB2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/x6;

    iget-object v1, p0, LaB2;->c:Ljava/lang/Object;

    check-cast v1, LYE1;

    invoke-static {v0, v1}, Lcom/ironsource/x6;->P(Lcom/ironsource/x6;LYE1;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LaB2;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Throwable;

    iget-object v1, p0, LaB2;->b:Ljava/lang/Object;

    check-cast v1, Lcom/ironsource/x6;

    invoke-static {v0, v1}, Lcom/ironsource/x6;->V(Ljava/lang/Throwable;Lcom/ironsource/x6;)V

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
