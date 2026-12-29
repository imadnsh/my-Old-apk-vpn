.class public final LEF;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LyF;


# instance fields
.field public final synthetic a:LHG;

.field public final synthetic b:Ljava/util/function/Consumer;


# direct methods
.method public constructor <init>(LHG;Ljava/util/function/Consumer;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LHG;",
            "Ljava/util/function/Consumer<",
            "LGF;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, LEF;->a:LHG;

    iput-object p2, p0, LEF;->b:Ljava/util/function/Consumer;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getContext()LHG;
    .locals 1

    iget-object v0, p0, LEF;->a:LHG;

    return-object v0
.end method

.method public final resumeWith(Ljava/lang/Object;)V
    .locals 3

    new-instance v0, LGF;

    instance-of v1, p1, LiI1;

    xor-int/lit8 v2, v1, 0x1

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    move-object v1, p1

    :goto_0
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    invoke-direct {v0, v2, v1, p1}, LGF;-><init>(ZLjava/lang/Object;Ljava/lang/Throwable;)V

    iget-object p1, p0, LEF;->b:Ljava/util/function/Consumer;

    invoke-interface {p1, v0}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    return-void
.end method
