.class public Lzf2;
.super Lpf2;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final read(LpC0;)Ljava/lang/Object;
    .locals 2

    invoke-virtual {p1}, LpC0;->peek()LtC0;

    move-result-object v0

    sget-object v1, LtC0;->i:LtC0;

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, LpC0;->nextNull()V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance v0, LgK0;

    invoke-virtual {p1}, LpC0;->nextString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, LgK0;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public final write(LHC0;Ljava/lang/Object;)V
    .locals 0

    check-cast p2, LgK0;

    invoke-virtual {p1, p2}, LHC0;->M(Ljava/lang/Number;)V

    return-void
.end method
