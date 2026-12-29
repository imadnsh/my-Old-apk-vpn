.class public final LnF0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LpF0;


# direct methods
.method public synthetic constructor <init>(LpF0;I)V
    .locals 0

    iput p2, p0, LnF0;->a:I

    iput-object p1, p0, LnF0;->b:LpF0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget v0, p0, LnF0;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LnF0;->b:LpF0;

    invoke-virtual {v0}, LxF0;->t()Ljava/lang/reflect/Member;

    move-result-object v0

    return-object v0

    :pswitch_0
    new-instance v0, LoF0;

    iget-object v1, p0, LnF0;->b:LpF0;

    invoke-direct {v0, v1}, LoF0;-><init>(LpF0;)V

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
