.class public final Lpe1;
.super Lai;
.source "SourceFile"


# instance fields
.field public final a:LXd;

.field public final b:I


# direct methods
.method public constructor <init>(ILXd;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lpe1;->a:LXd;

    iput p1, p0, Lpe1;->b:I

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final b(ILXd;)V
    .locals 0

    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 1

    iget v0, p0, Lpe1;->b:I

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lpe1;->a:LXd;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 2

    new-instance v0, LwQ1;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LwQ1;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method
