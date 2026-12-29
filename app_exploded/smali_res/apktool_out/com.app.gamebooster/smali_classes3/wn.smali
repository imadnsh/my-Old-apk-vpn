.class public final synthetic Lwn;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/ironsource/Bb;

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Lcom/ironsource/Bb;ZI)V
    .locals 0

    iput p3, p0, Lwn;->a:I

    iput-object p1, p0, Lwn;->b:Lcom/ironsource/Bb;

    iput-boolean p2, p0, Lwn;->c:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget v0, p0, Lwn;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lwn;->b:Lcom/ironsource/Bb;

    iget-boolean v1, p0, Lwn;->c:Z

    invoke-static {v0, v1}, Lcom/ironsource/Bb;->f(Lcom/ironsource/Bb;Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lwn;->b:Lcom/ironsource/Bb;

    iget-boolean v1, p0, Lwn;->c:Z

    invoke-static {v0, v1}, Lcom/ironsource/Bb;->e(Lcom/ironsource/Bb;Z)V

    return-void

    :pswitch_1
    iget-object v0, p0, Lwn;->b:Lcom/ironsource/Bb;

    iget-boolean v1, p0, Lwn;->c:Z

    invoke-static {v0, v1}, Lcom/ironsource/Bb;->d(Lcom/ironsource/Bb;Z)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
