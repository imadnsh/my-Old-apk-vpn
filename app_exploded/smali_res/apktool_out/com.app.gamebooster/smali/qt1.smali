.class public Lqt1;
.super LmV1;
.source "SourceFile"


# direct methods
.method public constructor <init>(LCo0;)V
    .locals 3

    const-string v0, "prefs"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LFU1;

    sget-object v1, Lqt1$a;->i:Lqt1$a;

    const-string v2, "properties"

    invoke-direct {v0, v1, v2, p1}, LFU1;-><init>(Lte0;Ljava/lang/String;LCo0;)V

    invoke-direct {p0, v0}, LmV1;-><init>(Lc11;)V

    return-void
.end method
