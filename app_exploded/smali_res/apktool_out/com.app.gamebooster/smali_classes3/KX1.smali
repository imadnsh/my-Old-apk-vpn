.class public final LKX1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;
.implements LwE0;


# instance fields
.field public final a:LgW1;

.field public final b:I

.field public final c:Laz0;

.field public final d:I

.field public e:I


# direct methods
.method public constructor <init>(LgW1;ILNi0;Laz0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKX1;->a:LgW1;

    iput p2, p0, LKX1;->b:I

    iput-object p4, p0, LKX1;->c:Laz0;

    iget p1, p1, LgW1;->h:I

    iput p1, p0, LKX1;->d:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    throw v0
.end method

.method public final remove()V
    .locals 2

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "Operation is not supported for read-only collection"

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
