.class public final synthetic LEQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LFQ;


# direct methods
.method public synthetic constructor <init>(LFQ;I)V
    .locals 0

    iput p2, p0, LEQ;->a:I

    iput-object p1, p0, LEQ;->b:LFQ;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget v0, p0, LEQ;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LEQ;->b:LFQ;

    invoke-static {v0}, LFQ;->b(LFQ;)V

    return-void

    :pswitch_0
    iget-object v0, p0, LEQ;->b:LFQ;

    invoke-static {v0}, LFQ;->a(LFQ;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
