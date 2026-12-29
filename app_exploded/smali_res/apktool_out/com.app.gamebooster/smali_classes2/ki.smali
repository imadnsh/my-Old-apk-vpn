.class public Lki;
.super LKD;
.source "SourceFile"


# instance fields
.field public final b:Lkotlin/jvm/functions/Function1;


# direct methods
.method public constructor <init>(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0, p1}, LKD;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Lki;->b:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 1

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lki;->b:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LtI0;

    invoke-static {p1}, LhI0;->z(LtI0;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, LhI0;->s(Lzx;)LXr1;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    sget-object v0, LFZ1;->W:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-static {p1, v0}, LhI0;->C(LtI0;LSc0;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LFZ1;->X:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-static {p1, v0}, LhI0;->C(LtI0;LSc0;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LFZ1;->Y:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-static {p1, v0}, LhI0;->C(LtI0;LSc0;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, LFZ1;->Z:LRc0;

    iget-object v0, v0, LRc0;->a:LSc0;

    invoke-static {p1, v0}, LhI0;->C(LtI0;LSc0;)Z

    :cond_1
    return-object p1
.end method
