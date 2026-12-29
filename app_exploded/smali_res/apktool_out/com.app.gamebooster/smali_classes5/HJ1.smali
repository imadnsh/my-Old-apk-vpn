.class public final LHJ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/Iterator;


# instance fields
.field public final a:LGJ1;

.field public b:Lks;

.field public c:I


# direct methods
.method public constructor <init>(LIJ1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LGJ1;

    invoke-direct {v0, p1}, LGJ1;-><init>(Lvs;)V

    iput-object v0, p0, LHJ1;->a:LGJ1;

    invoke-virtual {v0}, LGJ1;->a()LOP0;

    move-result-object v0

    new-instance v1, Lks;

    invoke-direct {v1, v0}, Lks;-><init>(LOP0;)V

    iput-object v1, p0, LHJ1;->b:Lks;

    iget p1, p1, LIJ1;->b:I

    iput p1, p0, LHJ1;->c:I

    return-void
.end method


# virtual methods
.method public final hasNext()Z
    .locals 1

    iget v0, p0, LHJ1;->c:I

    if-lez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final next()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LHJ1;->b:Lks;

    invoke-virtual {v0}, Lks;->hasNext()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, LHJ1;->a:LGJ1;

    invoke-virtual {v0}, LGJ1;->a()LOP0;

    move-result-object v0

    new-instance v1, Lks;

    invoke-direct {v1, v0}, Lks;-><init>(LOP0;)V

    iput-object v1, p0, LHJ1;->b:Lks;

    :cond_0
    iget v0, p0, LHJ1;->c:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, LHJ1;->c:I

    iget-object v0, p0, LHJ1;->b:Lks;

    invoke-virtual {v0}, Lks;->a()B

    move-result v0

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0
.end method

.method public final remove()V
    .locals 1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0
.end method
