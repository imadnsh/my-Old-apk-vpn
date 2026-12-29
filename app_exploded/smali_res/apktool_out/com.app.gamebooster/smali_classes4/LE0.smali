.class public final LLE0;
.super LwF0;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final j:LME0;


# direct methods
.method public constructor <init>(LME0;)V
    .locals 0

    invoke-direct {p0}, LwF0;-><init>()V

    iput-object p1, p0, LLE0;->j:LME0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LLE0;->j:LME0;

    iget-object v0, v0, LME0;->p:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLE0;

    filled-new-array {p1, p2, p3}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final u()LxF0;
    .locals 1

    iget-object v0, p0, LLE0;->j:LME0;

    return-object v0
.end method
