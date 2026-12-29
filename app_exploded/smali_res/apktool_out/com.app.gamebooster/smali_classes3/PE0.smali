.class public final LPE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LTE0;


# direct methods
.method public synthetic constructor <init>(LTE0;I)V
    .locals 0

    iput p2, p0, LPE0;->a:I

    iput-object p1, p0, LPE0;->b:LTE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LPE0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LPE0;->b:LTE0;

    iget-object v0, v0, LTE0;->b:Ljava/lang/Class;

    invoke-static {v0}, LLV1;->p(Ljava/lang/Class;)LEF1;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, LSE0;

    iget-object v1, p0, LPE0;->b:LTE0;

    invoke-direct {v0, v1}, LSE0;-><init>(LTE0;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
