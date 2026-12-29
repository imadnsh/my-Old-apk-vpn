.class public final LeF0;
.super LuF0;
.source "SourceFile"

# interfaces
.implements LbF0;


# instance fields
.field public final j:LfF0;


# direct methods
.method public constructor <init>(LfF0;)V
    .locals 0

    invoke-direct {p0}, LuF0;-><init>()V

    iput-object p1, p0, LeF0;->j:LfF0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LeF0;->j:LfF0;

    invoke-virtual {v0}, LfF0;->get()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final u()LxF0;
    .locals 1

    iget-object v0, p0, LeF0;->j:LfF0;

    return-object v0
.end method
