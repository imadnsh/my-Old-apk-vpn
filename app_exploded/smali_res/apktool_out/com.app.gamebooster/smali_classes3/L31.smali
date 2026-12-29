.class public LL31;
.super LM31;
.source "SourceFile"

# interfaces
.implements LIE0;


# direct methods
.method public constructor <init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 6

    sget-object v1, Lot;->NO_RECEIVER:Ljava/lang/Object;

    move-object v0, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move v5, p4

    invoke-direct/range {v0 .. v5}, LHt1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final computeReflected()LSD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    return-object v0
.end method

.method public e(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    invoke-virtual {p0}, LL31;->getSetter()LHE0;

    move-result-object v0

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    check-cast v0, LWD0;

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LL31;->getGetter()LgF0;

    move-result-object v0

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    check-cast v0, LWD0;

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getDelegate(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LIE0;

    invoke-interface {v0, p1}, LhF0;->getDelegate(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic getGetter()LaF0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL31;->getGetter()LgF0;

    move-result-object v0

    return-object v0
.end method

.method public final getGetter()LgF0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LIE0;

    invoke-interface {v0}, LhF0;->getGetter()LgF0;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic getSetter()LCE0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LL31;->getSetter()LHE0;

    move-result-object v0

    return-object v0
.end method

.method public final getSetter()LHE0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LIE0;

    invoke-interface {v0}, LIE0;->getSetter()LHE0;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    invoke-interface {p0, p1}, LhF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
