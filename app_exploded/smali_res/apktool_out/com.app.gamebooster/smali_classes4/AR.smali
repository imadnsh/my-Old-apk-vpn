.class public final LAR;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final b:LBR;


# direct methods
.method public synthetic constructor <init>(LBR;I)V
    .locals 0

    iput p2, p0, LAR;->a:I

    iput-object p1, p0, LAR;->b:LBR;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget v0, p0, LAR;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, LtI0;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v0, p0, LAR;->b:LBR;

    invoke-virtual {v0, p1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :pswitch_0
    check-cast p1, LIg2;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LIg2;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "*"

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LIg2;->b()LtI0;

    move-result-object v0

    const-string v1, "getType(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, LAR;->b:LBR;

    invoke-virtual {v1, v0}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LIg2;->a()LRl2;

    move-result-object v1

    sget-object v2, LRl2;->c:LRl2;

    if-ne v1, v2, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LIg2;->a()LRl2;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p1, 0x20

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
