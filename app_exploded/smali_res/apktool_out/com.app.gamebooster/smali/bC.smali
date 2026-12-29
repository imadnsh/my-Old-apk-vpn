.class public final synthetic LbC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LfC;


# direct methods
.method public synthetic constructor <init>(LfC;I)V
    .locals 0

    .line 1
    iput p2, p0, LbC;->a:I

    iput-object p1, p0, LbC;->b:LfC;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LfC;Lu21;)V
    .locals 0

    .line 2
    const/4 p2, 0x0

    iput p2, p0, LbC;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LbC;->b:LfC;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LbC;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LbC;->b:LfC;

    invoke-virtual {v0}, LfC;->m()LQB;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, LbC;->b:LfC;

    invoke-virtual {v0}, LfC;->m()LQB;

    move-result-object v0

    return-object v0

    :pswitch_1
    const/4 v0, 0x0

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
