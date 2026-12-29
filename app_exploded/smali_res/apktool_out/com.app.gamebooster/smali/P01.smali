.class public final LP01;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LT01;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(LT01;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, LP01;->i:LT01;

    iput-object p2, p0, LP01;->j:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lc11;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "args"

    iget-object v1, p0, LP01;->i:LT01;

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "tag"

    iget-object v2, p0, LP01;->j:Ljava/lang/String;

    invoke-static {v2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lc11;->h()V

    iget-object p1, p1, Lc11;->c:LF20;

    new-instance v0, La11;

    invoke-direct {v0, v1, v2}, La11;-><init>(LT01;Ljava/lang/String;)V

    invoke-virtual {p1, v0}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
