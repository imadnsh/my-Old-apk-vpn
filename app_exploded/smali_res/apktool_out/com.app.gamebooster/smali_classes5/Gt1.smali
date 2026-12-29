.class public final LGt1;
.super LHt1;
.source "SourceFile"

# interfaces
.implements LmF0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Class;)V
    .locals 6

    const/4 v5, 0x0

    sget-object v1, Lot;->NO_RECEIVER:Ljava/lang/Object;

    move-object v0, p0

    move-object v3, p1

    move-object v4, p2

    move-object v2, p3

    invoke-direct/range {v0 .. v5}, LHt1;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method


# virtual methods
.method public final computeReflected()LSD0;
    .locals 1

    sget-object v0, LIF1;->a:LJF1;

    invoke-virtual {v0, p0}, LJF1;->i(LGt1;)LmF0;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic getGetter()LaF0;
    .locals 1

    .line 1
    invoke-virtual {p0}, LGt1;->getGetter()LlF0;

    move-result-object v0

    return-object v0
.end method

.method public final getGetter()LlF0;
    .locals 1

    .line 2
    invoke-virtual {p0}, LHt1;->getReflected()LqF0;

    move-result-object v0

    check-cast v0, LmF0;

    invoke-interface {v0}, LmF0;->getGetter()LlF0;

    move-result-object v0

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-virtual {p0}, LGt1;->getGetter()LlF0;

    move-result-object v0

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    check-cast v0, LWD0;

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
