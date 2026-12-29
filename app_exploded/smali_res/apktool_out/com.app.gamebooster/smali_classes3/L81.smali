.class public final LL81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LK81;


# instance fields
.field public final c:LyI0;

.field public final d:LAj1;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LyI0;->a:LyI0;

    iput-object v0, p0, LL81;->c:LyI0;

    new-instance v0, LAj1;

    sget-object v1, LAj1;->d:Lyj1;

    invoke-direct {v0, v1}, LAj1;-><init>(LuI0;)V

    iput-object v0, p0, LL81;->d:LAj1;

    return-void
.end method


# virtual methods
.method public final a(LtI0;LtI0;)Z
    .locals 4

    const-string v0, "a"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "b"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x6

    const/4 v2, 0x0

    iget-object v3, p0, LL81;->c:LyI0;

    invoke-static {v2, v0, v3, v1}, LY51;->n(ZLvU1;LyI0;I)Lgg2;

    move-result-object v0

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    invoke-virtual {p2}, LtI0;->v0()Llk2;

    move-result-object p2

    invoke-static {v0, p1, p2}, LwN;->B(Lgg2;LxI0;LxI0;)Z

    move-result p1

    return p1
.end method

.method public final b(LtI0;LtI0;)Z
    .locals 4

    const-string v0, "subtype"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "supertype"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x6

    const/4 v2, 0x1

    iget-object v3, p0, LL81;->c:LyI0;

    invoke-static {v2, v0, v3, v1}, LY51;->n(ZLvU1;LyI0;I)Lgg2;

    move-result-object v0

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    invoke-virtual {p2}, LtI0;->v0()Llk2;

    move-result-object p2

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v0, p1, p2}, LwN;->y(Lgg2;LxI0;LxI0;)Z

    move-result v2

    :goto_0
    return v2
.end method
