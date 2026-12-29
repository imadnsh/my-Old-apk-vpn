.class public final synthetic LIT0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LB72;


# direct methods
.method public synthetic constructor <init>(LB72;I)V
    .locals 0

    iput p2, p0, LIT0;->a:I

    iput-object p1, p0, LIT0;->b:LB72;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LIT0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LIT0;->b:LB72;

    invoke-interface {v0}, LB72;->onCancel()V

    :goto_0
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LIT0;->b:LB72;

    invoke-interface {v0}, LB72;->onStop()V

    goto :goto_0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
