.class public final synthetic Ldq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:[Leo1;

.field public final synthetic b:Ljava/util/List;

.field public final synthetic c:LpX0;

.field public final synthetic d:LWE1;

.field public final synthetic e:LWE1;

.field public final synthetic f:Leq;


# direct methods
.method public synthetic constructor <init>([Leo1;Ljava/util/List;LpX0;LWE1;LWE1;Leq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldq;->a:[Leo1;

    iput-object p2, p0, Ldq;->b:Ljava/util/List;

    iput-object p3, p0, Ldq;->c:LpX0;

    iput-object p4, p0, Ldq;->d:LWE1;

    iput-object p5, p0, Ldq;->e:LWE1;

    iput-object p6, p0, Ldq;->f:Leq;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    move-object v0, p1

    check-cast v0, Ldo1;

    iget-object p1, p0, Ldq;->a:[Leo1;

    array-length v7, p1

    const/4 v1, 0x0

    move v8, v1

    :goto_0
    if-ge v8, v7, :cond_0

    move v2, v1

    aget-object v1, p1, v8

    add-int/lit8 v9, v2, 0x1

    const-string v3, "null cannot be cast to non-null type androidx.compose.ui.layout.Placeable"

    invoke-static {v1, v3}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Ldq;->b:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LiX0;

    iget-object v3, p0, Ldq;->c:LpX0;

    invoke-interface {v3}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v3

    iget-object v4, p0, Ldq;->d:LWE1;

    iget v4, v4, LWE1;->a:I

    iget-object v5, p0, Ldq;->e:LWE1;

    iget v5, v5, LWE1;->a:I

    iget-object v6, p0, Ldq;->f:Leq;

    iget-object v6, v6, Leq;->a:Lp7;

    invoke-static/range {v0 .. v6}, Lbq;->b(Ldo1;Leo1;LiX0;LbJ0;IILp7;)V

    add-int/lit8 v8, v8, 0x1

    move v1, v9

    goto :goto_0

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
