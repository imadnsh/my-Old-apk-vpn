.class public final synthetic Le;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Throwable;

.field public final synthetic c:Lcom/ironsource/A;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Throwable;Lcom/ironsource/A;I)V
    .locals 0

    iput p3, p0, Le;->a:I

    iput-object p1, p0, Le;->b:Ljava/lang/Throwable;

    iput-object p2, p0, Le;->c:Lcom/ironsource/A;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Le;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Le;->b:Ljava/lang/Throwable;

    iget-object v1, p0, Le;->c:Lcom/ironsource/A;

    invoke-static {v0, v1}, Lcom/ironsource/A;->n(Ljava/lang/Throwable;Lcom/ironsource/A;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Le;->b:Ljava/lang/Throwable;

    iget-object v1, p0, Le;->c:Lcom/ironsource/A;

    invoke-static {v0, v1}, Lcom/ironsource/A;->k(Ljava/lang/Throwable;Lcom/ironsource/A;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
