.class public final Lpt1$b;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lpt1;->getTags()LYV0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:Lpt1;


# direct methods
.method public constructor <init>(Lpt1;)V
    .locals 0

    iput-object p1, p0, Lpt1$b;->i:Lpt1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 3

    new-instance v0, LYV0;

    iget-object v1, p0, Lpt1$b;->i:Lpt1;

    const-string v2, "tags"

    invoke-direct {v0, v1, v2}, LYV0;-><init>(LQ01;Ljava/lang/String;)V

    return-object v0
.end method
