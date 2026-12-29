.class public final LJE0;
.super LwF0;
.source "SourceFile"

# interfaces
.implements LHE0;


# instance fields
.field public final j:LKE0;


# direct methods
.method public constructor <init>(LKE0;)V
    .locals 0

    invoke-direct {p0}, LwF0;-><init>()V

    iput-object p1, p0, LJE0;->j:LKE0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LJE0;->j:LKE0;

    invoke-virtual {v0, p1, p2}, LKE0;->e(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final u()LxF0;
    .locals 1

    iget-object v0, p0, LJE0;->j:LKE0;

    return-object v0
.end method
