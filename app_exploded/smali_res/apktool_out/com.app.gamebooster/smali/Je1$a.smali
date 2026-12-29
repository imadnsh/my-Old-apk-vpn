.class public final LJe1$a;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJe1;-><init>()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field public final synthetic i:LJe1;


# direct methods
.method public constructor <init>(LJe1;)V
    .locals 0

    iput-object p1, p0, LJe1$a;->i:LJe1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, LJe1$a;->i:LJe1;

    iget-object v0, v0, LJe1;->n:LeR1;

    const-class v1, LpD;

    invoke-virtual {v0, v1}, LeR1;->a(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpD;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LoD;

    return-object v0
.end method
