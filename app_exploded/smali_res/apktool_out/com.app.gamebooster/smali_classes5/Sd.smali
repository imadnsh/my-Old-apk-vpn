.class public final LSd;
.super LKD;
.source "SourceFile"


# direct methods
.method public constructor <init>(LId;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, LKD;-><init>(Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 1

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LKD;->a:Ljava/lang/Object;

    check-cast p1, LId;

    invoke-interface {p1}, LId;->getType()LtI0;

    move-result-object p1

    return-object p1
.end method
