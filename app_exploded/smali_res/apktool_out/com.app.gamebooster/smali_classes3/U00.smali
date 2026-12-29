.class public final LU00;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LWU1;

.field public final b:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(LWU1;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LU00;->a:LWU1;

    iput-object p2, p0, LU00;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LU00;

    if-eqz v0, :cond_0

    check-cast p1, LU00;

    iget-object v0, p0, LU00;->a:LWU1;

    iget-object p1, p1, LU00;->a:LWU1;

    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LU00;->a:LWU1;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
