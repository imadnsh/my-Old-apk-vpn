.class public final LoF0;
.super LuF0;
.source "SourceFile"

# interfaces
.implements LlF0;


# instance fields
.field public final j:LpF0;


# direct methods
.method public constructor <init>(LpF0;)V
    .locals 0

    invoke-direct {p0}, LuF0;-><init>()V

    iput-object p1, p0, LoF0;->j:LpF0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LoF0;->j:LpF0;

    iget-object v0, v0, LpF0;->n:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoF0;

    filled-new-array {p1, p2}, [Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {v0, p1}, LWD0;->call([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final u()LxF0;
    .locals 1

    iget-object v0, p0, LoF0;->j:LpF0;

    return-object v0
.end method
