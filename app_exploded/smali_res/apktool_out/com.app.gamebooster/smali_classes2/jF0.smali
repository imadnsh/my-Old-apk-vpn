.class public final LjF0;
.super LuF0;
.source "SourceFile"

# interfaces
.implements LgF0;


# instance fields
.field public final j:LkF0;


# direct methods
.method public constructor <init>(LkF0;)V
    .locals 0

    invoke-direct {p0}, LuF0;-><init>()V

    iput-object p1, p0, LjF0;->j:LkF0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LjF0;->j:LkF0;

    invoke-virtual {v0, p1}, LkF0;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final u()LxF0;
    .locals 1

    iget-object v0, p0, LjF0;->j:LkF0;

    return-object v0
.end method
