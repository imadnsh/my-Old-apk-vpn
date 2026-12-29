.class public final LKN0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;
.implements LSG;


# instance fields
.field public final a:LHN0;

.field public final b:LHG;


# direct methods
.method public constructor <init>(LHN0;LHG;)V
    .locals 1

    const-string v0, "coroutineContext"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKN0;->a:LHN0;

    iput-object p2, p0, LKN0;->b:LHG;

    check-cast p1, LZN0;

    iget-object p1, p1, LZN0;->d:LFN0;

    sget-object v0, LFN0;->a:LFN0;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x0

    invoke-static {p2, p1}, Luh0;->j(LHG;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final getCoroutineContext()LHG;
    .locals 1

    iget-object v0, p0, LKN0;->b:LHG;

    return-object v0
.end method

.method public final onStateChanged(LXN0;LEN0;)V
    .locals 1

    iget-object p1, p0, LKN0;->a:LHN0;

    move-object p2, p1

    check-cast p2, LZN0;

    iget-object p2, p2, LZN0;->d:LFN0;

    sget-object v0, LFN0;->a:LFN0;

    invoke-virtual {p2, v0}, Ljava/lang/Enum;->compareTo(Ljava/lang/Enum;)I

    move-result p2

    if-gtz p2, :cond_0

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    iget-object p1, p0, LKN0;->b:LHG;

    const/4 p2, 0x0

    invoke-static {p1, p2}, Luh0;->j(LHG;Ljava/util/concurrent/CancellationException;)V

    :cond_0
    return-void
.end method
