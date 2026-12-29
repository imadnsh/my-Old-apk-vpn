.class public final synthetic Lcq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Leo1;

.field public final synthetic b:LiX0;

.field public final synthetic c:LpX0;

.field public final synthetic d:I

.field public final synthetic e:I

.field public final synthetic f:Leq;


# direct methods
.method public synthetic constructor <init>(Leo1;LiX0;LpX0;IILeq;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcq;->a:Leo1;

    iput-object p2, p0, Lcq;->b:LiX0;

    iput-object p3, p0, Lcq;->c:LpX0;

    iput p4, p0, Lcq;->d:I

    iput p5, p0, Lcq;->e:I

    iput-object p6, p0, Lcq;->f:Leq;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    move-object v0, p1

    check-cast v0, Ldo1;

    iget-object p1, p0, Lcq;->c:LpX0;

    invoke-interface {p1}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v3

    iget-object p1, p0, Lcq;->f:Leq;

    iget-object v6, p1, Leq;->a:Lp7;

    iget-object v1, p0, Lcq;->a:Leo1;

    iget-object v2, p0, Lcq;->b:LiX0;

    iget v4, p0, Lcq;->d:I

    iget v5, p0, Lcq;->e:I

    invoke-static/range {v0 .. v6}, Lbq;->b(Ldo1;Leo1;LiX0;LbJ0;IILp7;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
