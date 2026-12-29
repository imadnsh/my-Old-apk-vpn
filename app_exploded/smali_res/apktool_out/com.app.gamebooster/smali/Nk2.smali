.class public final LNk2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:LQk2;


# direct methods
.method public constructor <init>(LQk2;)V
    .locals 0

    iput-object p1, p0, LNk2;->i:LQk2;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lpp0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LKk2;

    iget-object v1, p0, LNk2;->i:LQk2;

    invoke-direct {v0, v1}, LKk2;-><init>(LQk2;)V

    invoke-interface {p1, v0}, Lpp0;->onUserStateChange(LKk2;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
