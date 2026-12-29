.class public final Lu22;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:Lfp0;

.field public final synthetic j:LT01;


# direct methods
.method public constructor <init>(Lfp0;LT01;)V
    .locals 0

    iput-object p1, p0, Lu22;->i:Lfp0;

    iput-object p2, p0, Lu22;->j:LT01;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lhp0;

    const-string v0, "it"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lu22;->i:Lfp0;

    iget-object v1, p0, Lu22;->j:LT01;

    invoke-interface {p1, v0, v1}, Lhp0;->l(Lfp0;LT01;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
