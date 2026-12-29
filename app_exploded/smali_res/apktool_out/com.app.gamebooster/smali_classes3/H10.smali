.class public final LH10;
.super LAU1;
.source "SourceFile"


# virtual methods
.method public final bridge synthetic C(Ldx;LN01;LJR;)Lmt;
    .locals 0

    invoke-virtual {p0, p1, p2, p3}, LH10;->I0(LlM;LN01;LJR;)LAU1;

    return-object p0
.end method

.method public final I0(LlM;LN01;LJR;)LAU1;
    .locals 0

    const-string p2, "newOwner"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "visibility"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "kind"

    const/4 p2, 0x2

    invoke-static {p2, p1}, LxM;->r(ILjava/lang/String;)V

    return-object p0
.end method

.method public final J0(ILUd;LlM;LWe0;Lo41;LIX1;)LYe0;
    .locals 0

    const-string p4, "newOwner"

    invoke-static {p3, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p3, "kind"

    invoke-static {p1, p3}, LxM;->r(ILjava/lang/String;)V

    const-string p1, "annotations"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final isSuspend()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final j0(Ljava/util/Collection;)V
    .locals 1

    const-string v0, "overriddenDescriptors"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final m0()LVe0;
    .locals 2

    new-instance v0, Lsr2;

    const/16 v1, 0xf

    invoke-direct {v0, p0, v1}, Lsr2;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method

.method public final n(LaS;)Ljava/lang/Object;
    .locals 0

    const/4 p1, 0x0

    return-object p1
.end method
