.class public final LRM0;
.super LtI0;
.source "SourceFile"


# instance fields
.field public final b:LV02;

.field public final c:Lte0;

.field public final d:LvR0;


# direct methods
.method public constructor <init>(LV02;Lte0;)V
    .locals 1

    const-string v0, "storageManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LRM0;->b:LV02;

    iput-object p2, p0, LRM0;->c:Lte0;

    check-cast p1, LyR0;

    new-instance v0, LvR0;

    invoke-direct {v0, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, p0, LRM0;->d:LvR0;

    return-void
.end method


# virtual methods
.method public final l0()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object v0

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LRM0;->d:LvR0;

    iget-object v1, v0, LuR0;->c:Ljava/lang/Object;

    sget-object v2, LxR0;->a:LxR0;

    if-eq v1, v2, :cond_0

    iget-object v0, v0, LuR0;->c:Ljava/lang/Object;

    sget-object v1, LxR0;->b:LxR0;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, "<Not computed yet>"

    return-object v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LRM0;

    new-instance v1, Ln2;

    const/16 v2, 0xf

    invoke-direct {v1, v2, p1, p0}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, LRM0;->b:LV02;

    invoke-direct {v0, p1, v1}, LRM0;-><init>(LV02;Lte0;)V

    return-object v0
.end method

.method public final v0()Llk2;
    .locals 2

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    :goto_0
    instance-of v1, v0, LRM0;

    if-eqz v1, :cond_0

    check-cast v0, LRM0;

    invoke-virtual {v0}, LRM0;->w0()LtI0;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v1, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Llk2;

    return-object v0
.end method

.method public final w0()LtI0;
    .locals 1

    iget-object v0, p0, LRM0;->d:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LtI0;

    return-object v0
.end method

.method public final y()LaZ0;
    .locals 1

    invoke-virtual {p0}, LRM0;->w0()LtI0;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    return-object v0
.end method
