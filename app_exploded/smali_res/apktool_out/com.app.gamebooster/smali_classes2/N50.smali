.class public final LN50;
.super LL1;
.source "SourceFile"


# instance fields
.field public final b:Lib;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lib;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Lib;-><init>(I)V

    iput-object v0, p0, LN50;->b:Lib;

    return-void
.end method


# virtual methods
.method public final g()Ljava/util/Random;
    .locals 2

    iget-object v0, p0, LN50;->b:Lib;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "get(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Random;

    return-object v0
.end method
