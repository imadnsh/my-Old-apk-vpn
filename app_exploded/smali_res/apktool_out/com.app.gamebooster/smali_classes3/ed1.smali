.class public final Led1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic i:Ldd1;

.field public final synthetic j:Lhn0;


# direct methods
.method public constructor <init>(Ldd1;Lhn0;)V
    .locals 0

    iput-object p1, p0, Led1;->i:Ldd1;

    iput-object p2, p0, Led1;->j:Lhn0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Led1;->j:Lhn0;

    iget-object v1, p0, Led1;->i:Ldd1;

    iput-object v0, v1, Ldd1;->g:Lhn0;

    iget-object v0, v1, Ldd1;->h:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-object v1
.end method
