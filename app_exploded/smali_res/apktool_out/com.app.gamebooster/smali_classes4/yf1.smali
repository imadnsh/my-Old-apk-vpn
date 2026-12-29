.class public final Lyf1;
.super LS80;
.source "SourceFile"


# static fields
.field public static final d:Lyf1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lyf1;

    const/4 v1, 0x3

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LS80;-><init>(III)V

    sput-object v0, Lyf1;->d:Lyf1;

    return-void
.end method


# virtual methods
.method public final c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    .locals 6

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LOw;->f(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgW1;

    const/4 v2, 0x0

    invoke-virtual {p1, v2}, LOw;->f(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LP7;

    const/4 v4, 0x2

    invoke-virtual {p1, v4}, LOw;->f(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LB80;

    invoke-virtual {v1}, LgW1;->f()LjW1;

    move-result-object v4

    if-eqz p5, :cond_0

    :try_start_0
    new-instance v5, LQz0;

    invoke-direct {v5, p5, p3}, LQz0;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 v5, 0x0

    :goto_0
    iget-object p5, p1, LB80;->g:Ljg1;

    invoke-virtual {p5}, Ljg1;->Y()Z

    move-result p5

    if-nez p5, :cond_1

    const-string p5, "FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?"

    invoke-static {p5}, LgC;->a(Ljava/lang/String;)V

    :cond_1
    iget-object p1, p1, LB80;->f:Ljg1;

    invoke-virtual {p1, p2, v4, p4, v5}, Ljg1;->X(Lyh;LjW1;LuG1;LTf1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v4, v0}, LjW1;->e(Z)V

    invoke-virtual {p3}, LjW1;->d()V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v3}, LgW1;->a(LP7;)I

    move-result p1

    invoke-virtual {p3, v1, p1}, LjW1;->A(LgW1;I)V

    invoke-virtual {p3}, LjW1;->k()V

    return-void

    :goto_1
    invoke-virtual {v4, v2}, LjW1;->e(Z)V

    throw p1
.end method
