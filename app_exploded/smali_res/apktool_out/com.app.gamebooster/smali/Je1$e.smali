.class public final LJe1$e;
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

    iput-object p1, p0, LJe1$e;->i:LJe1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 8

    new-instance v0, LeT0;

    iget-object v1, p0, LJe1$e;->i:LJe1;

    iget-object v2, v1, LJe1;->g:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LLq0;

    iget-object v3, v1, LJe1;->v:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRk2;

    iget-object v4, v1, LJe1;->f:Lv42;

    invoke-virtual {v4}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LYn0;

    move-object v5, v1

    move-object v1, v2

    move-object v2, v3

    move-object v3, v4

    invoke-virtual {v5}, LJe1;->f()LoD;

    move-result-object v4

    iget-object v6, v5, LJe1;->k:Lv42;

    invoke-virtual {v6}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LQD0;

    iget-object v5, v5, LJe1;->s:Ljava/lang/Object;

    move-object v7, v6

    move-object v6, v5

    move-object v5, v7

    invoke-direct/range {v0 .. v6}, LeT0;-><init>(LLq0;LRk2;LYn0;LoD;LQD0;Ljava/lang/Object;)V

    return-object v0
.end method
