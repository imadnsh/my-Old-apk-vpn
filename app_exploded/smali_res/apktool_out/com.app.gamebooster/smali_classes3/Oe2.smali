.class public final LOe2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LQe2;


# direct methods
.method public constructor <init>(LQe2;)V
    .locals 0

    iput-object p1, p0, LOe2;->i:LQe2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lmp0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOe2;->i:LQe2;

    invoke-virtual {v0}, LQe2;->getKey()Ljava/lang/String;

    move-result-object v0

    check-cast p1, LPt0;

    invoke-virtual {p1, v0}, LPt0;->H(Ljava/lang/String;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
