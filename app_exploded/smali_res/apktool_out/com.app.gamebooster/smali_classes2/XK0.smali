.class public final LXK0;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LYK0;


# direct methods
.method public synthetic constructor <init>(LYK0;I)V
    .locals 0

    iput p2, p0, LXK0;->a:I

    iput-object p1, p0, LXK0;->b:LYK0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LXK0;->a:I

    check-cast p1, Lo41;

    packed-switch v0, :pswitch_data_0

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LXK0;->b:LYK0;

    invoke-virtual {v0, p1}, LYK0;->O(Lo41;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1

    :pswitch_0
    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LXK0;->b:LYK0;

    invoke-virtual {v0, p1}, LYK0;->N(Lo41;)Ljava/util/ArrayList;

    move-result-object p1

    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
