.class public final LiC;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LRc0;


# direct methods
.method public synthetic constructor <init>(LRc0;I)V
    .locals 0

    iput p2, p0, LiC;->a:I

    iput-object p1, p0, LiC;->b:LRc0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LiC;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LRc0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LRc0;->a:LSc0;

    invoke-virtual {v0}, LSc0;->c()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, LRc0;->b()LRc0;

    move-result-object p1

    iget-object v0, p0, LiC;->b:LRc0;

    invoke-virtual {p1, v0}, LRc0;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LUd;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LiC;->b:LRc0;

    invoke-interface {p1, v0}, LUd;->Q(LRc0;)LId;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
