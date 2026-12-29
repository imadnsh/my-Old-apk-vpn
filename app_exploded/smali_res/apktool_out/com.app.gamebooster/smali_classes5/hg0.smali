.class public final synthetic Lhg0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljg0;


# direct methods
.method public synthetic constructor <init>(ILjg0;)V
    .locals 0

    iput p1, p0, Lhg0;->a:I

    iput-object p2, p0, Lhg0;->b:Ljg0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, Lhg0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lhg0;->b:Ljg0;

    invoke-virtual {v0}, Ljg0;->e()V

    return-void

    :pswitch_0
    iget-object v0, p0, Lhg0;->b:Ljg0;

    invoke-virtual {v0}, Ljg0;->e()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
